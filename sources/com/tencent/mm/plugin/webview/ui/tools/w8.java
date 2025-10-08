package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class w8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f176849d;

    /* renamed from: e */
    public final /* synthetic */ n7 f176850e;

    public w8(n7 n7Var, int i16) {
        this.f176850e = n7Var;
        this.f176849d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f176850e;
        if (n7Var.f175795e.get() == null || ((WebViewUI) n7Var.f175795e.get()).isFinishing()) {
            return;
        }
        ((WebViewUI) n7Var.f175795e.get()).c8(this.f176849d);
    }
}
