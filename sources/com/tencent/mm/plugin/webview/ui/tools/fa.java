package com.tencent.mm.plugin.webview.ui.tools;

import android.webkit.WebSettings;

/* loaded from: classes6.dex */
public class fa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f174126d;

    public fa(WebViewUI webViewUI) {
        this.f174126d = webViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebSettings.RenderPriority renderPriority = WebViewUI.f173739k3;
        WebViewUI webViewUI = this.f174126d;
        webViewUI.getClass();
        try {
            webViewUI.P2.d();
            webViewUI.f173760g.stopLoading();
            webViewUI.f173760g.removeAllViews();
            webViewUI.f173760g.clearView();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "forceQuit, ex = " + e16.getMessage(), null);
        }
        gj4.m mVar = webViewUI.f173806x0;
        if (mVar != null) {
            mVar.m();
        }
        try {
            webViewUI.f173760g.destroy();
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUI", "forceQuit, viewWV destroy, ex = %s", e17.getMessage());
        }
        webViewUI.finish();
        com.tencent.mm.sdk.platformtools.m2.b();
    }
}
