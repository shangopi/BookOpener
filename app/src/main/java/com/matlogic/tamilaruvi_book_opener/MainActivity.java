package com.matlogic.tamilaruvi_book_opener;

import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewManager;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;
import android.widget.ViewAnimator;

import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;

public class MainActivity extends AppCompatActivity {
    private Button scanButton;
    private ImageButton btnUp;
    private ImageButton btnDown;
    private SimpleDraweeView scanDraweeView;

    private requestManager regManager;

    private String prefix = "http://";
    private String subUrl = "http://192.168.43.178";
    private String targetUrl = subUrl +  "/Lotus?dir=";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Fresco.initialize(this);
        hideSystemUI();

        setContentView(R.layout.activity_main);

        Intent intent = getIntent();
        if (intent != null){
            String ip_address = intent.getStringExtra("ip_address");
            targetUrl = prefix + ip_address + "/Lotus?dir=";
        }
        regManager = new requestManager(getApplicationContext(),targetUrl);
        scanButton = (Button) findViewById(R.id.button);
        btnUp = findViewById(R.id.btnUp);
        btnDown = findViewById(R.id.btnDown);



        scanButton.setOnTouchListener(fingerScan);
//
//        btnUp.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                regManager.initializeGet("1",regManager,regManager);
//            }
//        });
//
//        btnDown.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                regManager.initializeGet("2",regManager, regManager);
//            }
//        });

        btnUp.setVisibility(View.INVISIBLE);
        btnDown.setVisibility(View.INVISIBLE);

        loadThumpImage();
    }

    private void scanAcceptImage(){
        Uri uri = Uri.parse("android.resource://"+getPackageName()+"/"+R.raw.ezgif);

        DraweeController controller = Fresco.newDraweeControllerBuilder()
                .setUri(uri)
                .setAutoPlayAnimations(true)
                .build();


        scanDraweeView = (SimpleDraweeView) findViewById(R.id.accept_view);
        scanDraweeView.setImageURI(uri);

        scanDraweeView.setController(controller);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                View v = findViewById(R.id.accept_view);
                v.setVisibility(View.VISIBLE);
            }
        }, 2000);
    }

    private void loadScannerImage(){
        Uri uri = Uri.parse("android.resource://"+getPackageName()+"/"+R.raw.security_bnr_fp);

        DraweeController controller = Fresco.newDraweeControllerBuilder()
                .setUri(uri)
                .setAutoPlayAnimations(true)
                .build();


        SimpleDraweeView draweeView = (SimpleDraweeView) findViewById(R.id.scanner_view);
        draweeView.setImageURI(uri);
        draweeView.setController(controller);
    }

    private void loadThumpImage(){
        Uri uri = Uri.parse("android.resource://"+getPackageName()+"/"+R.raw.finger_print);

        DraweeController controller = Fresco.newDraweeControllerBuilder()
                .setUri(uri)
                .setAutoPlayAnimations(true)
                .build();


        SimpleDraweeView draweeView = (SimpleDraweeView) findViewById(R.id.my_image_view);
        draweeView.setImageURI(uri);
        draweeView.setController(controller);
    }

    private void hideSystemUI() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        // Enables regular immersive mode.
        // For "lean back" mode, remove SYSTEM_UI_FLAG_IMMERSIVE.
        // Or for "sticky immersive," replace it with SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE
                        // Set the content to appear under the system bars so that the
                        // content doesn't resize when the system bars hide and show.
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        // Hide the nav bar and status bar
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN);

        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        ActionBar actionBar = getSupportActionBar();
        //actionBar.setTitle(s);
        actionBar.hide();



    }

    private View.OnTouchListener fingerScan = new View.OnTouchListener() {

        @Override
        public boolean onTouch(View v, MotionEvent event) {


            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    loadScannerImage();
                    Toast.makeText(getApplicationContext(),"Successful",Toast.LENGTH_LONG).show();
                    break;

                case MotionEvent.ACTION_UP:
                    scanAcceptImage();
                    regManager.initializeGet("0", regManager,regManager);




                    break;
            }

            return true;
        }
    };

}
