package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class kb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f175555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f175556e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f175557f;

    public kb(WebViewUI webViewUI, int i16, int i17) {
        this.f175557f = webViewUI;
        this.f175555d = i16;
        this.f175556e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f175557f;
        gj4.m mVar = webViewUI.f173806x0;
        if (mVar != null) {
            mVar.J(this.f175555d, this.f175556e);
        }
        b4 b4Var = webViewUI.f173790s;
        if (b4Var != null) {
            b4Var.f173894g = false;
            b4Var.b();
        }
    }
}
