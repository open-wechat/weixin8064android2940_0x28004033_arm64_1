package com.tencent.mm.plugin.webview.ui.tools;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelbiz.WXGetA8Key;
import com.tencent.mm.ui.MMActivity;
import wq4.sz2;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes9.dex */
public class SDKOAuthGetA8KeyUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f173635o = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f173636e;

    /* renamed from: f, reason: collision with root package name */
    public String f173637f;

    /* renamed from: g, reason: collision with root package name */
    public String f173638g;

    /* renamed from: h, reason: collision with root package name */
    public String f173639h;

    /* renamed from: i, reason: collision with root package name */
    public int f173640i = -1;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f173641m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f173642n;

    public final void K6(BaseResp baseResp, String str) {
        Bundle bundle = new Bundle();
        baseResp.toBundle(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = str;
        args.bundle = bundle;
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.h(bundle);
        args.flags = 268435456;
        MMessageActV2.send(this, args);
    }

    public final void L6() {
        WXGetA8Key.Resp resp = new WXGetA8Key.Resp();
        resp.errCode = -2;
        K6(resp, this.f173639h);
    }

    public final void M6() {
        int i16 = getResources().getConfiguration().orientation;
        View viewFindViewById = findViewById(R.id.tep);
        if (viewFindViewById != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams.bottomMargin = i16 == 2 ? is4.a.b(this, 12) : i16 == 1 ? is4.a.b(this, 96) : 0;
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45442eb4;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        M6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.d().a(233, this);
        this.f173636e = getIntent().getStringExtra("key_url");
        String stringExtra = getIntent().getStringExtra("key_app_id");
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
        if (mVarG != null) {
            this.f173637f = mVarG.field_appName;
            this.f173638g = mVarG.field_appIconUrl;
            this.f173639h = mVarG.field_packageName;
        }
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        com.tencent.mm.ui.y9 controller = getController();
        Object obj = u3.j.f369215a;
        controller.X0(this, u3.f.a(this, R.color.aaw));
        getController().F0(u3.f.a(this, R.color.aaw));
        ((TextView) findViewById(R.id.u2g)).setOnClickListener(new q1(this));
        ImageView imageView = (ImageView) findViewById(R.id.hk8);
        TextView textView = (TextView) findViewById(R.id.tad);
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.native_oauth_default_head_img;
        fVar.f417300u = getResources().getDimension(R.dimen.a9i);
        fVar.f417299t = true;
        vu0.a.b().h(this.f173638g, imageView, fVar.a());
        textView.setText(this.f173637f);
        TextView textView2 = (TextView) findViewById(R.id.olw);
        textView2.setText(R.string.h8g);
        textView2.getPaint().setFakeBoldText(true);
        ((TextView) findViewById(R.id.f39815w0)).setText(R.string.o1d);
        Button button = (Button) findViewById(R.id.shh);
        Button button2 = (Button) findViewById(R.id.shr);
        button.setOnClickListener(new r1(this));
        button2.setOnClickListener(new s1(this));
        M6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(233, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        L6();
        finish();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof q20.k) {
            com.tencent.mm.modelsimple.j0 j0Var = (com.tencent.mm.modelsimple.j0) ((q20.k) n1Var);
            if (j0Var.Q() == this.f173640i) {
                com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173641m;
                if (r3Var != null) {
                    r3Var.dismiss();
                }
                if (i16 == 0 && i17 == 0 && com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthGetA8KeyUI", "onGetA8KeySceneEnd, redirectUrl = " + j0Var.S(), null);
                    WXGetA8Key.Resp resp = new WXGetA8Key.Resp();
                    resp.redirectUrl = j0Var.S();
                    K6(resp, this.f173639h);
                    finish();
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthGetA8KeyUI", "onGetA8KeySceneEnd, errType = " + i16 + ", errCode = " + i17 + ", errMsg = " + str, null);
                com.tencent.mm.modelbase.o oVar = j0Var.f67210e;
                String string = com.tencent.mm.sdk.platformtools.x8.K0(((sz2) oVar.f66621b.f66604a).f410316y) ? getString(R.string.l8c) : ((sz2) oVar.f66621b.f66604a).f410316y;
                com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f173642n;
                if (g0Var != null) {
                    g0Var.dismiss();
                }
                this.f173642n = tw4.e1.F(this, string, getString(R.string.obd), true, new u1(this, str));
            }
        }
    }
}
