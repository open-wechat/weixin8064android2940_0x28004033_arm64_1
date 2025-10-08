package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes6.dex */
public class ShowWxPayAgreementsUI extends MMActivity {

    /* renamed from: e */
    public MMWebView f169818e;

    /* renamed from: f */
    public Button f169819f;

    /* renamed from: g */
    public Button f169820g;

    /* renamed from: h */
    public View f169821h;

    /* renamed from: i */
    public String f169822i;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShowWxPayAgreementsUI", "onRefreshed", null);
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cni;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15236, 1);
        getSupportActionBar().o();
        overridePendingTransition(R.anim.df, R.anim.p);
        getIntent().getIntExtra("agreement_type", 0);
        MMWebView mMWebView = (MMWebView) getContentView().findViewById(R.id.o4);
        mMWebView.getClass();
        this.f169818e = mMWebView;
        mMWebView.getSettings().E(true);
        this.f169818e.addJavascriptInterface(new q0(null), "privacyPageTools");
        this.f169819f = (Button) findViewById(R.id.o1);
        this.f169820g = (Button) findViewById(R.id.ny);
        this.f169822i = getIntent().getStringExtra("agreement_content");
        this.f169821h = findViewById(R.id.nq);
        if (oj.C()) {
            this.f169821h.setBackground(getContext().getResources().getDrawable(R.raw.wxpay_agreement_bg_dark));
        } else {
            this.f169821h.setBackground(getContext().getResources().getDrawable(R.raw.wxpay_agreement_bg_normal));
        }
        this.f169820g.setOnClickListener(new o0(this));
        this.f169819f.setOnClickListener(new p0(this));
        this.f169818e.setWebViewClient(new m0(this));
        if (getContext().getApplicationInfo().targetSdkVersion >= 29) {
            this.f169818e.loadData(Base64.encodeToString(this.f169822i.getBytes(), 0), "text/html; charset=UTF-8", "base64");
        } else {
            this.f169818e.loadData(this.f169822i, "text/html; charset=UTF-8", null);
        }
        yb0.c3 c3Var = (yb0.c3) bv4.n0.c(yb0.c3.class);
        AppCompatActivity context = getContext();
        ((xb0.t3) c3Var).getClass();
        int iA = vk4.b0.a(context);
        if (iA < 1 || iA > 8) {
            iA = 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShowWxPayAgreementsUI", "localSetFontSize, fontSize = " + iA, null);
        switch (iA) {
            case 1:
                this.f169818e.getSettings().O(80);
                break;
            case 2:
                this.f169818e.getSettings().O(100);
                break;
            case 3:
                this.f169818e.getSettings().O(110);
                break;
            case 4:
                this.f169818e.getSettings().O(112);
                break;
            case 5:
                this.f169818e.getSettings().O(112);
                break;
            case 6:
                this.f169818e.getSettings().O(140);
                break;
            case 7:
                this.f169818e.getSettings().O(155);
                break;
            case 8:
                this.f169818e.getSettings().O(165);
                break;
            default:
                this.f169818e.getSettings().O(100);
                break;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MMWebView mMWebView = this.f169818e;
        if (mMWebView != null) {
            mMWebView.destroy();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            return true;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
