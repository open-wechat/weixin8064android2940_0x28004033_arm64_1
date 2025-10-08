package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class v8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n7 f176775d;

    public v8(n7 n7Var) {
        this.f176775d = n7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((WebViewUI) this.f176775d.f175795e.get()).finish();
    }
}
