package id.numeria.app;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    private static final String URL = "https://script.google.com/macros/s/AKfycbxwOUZKuv0dc_nQA08UL7I0SukSY1luRqsrfZyO9FwaIqT7HehMji7PhtE5RGlDHlDP/exec";
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL); layout.setGravity(Gravity.CENTER);
        layout.setPadding(32,32,32,32); layout.setBackgroundColor(0xffeef2ff);
        ImageView logo = new ImageView(this); logo.setImageResource(R.drawable.numeria);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int logoSize = Math.round(220 * getResources().getDisplayMetrics().density);
        layout.addView(logo, new LinearLayout.LayoutParams(logoSize,logoSize));
        TextView title = new TextView(this); title.setText("NUMERIA"); title.setTextSize(30); title.setTextColor(0xff243eaa); title.setGravity(Gravity.CENTER);
        layout.addView(title);
        TextView desc = new TextView(this); desc.setText("Smart Assessment & Question Bank\nMemerlukan internet dan akses Google."); desc.setGravity(Gravity.CENTER); layout.addView(desc);
        Button open = new Button(this); open.setText("Buka NUMERIA"); layout.addView(open);
        open.setOnClickListener(v -> { try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(URL))); } catch (Exception e) { Toast.makeText(this,"Browser tidak tersedia.",Toast.LENGTH_LONG).show(); } });
        setContentView(layout);
    }
}
