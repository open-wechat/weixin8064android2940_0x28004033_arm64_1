package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class o7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176566d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176567e;

    /* renamed from: f */
    public final /* synthetic */ String f176568f;

    /* renamed from: g */
    public final /* synthetic */ int f176569g;

    public o7(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, int i16) {
        this.f176566d = webViewUI;
        this.f176567e = mVar;
        this.f176568f = str;
        this.f176569g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        WebViewUI webViewUI = this.f176566d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f176567e) == null) {
            return;
        }
        mVar.O(this.f176568f, this.f176569g);
    }
}
