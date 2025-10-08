package com.tencent.mm.model.gdpr.ui;

import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.MMWebViewWithJsApi;
import com.tencent.mm.plugin.webview.ui.tools.widget.o4;
import com.tencent.mm.plugin.webview.ui.tools.widget.p2;
import com.tencent.mm.plugin.webview.ui.tools.widget.r1;
import com.tencent.mm.plugin.webview.ui.tools.widget.s1;
import com.tencent.mm.plugin.webview.ui.tools.widget.u1;
import com.tencent.mm.plugin.webview.ui.tools.widget.v1;
import com.tencent.mm.plugin.webview.ui.tools.widget.v3;
import com.tencent.mm.plugin.webview.ui.tools.widget.z1;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMFalseProgressBar;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.Locale;
import rg0.j1;
import rt0.d;
import rt0.g;
import tw4.a;
import uc.f;
import vj0.b;
import xb0.s2;
import xb0.v2;
import zc1.n0;
import zc1.o0;

@a(1)
/* loaded from: classes6.dex */
public class MPGdprPolicyUI extends MMActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final String f66274m = "https://" + w9.a(R.string.fyt) + "/cgi-bin/newreadtemplate?t=gdpr/confirm&business=%s&lang=%s&cc=%s";

    /* renamed from: e, reason: collision with root package name */
    public MMFalseProgressBar f66275e;

    /* renamed from: f, reason: collision with root package name */
    public MMWebView f66276f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.model.gdpr.a f66277g;

    /* renamed from: h, reason: collision with root package name */
    public String f66278h;

    /* renamed from: i, reason: collision with root package name */
    public ResultReceiver f66279i;

    @Override // com.tencent.mm.ui.MMActivity
    public void dealContentView(View view) {
        super.dealContentView(view);
        ((v2) z1.f177458a).getClass();
        MMWebViewWithJsApi mMWebViewWithJsApiA = o4.a(this);
        this.f66276f = mMWebViewWithJsApiA;
        mMWebViewWithJsApiA.getSettings().z(true);
        this.f66276f.getSettings().E(true);
        this.f66276f.getSettings().I(false);
        this.f66276f.getSettings().J(0);
        this.f66276f.getSettings().Q(o0.a(getContext(), this.f66276f.getSettings().g(), (n0) f.a(n0.class)));
        this.f66276f.getView().setHorizontalScrollBarEnabled(false);
        this.f66276f.getView().setVerticalScrollBarEnabled(false);
        this.f66276f.getSettings().r(true);
        this.f66276f.getSettings().P(true);
        this.f66276f.getSettings().G(true);
        this.f66276f.getSettings().M(false);
        this.f66276f.getSettings().L(false);
        this.f66276f.getSettings().C(true);
        this.f66276f.getSettings().D(true);
        this.f66276f.getSettings().l(10485760L);
        this.f66276f.getSettings().m(getContext().getDir("webviewcache", 0).getAbsolutePath());
        this.f66276f.getSettings().k(true);
        this.f66276f.getSettings().t(true);
        this.f66276f.getSettings().u(b.Y() + "databases/");
        Bundle bundle = new Bundle(1);
        bundle.putBoolean("KInitialParam_Force_wcPrivacyPolicyResult_DoInService", true);
        MMWebView mMWebView = this.f66276f;
        v1 v1Var = u1.f177401a;
        d dVar = new d(this);
        ((s2) v1Var).getClass();
        mMWebView.setWebViewClient(new v3(mMWebView, false, dVar, bundle));
        MMWebView mMWebView2 = this.f66276f;
        s1 s1Var = r1.f177349a;
        rt0.f fVar = new rt0.f(this);
        ((s2) s1Var).getClass();
        mMWebView2.setWebChromeClient(new p2(mMWebView2, fVar));
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.addView(this.f66276f, -1, -1);
        MMFalseProgressBar mMFalseProgressBar = new MMFalseProgressBar(this);
        this.f66275e = mMFalseProgressBar;
        mMFalseProgressBar.setProgressDrawable(is4.a.i(this, R.drawable.f38749ap4));
        frameLayout.addView(this.f66275e, -1, is4.a.b(this, 3));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        ResultReceiver resultReceiver = this.f66279i;
        if (resultReceiver != null) {
            if (resultReceiver != null) {
                resultReceiver.send(-1, null);
            }
            this.f66279i = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (getIntent() != null) {
                ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("MPGdprPolicyUI_KEY_RECEIVER");
                this.f66279i = resultReceiver;
                if (resultReceiver != null) {
                    com.tencent.mm.model.gdpr.a aVarA = com.tencent.mm.model.gdpr.a.a(getIntent().getStringExtra("MPGdprPolicyUI_KEY_BUSINESS"));
                    this.f66277g = aVarA;
                    if (aVarA != null) {
                        this.f66278h = getIntent().getStringExtra("MPGdprPolicyUI_KEY_APPID");
                        return;
                    }
                    m2.e("MicroMsg.MPGdprPolicyUI", "onCreate get empty business", null);
                    ResultReceiver resultReceiver2 = this.f66279i;
                    if (resultReceiver2 != null) {
                        resultReceiver2.send(-1, null);
                    }
                    finish();
                    return;
                }
            }
            finish();
        } catch (Exception e16) {
            m2.e("MicroMsg.MPGdprPolicyUI", "onCreate get receiver ex = %s", e16);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            try {
                this.f66276f.destroy();
            } catch (Exception e16) {
                m2.e("MicroMsg.MPGdprPolicyUI", "destroy WebView e = %s", e16);
            }
        } finally {
            this.f66276f = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || !this.f66276f.canGoBack()) {
            return super.onKeyDown(i16, keyEvent);
        }
        this.f66276f.goBack();
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        setBackBtn(new g(this), R.raw.actionbar_icon_dark_close);
        setActionbarColor(-1);
        this.f66276f.loadUrl(String.format(Locale.US, f66274m, this.f66277g.f66263d, k2.f(this), (String) j1.u().d().l(274436, null)));
    }
}
