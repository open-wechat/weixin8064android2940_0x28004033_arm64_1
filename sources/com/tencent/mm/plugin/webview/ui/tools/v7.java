package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class v7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176774d;

    public v7(n7 n7Var, WebViewUI webViewUI) {
        this.f176774d = webViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f176774d;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        webViewUI.setMMSubTitle(R.string.l75);
    }
}
