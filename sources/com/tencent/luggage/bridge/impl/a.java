package com.tencent.luggage.bridge.impl;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import vc.n;

/* loaded from: classes6.dex */
public class a extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ BridgedAndroidWebView f28729a;

    public a(BridgedAndroidWebView bridgedAndroidWebView) {
        this.f28729a = bridgedAndroidWebView;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) throws Throwable {
        ((n) this.f28729a.f28727d.f380921d).f380926a.a();
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f28729a.f28727d.f380921d.getClass();
    }
}
