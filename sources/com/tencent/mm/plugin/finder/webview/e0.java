package com.tencent.mm.plugin.finder.webview;

import android.content.Context;
import android.net.http.SslError;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.xweb.WebView;
import xb0.d4;
import yb0.k3;

/* loaded from: classes6.dex */
public final class e0 extends com.tencent.mm.plugin.webview.core.n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderWebViewHelper f128664a;

    public e0(FinderWebViewHelper finderWebViewHelper) {
        this.f128664a = finderWebViewHelper;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void b(WebView webView, String str) {
        m2.j("Finder.AdWebViewImpl", "onPageCommitVisible :" + str, null);
        m2.j("Finder.AdWebViewImpl", "webViewReady", null);
        this.f128664a.onWebViewReady();
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) {
        m2.j("Finder.AdWebViewImpl", "onPageFinished :" + str, null);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        m2.j("Finder.AdWebViewImpl", "onPageStarted :" + str, null);
        m2.j("Finder.AdWebViewImpl", "webViewReady", null);
        this.f128664a.onWebViewReady();
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void i(WebView webView, int i16, String str, String str2) {
        m2.j("Finder.AdWebViewImpl", "onReceivedError errorCode :" + i16 + " description:" + str + " failingUrl:" + str2, null);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void j(WebView webView, com.tencent.xweb.x0 x0Var, com.tencent.xweb.w0 w0Var) {
        StringBuilder sb6 = new StringBuilder("onReceivedError request :");
        sb6.append(x0Var);
        sb6.append(" error:");
        sb6.append(w0Var);
        sb6.append(" isForMain:");
        sb6.append(x0Var != null ? Boolean.valueOf(x0Var.isForMainFrame()) : null);
        m2.j("Finder.AdWebViewImpl", sb6.toString(), null);
        boolean z16 = false;
        if (x0Var != null && x0Var.isForMainFrame()) {
            z16 = true;
        }
        if (z16) {
            this.f128664a.onError();
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void k(WebView webView, com.tencent.xweb.x0 x0Var, com.tencent.xweb.y0 y0Var) {
        StringBuilder sb6 = new StringBuilder("onReceivedHttpError :");
        sb6.append(x0Var != null ? Boolean.valueOf(x0Var.isForMainFrame()) : null);
        m2.j("Finder.AdWebViewImpl", sb6.toString(), null);
        boolean z16 = false;
        if (x0Var != null && x0Var.isForMainFrame()) {
            z16 = true;
        }
        if (z16) {
            this.f128664a.onError();
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void l(WebView webView, com.tencent.xweb.l0 l0Var, SslError sslError) {
        m2.j("Finder.AdWebViewImpl", "onReceivedSslError", null);
        FinderWebViewHelper finderWebViewHelper = this.f128664a;
        String str = finderWebViewHelper.mCurrentURL;
        if (x8.K0(str)) {
            return;
        }
        if (finderWebViewHelper.sslErrorHandler == null && webView != null) {
            k3 k3Var = (k3) bv4.n0.c(k3.class);
            Context context = webView.getContext();
            ((d4) k3Var).getClass();
            finderWebViewHelper.sslErrorHandler = new com.tencent.mm.plugin.webview.ui.tools.t(context, webView);
        }
        com.tencent.mm.plugin.webview.ui.tools.m mVar = finderWebViewHelper.sslErrorHandler;
        if (mVar != null) {
            ((com.tencent.mm.plugin.webview.ui.tools.t) mVar).b(str, l0Var, sslError);
        }
        if (v9.f182561c) {
            return;
        }
        finderWebViewHelper.onError();
    }
}
