package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class ga implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f174712d;

    public ga(WebViewUI webViewUI) {
        this.f174712d = webViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMWebView mMWebView = this.f174712d.f173760g;
        if (mMWebView != null) {
            mMWebView.requestLayout();
        }
    }
}
