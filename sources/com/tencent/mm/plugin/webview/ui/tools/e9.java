package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class e9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n7 f174060d;

    public e9(n7 n7Var) {
        this.f174060d = n7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f174060d;
        if (n7Var.f175795e.get() == null || ((WebViewUI) n7Var.f175795e.get()).isFinishing()) {
            return;
        }
        ((WebViewUI) n7Var.f175795e.get()).P2.a();
    }
}
