package com.tencent.mm.plugin.qqmail.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.ContextMenu;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import bh3.h4;
import bh3.j4;
import bh3.k4;
import bh3.l4;
import bh3.n4;
import bh3.o4;
import bh3.q3;
import bh3.r4;
import bh3.s3;
import bh3.u3;
import bh3.w3;
import bh3.z3;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.plugin.webview.ui.tools.widget.MailMMWebView;
import com.tencent.mm.plugin.webview.ui.tools.widget.b2;
import com.tencent.mm.plugin.webview.ui.tools.widget.d2;
import com.tencent.mm.plugin.webview.ui.tools.widget.u1;
import com.tencent.mm.plugin.webview.ui.tools.widget.v1;
import com.tencent.mm.plugin.webview.ui.tools.widget.v3;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.xweb.WebView;
import is4.a;
import java.io.IOException;
import wg3.b;
import wg3.d;
import wg3.e;
import wg3.f;
import wg3.g;
import wg3.i;
import xb0.s2;
import xb0.y2;
import xg3.b0;

/* loaded from: classes6.dex */
public class ReadMailUI extends MMActivity implements View.OnCreateContextMenuListener {
    public static String P = "var mail_css = document.createElement(\"style\");";
    public static String Q = "";
    public static String R = "";
    public static float S;
    public static int T;
    public View A;
    public boolean B;
    public String C;
    public String D;
    public String E;
    public String H;
    public SharedPreferences K;
    public String L;
    public int M;

    /* renamed from: g */
    public b0 f145713g;

    /* renamed from: h */
    public MMWebView f145714h;

    /* renamed from: i */
    public ProgressBar f145715i;

    /* renamed from: m */
    public ImageView f145716m;

    /* renamed from: n */
    public MailAddrsViewControl f145717n;

    /* renamed from: o */
    public MailAddrsViewControl f145718o;

    /* renamed from: p */
    public MailAddrsViewControl f145719p;

    /* renamed from: q */
    public TextView f145720q;

    /* renamed from: r */
    public View f145721r;

    /* renamed from: s */
    public TextView f145722s;

    /* renamed from: t */
    public TextView f145723t;

    /* renamed from: u */
    public TextView f145724u;

    /* renamed from: v */
    public LinearLayout f145725v;

    /* renamed from: w */
    public MailAttachListLinearLayout f145726w;

    /* renamed from: x */
    public View f145727x;

    /* renamed from: y */
    public TextView f145728y;

    /* renamed from: z */
    public TextView f145729z;

    /* renamed from: e */
    public long f145711e = -1;

    /* renamed from: f */
    public String f145712f = "";
    public long F = -1;
    public int G = 0;
    public int I = 0;

    /* renamed from: J */
    public int f145710J = 0;
    public final e4 N = new e4(Looper.getMainLooper(), (d4) new z3(this), true);

    public static void K6(ReadMailUI readMailUI, int i16, int i17) {
        readMailUI.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("kv_report_key", i16);
        bundle.putInt("kv_report_value", i17);
        d0.d(a3.f181961b, bundle, i.class, null);
    }

    public static void L6(ReadMailUI readMailUI) {
        readMailUI.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("download_url", readMailUI.D);
        bundle.putString("download_md5", readMailUI.E);
        d0.d(a3.f181961b, bundle, b.class, new q3(readMailUI));
    }

    public final void M6() {
        d0.d(a3.f181961b, null, e.class, new s3(this));
        d0.d(a3.f181961b, null, g.class, new u3(this));
        if (k1.f(this, "com.tencent.androidqqmail")) {
            this.f145710J = 3;
            N6();
            return;
        }
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("QQMAIL", 4);
        this.K = sharedPreferences;
        if (sharedPreferences == null) {
            return;
        }
        long j16 = sharedPreferences.getLong("qqmail_downloadid", -1L);
        this.F = j16;
        d0.d(a3.f181961b, new IPCLong(j16), d.class, new w3(this));
    }

    public final void N6() {
        int i16 = this.f145710J;
        if (i16 == 0) {
            this.f145729z.setText(R.string.hrv);
            return;
        }
        if (i16 == 1) {
            this.f145729z.setText(R.string.hrt);
            return;
        }
        if (i16 == 2) {
            this.f145729z.setText(R.string.hru);
            return;
        }
        if (i16 != 3) {
            return;
        }
        int i17 = this.M;
        String string = i17 > 99 ? "99+" : i17 > 0 ? Integer.toString(i17) : "";
        if (x8.K0(string)) {
            this.f145729z.setText(R.string.hrw);
        } else {
            this.f145729z.setText(String.format(a.r(this, R.string.hrx), string));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cca;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f145717n = (MailAddrsViewControl) findViewById(R.id.lei);
        this.f145719p = (MailAddrsViewControl) findViewById(R.id.lej);
        this.f145718o = (MailAddrsViewControl) findViewById(R.id.leh);
        this.f145720q = (TextView) findViewById(R.id.lk3);
        this.f145721r = findViewById(R.id.lk5);
        this.f145722s = (TextView) findViewById(R.id.lk8);
        this.f145723t = (TextView) findViewById(R.id.lk9);
        this.f145724u = (TextView) findViewById(R.id.lk7);
        this.f145725v = (LinearLayout) findViewById(R.id.lk1);
        this.f145726w = (MailAttachListLinearLayout) findViewById(R.id.lk0);
        this.f145715i = (ProgressBar) findViewById(R.id.lk4);
        this.f145716m = (ImageView) findViewById(R.id.lk6);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.an));
        ((y2) b2.f176944a).getClass();
        MailMMWebView mailMMWebView = new MailMMWebView(this, null, 0);
        this.f145714h = mailMMWebView;
        mailMMWebView.setBackgroundColor(getResources().getColor(R.color.an));
        ((FrameLayout) findViewById(R.id.ljt)).addView(this.f145714h);
        this.A = findViewById(R.id.j8a);
        this.f145727x = findViewById(R.id.j85);
        this.f145729z = (TextView) findViewById(R.id.j88);
        this.f145728y = (TextView) findViewById(R.id.j87);
        this.f145727x.setOnClickListener(new h4(this));
        this.f145720q.setOnClickListener(new j4(this));
        this.f145716m.setOnClickListener(new k4(this));
        this.f145724u.setOnClickListener(new l4(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new n4(this));
        setBackBtn(new o4(this));
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        S = displayMetrics.widthPixels / displayMetrics.scaledDensity;
        T = displayMetrics.heightPixels;
        this.f145714h.getSettings().w(ProtocolPackage.ServerEncoding);
        this.f145714h.getSettings().N(false);
        this.f145714h.getSettings().r(false);
        this.f145714h.getSettings().y(false);
        this.f145714h.getSettings().H(false);
        this.f145714h.getSettings().P(true);
        this.f145714h.R0();
        ((d2) this.f145714h).setEmbeddedTitleBarCompat(this.A);
        ((d2) this.f145714h).setEmbeddedBottomBar(this.f145727x);
        Intent intent = getContext().getIntent();
        byte[] bArr = new byte[112];
        bArr[25] = 1;
        bArr[16] = 1;
        bArr[57] = 1;
        bArr[63] = 1;
        bArr[61] = 1;
        bArr[70] = 1;
        bArr[68] = 1;
        bArr[82] = 1;
        bArr[111] = 1;
        intent.putExtra("hardcode_jspermission", new JsapiPermissionWrapper(bArr));
        getContext().setIntent(intent);
        MMWebView mMWebView = this.f145714h;
        v1 v1Var = u1.f177401a;
        r4 r4Var = new r4(this);
        ((s2) v1Var).getClass();
        mMWebView.setWebViewClient(new v3(mMWebView, true, r4Var, null));
        if (Q.equals("")) {
            try {
                Q += x8.d(getAssets().open("mail/lib.js"));
                R += x8.d(getAssets().open("mail/readmail.js"));
                P += "mail_css.innerHTML=`" + x8.d(getAssets().open("mail/qmail_webview.css")) + "`; document.head.appendChild(mail_css);";
            } catch (IOException e16) {
                m2.n("MicroMsg.ReadMailUI", e16, "", new Object[0]);
                m2.e("MicroMsg.ReadMailUI", "evaluateJavascript error " + e16.getMessage(), null);
            }
        }
        registerForContextMenu(this.f145714h);
        new m5(this).c(this.f145714h, this, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f145711e = getIntent().getLongExtra("msgid", -1L);
        this.f145712f = getIntent().getStringExtra("talker");
        m2.j("MicroMsg.ReadMailUI", "onCreate msgId %d, talker: %s", Long.valueOf(this.f145711e), this.f145712f);
        initView();
        M6();
        Bundle bundle2 = new Bundle();
        bundle2.putString("talker", this.f145712f);
        bundle2.putLong("msgid", this.f145711e);
        d0.d(a3.f181961b, bundle2, f.class, new bh3.d4(this));
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        int i16;
        if ((view instanceof WebView) && ((i16 = ((WebView) view).getHitTestResult().f204228a) == 5 || i16 == 8)) {
            return;
        }
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f145714h.setVisibility(8);
        this.f145714h.destroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.B) {
            M6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f145714h.stopLoading();
    }
}
