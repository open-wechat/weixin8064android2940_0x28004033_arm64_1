package com.tencent.xweb;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;

/* loaded from: classes6.dex */
public class h1 {
    public y0 A(WebView webView, String str) {
        return null;
    }

    public boolean B(WebView webView, x0 x0Var) {
        if (x0Var == null || x0Var.getUrl() == null) {
            return false;
        }
        return C(webView, x0Var.getUrl().toString());
    }

    public boolean C(WebView webView, String str) {
        return this instanceof o02.h;
    }

    public void l(WebView webView, String str, boolean z16) {
    }

    public void m(WebView webView, String str) {
    }

    public void n(WebView webView, String str) {
    }

    public void o(WebView webView, String str) {
    }

    public void p(WebView webView, String str, Bitmap bitmap) {
    }

    public void q(WebView webView, int i16, String str, String str2) {
    }

    public void r(WebView webView, x0 x0Var, w0 w0Var) {
    }

    public void s(WebView webView, u uVar, String str, String str2) {
        uVar.cancel();
    }

    public void t(WebView webView, x0 x0Var, y0 y0Var) {
    }

    public void u(WebView webView, l0 l0Var, SslError sslError) {
        l0Var.cancel();
    }

    public boolean v(WebView webView, j0 j0Var) {
        return true;
    }

    public void w(WebView webView, float f16, float f17) {
    }

    public boolean x(WebView webView, int i16, String str, String str2) {
        return false;
    }

    public y0 y(WebView webView, x0 x0Var) {
        return A(webView, x0Var.getUrl().toString());
    }

    public y0 z(WebView webView, x0 x0Var, Bundle bundle) {
        return null;
    }
}
