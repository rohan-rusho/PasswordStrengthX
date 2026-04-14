package com.parte334ffj.passwordstrengthx;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextPassword, editTextRules;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPassword = findViewById(R.id.editTextPassword);
        editTextRules = findViewById(R.id.editTextRules);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCard = findViewById(R.id.resultCard);
        textResult = findViewById(R.id.textResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Strength will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateStrength();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateStrength() {
        String password = editTextPassword.getText().toString();
        String rules = editTextRules.getText().toString();

        if (password.isEmpty() || rules.isEmpty()) {
            Toast.makeText(this, "Enter both password and rules.", Toast.LENGTH_SHORT).show();
            return;
        }

        int score = 0;
        StringBuilder feedback = new StringBuilder();

        // Length rule (check for min 8)
        if (password.length() >= 8) {
            score++;
        } else {
            feedback.append("• Less than 8 characters\n");
        }

        // Digit rule
        if (password.matches(".*\\d.*")) {
            score++;
        } else {
            feedback.append("• Should contain a digit\n");
        }

        // Uppercase rule
        if (password.matches(".*[A-Z].*")) {
            score++;
        } else {
            feedback.append("• Should contain an uppercase letter\n");
        }

        // Lowercase rule
        if (password.matches(".*[a-z].*")) {
            score++;
        } else {
            feedback.append("• Should contain a lowercase letter\n");
        }

        // Symbol rule
        if (password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\",.<>/?].*")) {
            score++;
        } else {
            feedback.append("• Should contain a symbol\n");
        }

        // User custom rules feedback (not enforced, just show)
        if (!rules.isEmpty()) {
            feedback.append("Rules: ").append(rules).append("\n");
        }

        String strength;
        if (score >= 5) {
            strength = "Strength: VERY STRONG";
        } else if (score >= 4) {
            strength = "Strength: STRONG";
        } else if (score >= 3) {
            strength = "Strength: MEDIUM";
        } else if (score >= 2) {
            strength = "Strength: WEAK";
        } else {
            strength = "Strength: VERY WEAK";
        }

        resultText = strength;
        if (feedback.length() > 0) {
            resultText += "\n" + feedback.toString().trim();
        }

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PasswordStrengthX Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextPassword.setText("");
        editTextRules.setText("");
        resultText = "";
        textResult.setText("Strength will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}