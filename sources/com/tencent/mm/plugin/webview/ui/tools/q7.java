package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class q7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176625d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176626e;

    /* renamed from: f */
    public final /* synthetic */ String f176627f;

    /* renamed from: g */
    public final /* synthetic */ int f176628g;

    public q7(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, int i16) {
        this.f176625d = webViewUI;
        this.f176626e = mVar;
        this.f176627f = str;
        this.f176628g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f176625d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176626e) == null) {
            return;
        }
        mVar.r0(this.f176627f, this.f176628g);
    }
}
