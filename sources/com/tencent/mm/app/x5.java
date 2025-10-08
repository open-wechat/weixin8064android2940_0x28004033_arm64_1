package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class x5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f51255d;

    public x5(y5 y5Var) {
        this.f51255d = y5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g6 g6Var = this.f51255d.f51268g.f51285g;
        if (g6Var.D) {
            return;
        }
        g6Var.D = true;
        ((rd5.t0) rd5.t0.f344539d).g(this.f51255d.f51268g.f51285g.K);
    }
}
