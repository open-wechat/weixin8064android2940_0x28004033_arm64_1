package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class za implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f177539d;

    public za(WebViewUI webViewUI) {
        this.f177539d = webViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f177539d;
        MMWebView mMWebView = webViewUI.f173760g;
        if (mMWebView != null) {
            com.tencent.xweb.h1 webViewClient = mMWebView.getWebViewClient();
            MMWebView mMWebView2 = webViewUI.f173760g;
            webViewClient.o(mMWebView2, mMWebView2.getUrl());
        }
    }
}
