package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class r7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176664d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176665e;

    /* renamed from: f */
    public final /* synthetic */ String f176666f;

    /* renamed from: g */
    public final /* synthetic */ int f176667g;

    public r7(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, int i16) {
        this.f176664d = webViewUI;
        this.f176665e = mVar;
        this.f176666f = str;
        this.f176667g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f176664d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176665e) == null) {
            return;
        }
        mVar.o0(this.f176666f, this.f176667g);
    }
}
