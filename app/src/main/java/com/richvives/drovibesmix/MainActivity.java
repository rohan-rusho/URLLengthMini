package com.richvives.drovibesmix;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextURL;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textURLLengthResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextURL = findViewById(R.id.editTextURL);
        btnCalculate = findViewById(R.id.btnCalculateURLLength);
        btnCopy = findViewById(R.id.btnCopyURLLength);
        btnShare = findViewById(R.id.btnShareURLLength);
        btnReset = findViewById(R.id.btnResetURLLength);
        resultCard = findViewById(R.id.resultCardURLLengthMini);
        textURLLengthResult = findViewById(R.id.textURLLengthMiniResult);

        resultCard.setVisibility(View.VISIBLE);
        textURLLengthResult.setText("URL length will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateURLLength());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateURLLength() {
        String url = editTextURL.getText().toString().trim();

        if (url.isEmpty()) {
            resultText = "Please enter a URL.";
        } else {
            int length = url.length();
            resultText = "URL Length: " + length + " characters";
        }

        textURLLengthResult.setText(resultText);
        btnCopy.setVisibility(resultText.startsWith("URL Length:") ? View.VISIBLE : View.GONE);
        btnShare.setVisibility(resultText.startsWith("URL Length:") ? View.VISIBLE : View.GONE);
    }

    private void copyResult() {
        if (resultText.isEmpty() || !resultText.startsWith("URL Length:")) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("URLLengthMini Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty() || !resultText.startsWith("URL Length:")) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextURL.setText("");
        resultText = "";
        textURLLengthResult.setText("URL length will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}