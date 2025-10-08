package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class m9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f175639d;

    /* renamed from: e */
    public final /* synthetic */ n7 f175640e;

    public m9(n7 n7Var, Bundle bundle) {
        this.f175640e = n7Var;
        this.f175639d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f175640e;
        if (n7Var.f175795e.get() == null || ((WebViewUI) n7Var.f175795e.get()).isFinishing()) {
            return;
        }
        boolean z16 = this.f175639d.getBoolean("enable_fullscreen_params_enable", false);
        if (n7Var.j() != null) {
            n7Var.j().removeExtra("show_full_screen");
        }
        ((WebViewUI) n7Var.f175795e.get()).s8(z16, false);
    }
}
