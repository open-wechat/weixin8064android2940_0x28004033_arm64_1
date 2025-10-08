package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.jj5;
import wq4.kq5;
import wq4.ug3;
import wq4.xi6;
import wq4.zi6;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes6.dex */
public class SDKOAuthAppDataUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public String B;
    public String C;
    public int D;
    public int E;
    public String F;
    public String G;

    /* renamed from: e */
    public com.tencent.mm.plugin.webview.model.f3 f173597e;

    /* renamed from: f */
    public jj5 f173598f;

    /* renamed from: g */
    public k1 f173599g;

    /* renamed from: h */
    public String f173600h;

    /* renamed from: i */
    public String f173601i;

    /* renamed from: m */
    public String f173602m;

    /* renamed from: n */
    public String f173603n;

    /* renamed from: o */
    public long f173604o;

    /* renamed from: p */
    public int f173605p;

    /* renamed from: r */
    public String f173607r;

    /* renamed from: t */
    public com.tencent.mm.ui.widget.dialog.r3 f173609t;

    /* renamed from: u */
    public SendAuth.Options f173610u;

    /* renamed from: v */
    public d1 f173611v;

    /* renamed from: w */
    public LinkedList f173612w;

    /* renamed from: x */
    public com.tencent.mm.protobuf.g f173613x;

    /* renamed from: y */
    public zi6 f173614y;

    /* renamed from: z */
    public LinkedList f173615z;

    /* renamed from: q */
    public boolean f173606q = false;

    /* renamed from: s */
    public int f173608s = 2;
    public boolean A = false;

    public static void K6(SDKOAuthAppDataUI sDKOAuthAppDataUI, boolean z16) {
        String str;
        sDKOAuthAppDataUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthAppDataUI", "accept go  MPGdprPolicyUtil.checkPolicy", null);
        if (z16) {
            sDKOAuthAppDataUI.f173599g.f175532g.f403368f = 1;
        } else {
            sDKOAuthAppDataUI.f173599g.f175532g.f403368f = 2;
        }
        boolean z17 = sDKOAuthAppDataUI.f173598f.f402450o;
        try {
            com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(sDKOAuthAppDataUI.f173599g.f175532g.toByteArray());
            com.tencent.mm.ui.widget.dialog.r3 r3Var = sDKOAuthAppDataUI.f173609t;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            sDKOAuthAppDataUI.f173609t = tw4.e1.P(sDKOAuthAppDataUI, null, sDKOAuthAppDataUI.getString(R.string.zq), true, true, new e1(sDKOAuthAppDataUI));
            LinkedList linkedList = sDKOAuthAppDataUI.f173615z;
            int i16 = sDKOAuthAppDataUI.f173605p;
            Boolean boolValueOf = Boolean.valueOf(z17);
            StringBuilder sb6 = new StringBuilder("\u7528\u6237\u64cd\u4f5c\u7ed3\u679c\uff1a1\n\u5df2\u6388\u6743\u9009\u9879\uff1a");
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb6.append((String) it.next());
                sb6.append(", \n");
            }
            sb6.append("\u7528\u6237\u5934\u50cfid\uff1a");
            sb6.append(i16);
            sb6.append("\n");
            String str2 = "";
            try {
                kq5 kq5Var = new kq5();
                kq5Var.parseFrom(gVar.g());
                Iterator it5 = kq5Var.f403366d.iterator();
                while (it5.hasNext()) {
                    xi6 xi6Var = (xi6) it5.next();
                    str2 = str2 + String.format("status_id: %s, status_value: %s\n", Integer.valueOf(xi6Var.f414367d), Integer.valueOf(xi6Var.f414368e));
                }
                str2 = str2 + "submit_value: " + kq5Var.f403368f + "\n";
                str = str2 + "isHaveGameCenterPage: " + boolValueOf + "\n";
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOauthUtil", "parse proto fail, %s", e16.getMessage());
                str = str2;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthAppDataUI", "auth result: %s", ((Object) sb6) + str);
            if (sDKOAuthAppDataUI.f173606q) {
                sDKOAuthAppDataUI.f173597e.i(1, sDKOAuthAppDataUI.f173615z, sDKOAuthAppDataUI.f173605p, sDKOAuthAppDataUI.f173607r, gVar, z17);
            } else {
                sDKOAuthAppDataUI.f173597e.j(1, sDKOAuthAppDataUI.f173615z, sDKOAuthAppDataUI.f173605p, sDKOAuthAppDataUI.B, sDKOAuthAppDataUI.D, gVar, Boolean.valueOf(z17), sDKOAuthAppDataUI.A);
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthAppDataUI", "ByteString create failed", null);
        }
    }

    public final void L6() throws Exception {
        MMNeat7extView mMNeat7extView = (MMNeat7extView) findViewById(R.id.a7y);
        mMNeat7extView.b(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Sa(getContext(), this.f173614y.f416047f.f394836d, (int) mMNeat7extView.getTextSize()));
        mMNeat7extView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(mMNeat7extView, new com.tencent.mm.pluginsdk.ui.span.w0(mMNeat7extView.getContext())));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cin;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Exception {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthAppDataUI", "onCreate", null);
        super.onCreate(bundle);
        rg0.j1.d().a(1346, this);
        rg0.j1.d().a(1137, this);
        Intent intent = getIntent();
        this.f173615z = new LinkedList(intent.getStringArrayListExtra("has_selected_scope"));
        this.f173600h = intent.getStringExtra("0");
        this.f173601i = intent.getStringExtra("1");
        try {
            this.f173598f = (jj5) new jj5().parseFrom(intent.getByteArrayExtra("2"));
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthAppDataUI", "SdkOauthAuthorizeResp parseFrom byteArray failed", null);
        }
        this.f173602m = intent.getStringExtra("4");
        this.f173603n = intent.getStringExtra("7");
        boolean booleanExtra = intent.getBooleanExtra("auth_from_scan", false);
        this.f173606q = booleanExtra;
        if (booleanExtra) {
            this.f173608s = 3;
            String stringExtra = intent.getStringExtra("auth_raw_url");
            this.f173607r = stringExtra;
            this.f173597e = new com.tencent.mm.plugin.webview.model.f3(this, true, this.f173600h, stringExtra);
        } else {
            this.f173597e = new com.tencent.mm.plugin.webview.model.f3(this, this.f173600h, this.f173601i, this.f173602m, this.f173603n);
        }
        this.f173605p = intent.getIntExtra("3", -1);
        this.A = intent.getBooleanExtra("auth_isoption1", false);
        this.B = intent.getStringExtra("key_open_sdk_token");
        this.C = intent.getStringExtra("key_open_sdk_pkg_name");
        this.D = intent.getIntExtra("key_open_sdk_authentication_result", -1);
        this.E = intent.getIntExtra("key_open_sdk_version", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthAppDataUI", "pkgName:%s, authenticationResult:%d, openSDKVersion:%d", this.C, Integer.valueOf(this.D), Integer.valueOf(this.E));
        jj5 jj5Var = this.f173598f;
        this.F = jj5Var.f402444f;
        this.G = jj5Var.f402443e;
        Bundle bundleExtra = intent.getBundleExtra("send_auth_option");
        if (bundleExtra != null) {
            SendAuth.Options options = new SendAuth.Options();
            this.f173610u = options;
            options.fromBundle(bundleExtra);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthAppDataUI", "options.callbackClassName: " + this.f173610u.callbackClassName + "  options.callbackFlags: " + this.f173610u.callbackFlags, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthAppDataUI", "SendAuth.options, bundle is null", null);
        }
        com.tencent.mm.protobuf.g gVar = this.f173598f.A;
        if (gVar != null && gVar.f181696a.length > 0) {
            ug3 ug3Var = new ug3();
            try {
                ug3Var.parseFrom(gVar.g());
                this.f173612w = ug3Var.f411588d;
                this.f173613x = ug3Var.f411589e;
                this.f173614y = ug3Var.f411590f;
            } catch (IOException unused2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthAppDataUI", "GetUserGrantInfoBuffer parseFrom byteArray failed", null);
            }
        }
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        ((TextView) findViewById(R.id.hzy)).setOnClickListener(new f1(this));
        ImageView imageView = (ImageView) findViewById(R.id.k74);
        TextView textView = (TextView) findViewById(R.id.k78);
        textView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        textView.getPaint().setStrokeWidth(0.8f);
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.native_oauth_default_head_img;
        fVar.f417300u = getResources().getDimension(R.dimen.a9i);
        fVar.f417299t = true;
        fVar.f417281b = true;
        fVar.f417286g = rd3.g.a();
        vu0.a.b().h(this.f173614y.f416045d.f395616d, imageView, fVar.a());
        textView.setText(this.f173614y.f416045d.f395617e);
        ((TextView) findViewById(R.id.k79)).setText(this.f173614y.f416045d.f395618f);
        TextView textView2 = (TextView) findViewById(R.id.a7x);
        textView2.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        textView2.getPaint().setStrokeWidth(0.8f);
        textView2.setText(this.f173614y.f416045d.f395619g);
        this.f173599g = new k1(this, getContext(), this.f173614y.f416046e.f415260d, this.f173598f);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.a84);
        recyclerView.setAdapter(this.f173599g);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.Q(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        L6();
        Button button = (Button) findViewById(R.id.iom);
        Button button2 = (Button) findViewById(R.id.ior);
        this.f173604o = System.currentTimeMillis();
        button.setOnClickListener(new g1(this));
        button2.setOnClickListener(new h1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173609t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        rg0.j1.d().s(1346, this);
        rg0.j1.d().s(1137, this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthAppDataUI", "onDestroy", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        vk4.b.INSTANCE.a(this.f173600h, this.f173604o, 0, this.f173608s, 5, 1, 0);
        this.f173597e.d(-2, this.f173610u, this.B, this.D, this.A);
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthAppDataUI", "onPause", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthAppDataUI", "onResume", null);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            vk4.b.INSTANCE.a(this.f173600h, this.f173604o, 2, this.f173608s, 5, 1, i17);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173609t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (n1Var instanceof com.tencent.mm.plugin.webview.model.n1) {
            this.f173597e.r(this, this.B, this.E, this.C, this.D, this.F, this.G, i16, i17, str, n1Var, this.f173610u, this.A);
        } else if (n1Var instanceof com.tencent.mm.plugin.webview.model.l1) {
            this.f173597e.q(i16, i17, str, n1Var, this.f173610u);
        }
    }
}
