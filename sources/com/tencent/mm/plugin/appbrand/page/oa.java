package com.tencent.mm.plugin.appbrand.page;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: classes6.dex */
public class oa extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ pa f81853a;

    public oa(pa paVar) {
        this.f81853a = paVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f81853a.f81904e.c(str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f81853a.f81904e.getClass();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslError.getPrimaryError() != 3) {
            sslErrorHandler.cancel();
        } else if (this.f81853a.f81904e.b(sslError.getCertificate())) {
            sslErrorHandler.proceed();
        } else {
            sslErrorHandler.cancel();
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        return this.f81853a.f81904e.a(str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null || com.tencent.mm.sdk.platformtools.x8.K0(webResourceRequest.getUrl().toString())) {
            return null;
        }
        return this.f81853a.f81904e.a(webResourceRequest.getUrl().toString());
    }
}
