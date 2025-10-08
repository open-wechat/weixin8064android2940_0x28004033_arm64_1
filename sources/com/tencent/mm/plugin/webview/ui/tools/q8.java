package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class q8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f176629d;

    /* renamed from: e */
    public final /* synthetic */ n7 f176630e;

    public q8(n7 n7Var, int i16) {
        this.f176630e = n7Var;
        this.f176629d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f176630e.f175795e.get() == null || ((WebViewUI) this.f176630e.f175795e.get()).isFinishing()) {
            return;
        }
        ((WebViewUI) this.f176630e.f175795e.get()).setProgressBarIndeterminateVisibility(false);
        if (this.f176629d != 0) {
            ((WebViewUI) this.f176630e.f175795e.get()).f173776n.a();
        } else {
            if (((WebViewUI) this.f176630e.f175795e.get()).R1 || ((WebViewUI) this.f176630e.f175795e.get()).S1 || ((WebViewUI) this.f176630e.f175795e.get()).E8()) {
                return;
            }
            ((WebViewUI) this.f176630e.f175795e.get()).f173776n.c();
        }
    }
}
