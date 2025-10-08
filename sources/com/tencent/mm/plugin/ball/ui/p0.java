package com.tencent.mm.plugin.ball.ui;

/* loaded from: classes13.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q0 f87925d;

    public p0(q0 q0Var) {
        this.f87925d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f87925d;
        n nVar = q0Var.f87929d;
        if (nVar != null) {
            nVar.f();
            q0Var.f87929d = null;
        }
    }
}
