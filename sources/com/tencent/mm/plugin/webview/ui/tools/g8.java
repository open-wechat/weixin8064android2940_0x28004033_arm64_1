package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class g8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f174708d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f174709e;

    /* renamed from: f */
    public final /* synthetic */ String f174710f;

    public g8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str) {
        this.f174708d = webViewUI;
        this.f174709e = mVar;
        this.f174710f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f174708d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f174709e) == null) {
            return;
        }
        mVar.V(this.f174710f);
    }
}
