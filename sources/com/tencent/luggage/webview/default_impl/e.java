package com.tencent.luggage.webview.default_impl;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import zc.n0;
import zc.o0;
import zc.p0;

/* loaded from: classes6.dex */
public class e extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ we.a f29244a;

    public e(f fVar, we.a aVar) {
        this.f29244a = aVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) throws Throwable {
        ((n0) this.f29244a).b(str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        o0 o0Var = ((n0) this.f29244a).f443423a;
        o0Var.f443436s = false;
        o0Var.f443434q = str;
        o0Var.f443430m.f380921d.getClass();
        p0 p0Var = o0Var.f443428h;
        if (p0Var != null) {
            p0Var.c(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return ((n0) this.f29244a).c(webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ((n0) this.f29244a).a(str);
        return false;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return ((n0) this.f29244a).c(str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        ((n0) this.f29244a).a(webResourceRequest.getUrl().toString());
        return false;
    }
}
