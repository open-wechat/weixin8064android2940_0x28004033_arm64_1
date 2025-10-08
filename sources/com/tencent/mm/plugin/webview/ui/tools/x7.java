package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class x7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f177470d;

    public x7(n7 n7Var, WebViewUI webViewUI) {
        this.f177470d = webViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f177470d;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        webViewUI.setMMSubTitle((String) null);
    }
}
