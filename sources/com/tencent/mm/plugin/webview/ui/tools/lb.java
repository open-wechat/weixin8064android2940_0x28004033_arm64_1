package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class lb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f175604d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f175605e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f175606f;

    public lb(WebViewUI webViewUI, int i16, int i17) {
        this.f175606f = webViewUI;
        this.f175604d = i16;
        this.f175605e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f175606f;
        gj4.m mVar = webViewUI.f173806x0;
        if (mVar != null) {
            mVar.J(this.f175604d, this.f175605e);
        }
        if (webViewUI.f173790s == null || !webViewUI.f8()) {
            return;
        }
        b4 b4Var = webViewUI.f173790s;
        b4Var.f173894g = true;
        b4Var.c();
    }
}
