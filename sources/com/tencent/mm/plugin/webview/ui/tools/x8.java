package com.tencent.mm.plugin.webview.ui.tools;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class x8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n7 f177471d;

    public x8(n7 n7Var, String str, int i16, int i17) {
        this.f177471d = n7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f177471d;
        if (n7Var.f175795e.get() != null) {
            WeakReference weakReference = n7Var.f175795e;
            if (((WebViewUI) weakReference.get()).isFinishing() || ((WebViewUI) weakReference.get()).f173760g == null) {
                return;
            }
            z4 z4Var = ((WebViewUI) weakReference.get()).f173761g2;
            z4Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "onGetQRCodeResult", null);
            com.tencent.mm.sdk.platformtools.x3.h(new j5(z4Var));
            z4Var.v();
        }
    }
}
