package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class h9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n7 f174763d;

    public h9(n7 n7Var) {
        this.f174763d = n7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI;
        MMWebView mMWebView;
        n7 n7Var = this.f174763d;
        if (n7Var.f175795e.get() == null || ((WebViewUI) n7Var.f175795e.get()).isFinishing() || (mMWebView = (webViewUI = (WebViewUI) n7Var.f175795e.get()).f173760g) == null) {
            return;
        }
        mMWebView.evaluateJavascript("javascript:(function(){return window.getComputedStyle(document.body,null).backgroundColor})()", new ia(webViewUI));
    }
}
