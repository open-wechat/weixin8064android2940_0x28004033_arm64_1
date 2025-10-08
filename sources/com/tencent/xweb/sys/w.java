package com.tencent.xweb.sys;

import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.tencent.xweb.z0;
import gg5.w3;
import java.util.Map;

/* loaded from: classes6.dex */
public class w extends z0 {

    /* renamed from: a, reason: collision with root package name */
    public final WebSettings f204580a;

    /* renamed from: b, reason: collision with root package name */
    public String f204581b = "";

    public w(WebView webView) {
        this.f204580a = webView.getSettings();
        g();
    }

    @Override // com.tencent.xweb.z0
    public void A(int i16) {
    }

    @Override // com.tencent.xweb.z0
    public void B(int i16) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f204580a.setForceDark(i16);
        }
    }

    @Override // com.tencent.xweb.z0
    public void C(boolean z16) {
        this.f204580a.setGeolocationEnabled(z16);
    }

    @Override // com.tencent.xweb.z0
    public void D(boolean z16) {
        this.f204580a.setJavaScriptCanOpenWindowsAutomatically(z16);
    }

    @Override // com.tencent.xweb.z0
    public void E(boolean z16) {
        this.f204580a.setJavaScriptEnabled(z16);
    }

    @Override // com.tencent.xweb.z0
    public void F(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        this.f204580a.setLayoutAlgorithm(layoutAlgorithm);
    }

    @Override // com.tencent.xweb.z0
    public void G(boolean z16) {
        this.f204580a.setLoadWithOverviewMode(z16);
    }

    @Override // com.tencent.xweb.z0
    public void H(boolean z16) {
        this.f204580a.setLoadsImagesAutomatically(z16);
    }

    @Override // com.tencent.xweb.z0
    public void I(boolean z16) {
        this.f204580a.setMediaPlaybackRequiresUserGesture(z16);
    }

    @Override // com.tencent.xweb.z0
    public void J(int i16) {
        this.f204580a.setMixedContentMode(i16);
    }

    @Override // com.tencent.xweb.z0
    public void K(WebSettings.RenderPriority renderPriority) {
        this.f204580a.setRenderPriority(renderPriority);
    }

    @Override // com.tencent.xweb.z0
    public void L(boolean z16) {
        this.f204580a.setSaveFormData(z16);
    }

    @Override // com.tencent.xweb.z0
    public void M(boolean z16) {
        this.f204580a.setSavePassword(z16);
    }

    @Override // com.tencent.xweb.z0
    public void N(boolean z16) {
        this.f204580a.setSupportZoom(z16);
    }

    @Override // com.tencent.xweb.z0
    public void O(int i16) {
        this.f204580a.setTextZoom(i16);
    }

    @Override // com.tencent.xweb.z0
    public void P(boolean z16) {
        this.f204580a.setUseWideViewPort(z16);
    }

    @Override // com.tencent.xweb.z0
    public void Q(String str) {
        this.f204581b = str;
        this.f204580a.setUserAgentString(str);
    }

    @Override // com.tencent.xweb.z0
    public void R(int i16) {
    }

    @Override // com.tencent.xweb.z0
    public void S(boolean z16) {
    }

    @Override // com.tencent.xweb.z0
    public void a(int i16) {
    }

    @Override // com.tencent.xweb.z0
    public boolean b() {
        return this.f204580a.getAllowFileAccess();
    }

    @Override // com.tencent.xweb.z0
    public boolean c() {
        return this.f204580a.getBlockNetworkImage();
    }

    @Override // com.tencent.xweb.z0
    public int d() {
        return 0;
    }

    @Override // com.tencent.xweb.z0
    public int e() {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f204580a.getForceDark();
        }
        return 0;
    }

    @Override // com.tencent.xweb.z0
    public int f() {
        return this.f204580a.getTextZoom();
    }

    @Override // com.tencent.xweb.z0
    public String g() {
        String str = this.f204581b;
        if (str == null || str.isEmpty()) {
            try {
                this.f204581b = this.f204580a.getUserAgentString();
            } catch (Throwable th6) {
                w3.d("SysWebViewSettings", "getUserAgentString error", th6);
            }
        }
        return this.f204581b;
    }

    @Override // com.tencent.xweb.z0
    public void h(boolean z16) {
        this.f204580a.setAllowFileAccess(z16);
    }

    @Override // com.tencent.xweb.z0
    public void i(boolean z16) {
        this.f204580a.setAllowFileAccessFromFileURLs(z16);
    }

    @Override // com.tencent.xweb.z0
    public void j(Map map) {
    }

    @Override // com.tencent.xweb.z0
    public void k(boolean z16) {
    }

    @Override // com.tencent.xweb.z0
    public void l(long j16) {
    }

    @Override // com.tencent.xweb.z0
    public void m(String str) {
    }

    @Override // com.tencent.xweb.z0
    public void n(boolean z16) {
    }

    @Override // com.tencent.xweb.z0
    public void o(boolean z16) {
    }

    @Override // com.tencent.xweb.z0
    public void p(boolean z16) {
    }

    @Override // com.tencent.xweb.z0
    public void q(boolean z16) {
        this.f204580a.setBlockNetworkImage(z16);
    }

    @Override // com.tencent.xweb.z0
    public void r(boolean z16) {
        this.f204580a.setBuiltInZoomControls(z16);
    }

    @Override // com.tencent.xweb.z0
    public void s(int i16) {
        this.f204580a.setCacheMode(i16);
    }

    @Override // com.tencent.xweb.z0
    public void t(boolean z16) {
        this.f204580a.setDatabaseEnabled(z16);
    }

    @Override // com.tencent.xweb.z0
    public void u(String str) {
        this.f204580a.setDatabasePath(str);
    }

    @Override // com.tencent.xweb.z0
    public void v(int i16) {
        this.f204580a.setDefaultFontSize(i16);
    }

    @Override // com.tencent.xweb.z0
    public void w(String str) {
        this.f204580a.setDefaultTextEncodingName(str);
    }

    @Override // com.tencent.xweb.z0
    public void x(int i16) {
        this.f204580a.setDisabledActionModeMenuItems(i16);
    }

    @Override // com.tencent.xweb.z0
    public void y(boolean z16) {
        this.f204580a.setDisplayZoomControls(z16);
    }

    @Override // com.tencent.xweb.z0
    public void z(boolean z16) {
        this.f204580a.setDomStorageEnabled(z16);
    }
}
