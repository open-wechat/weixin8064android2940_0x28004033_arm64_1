package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class p7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176583d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176584e;

    /* renamed from: f */
    public final /* synthetic */ String f176585f;

    /* renamed from: g */
    public final /* synthetic */ int f176586g;

    public p7(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, int i16) {
        this.f176583d = webViewUI;
        this.f176584e = mVar;
        this.f176585f = str;
        this.f176586g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f176583d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176584e) == null) {
            return;
        }
        mVar.N(this.f176585f, this.f176586g);
    }
}
