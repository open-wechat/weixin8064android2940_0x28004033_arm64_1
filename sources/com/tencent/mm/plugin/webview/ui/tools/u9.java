package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class u9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176752d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176753e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f176754f;

    /* renamed from: g */
    public final /* synthetic */ String f176755g;

    /* renamed from: h */
    public final /* synthetic */ long f176756h;

    /* renamed from: i */
    public final /* synthetic */ int f176757i;

    /* renamed from: m */
    public final /* synthetic */ float f176758m;

    public u9(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, String str, long j16, int i16, float f16) {
        this.f176752d = webViewUI;
        this.f176753e = mVar;
        this.f176754f = vVar;
        this.f176755g = str;
        this.f176756h = j16;
        this.f176757i = i16;
        this.f176758m = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        WebViewUI webViewUI = this.f176752d;
        if (webViewUI == null || webViewUI.isFinishing() || this.f176753e == null || (vVar = this.f176754f) == null || !vVar.c().f(42)) {
            return;
        }
        this.f176753e.A(this.f176755g, this.f176756h, this.f176757i, this.f176758m);
    }
}
