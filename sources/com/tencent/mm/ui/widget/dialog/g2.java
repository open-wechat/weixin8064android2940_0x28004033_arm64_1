package com.tencent.mm.ui.widget.dialog;

import com.tencent.mm.ui.kk;

/* loaded from: classes8.dex */
public class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f198437d;

    public g2(h2 h2Var) {
        this.f198437d = h2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            kk.c("MicroMsg.MMDialog", "run on hijack runnable", new Object[0]);
            this.f198437d.mHijackDismissAction.run();
        } catch (Exception e16) {
            kk.b("MicroMsg.MMDialog", "protect : " + e16.getMessage(), new Object[0]);
        }
    }
}
