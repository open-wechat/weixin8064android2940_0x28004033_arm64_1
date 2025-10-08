package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes.dex */
public final class q3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r3 f110886d;

    public q3(r3 r3Var) {
        this.f110886d = r3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var = this.f110886d;
        if (r3Var.f110908e == null) {
            r3Var.f110908e = new com.tencent.mm.ui.tools.z3(r3Var.getContext());
            r3 r3Var2 = this.f110886d;
            com.tencent.mm.ui.tools.z3 z3Var = r3Var2.f110908e;
            if (z3Var != null) {
                z3Var.f197543b = new p3(r3Var2);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f110886d.f110908e;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
