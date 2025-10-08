package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class o9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n7 f176572d;

    public o9(n7 n7Var) {
        this.f176572d = n7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f176572d;
        if (n7Var.f175795e.get() == null || ((WebViewUI) n7Var.f175795e.get()).isFinishing()) {
            return;
        }
        ((WebViewUI) n7Var.f175795e.get()).I1 = null;
    }
}
