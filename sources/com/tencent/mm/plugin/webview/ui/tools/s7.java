package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class s7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176690d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176691e;

    /* renamed from: f */
    public final /* synthetic */ String f176692f;

    /* renamed from: g */
    public final /* synthetic */ int f176693g;

    public s7(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, int i16) {
        this.f176690d = webViewUI;
        this.f176691e = mVar;
        this.f176692f = str;
        this.f176693g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f176690d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176691e) == null) {
            return;
        }
        mVar.n0(this.f176692f, this.f176693g);
    }
}
