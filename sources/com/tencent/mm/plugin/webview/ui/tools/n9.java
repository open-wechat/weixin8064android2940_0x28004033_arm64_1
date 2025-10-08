package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class n9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n7 f175812d;

    public n9(n7 n7Var) {
        this.f175812d = n7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f175812d;
        if (n7Var.f175795e.get() == null || ((WebViewUI) n7Var.f175795e.get()).isFinishing() || ((WebViewUI) n7Var.f175795e.get()).J1 == null || !((WebViewUI) n7Var.f175795e.get()).J1.isShowing()) {
            return;
        }
        ((WebViewUI) n7Var.f175795e.get()).J1.dismiss();
    }
}
