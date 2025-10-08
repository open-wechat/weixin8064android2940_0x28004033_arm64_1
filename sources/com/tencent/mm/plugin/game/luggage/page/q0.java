package com.tencent.mm.plugin.game.luggage.page;

/* loaded from: classes6.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f131515d;

    public q0(r0 r0Var) {
        this.f131515d = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r0 r0Var = this.f131515d;
        super/*zc.u0*/.i();
        x0 x0Var = r0Var.f131519b;
        if (!x0Var.f443453n.getBoolean("from_bag", false) && !x0Var.N1) {
            kk4.y.b(x0Var.P(), x0Var);
        }
        if (x0Var.N1) {
            return;
        }
    }
}
