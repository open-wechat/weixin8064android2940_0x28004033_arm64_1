package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class t8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f176722d;

    /* renamed from: e */
    public final /* synthetic */ n7 f176723e;

    public t8(n7 n7Var, boolean z16) {
        this.f176723e = n7Var;
        this.f176722d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f176723e;
        if (n7Var.f175795e.get() == null || ((WebViewUI) n7Var.f175795e.get()).isFinishing()) {
            return;
        }
        ((WebViewUI) n7Var.f175795e.get()).w8(this.f176722d);
    }
}
