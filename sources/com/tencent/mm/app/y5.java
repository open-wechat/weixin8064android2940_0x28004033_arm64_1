package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class y5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f51265d;

    /* renamed from: e */
    public final /* synthetic */ long f51266e;

    /* renamed from: f */
    public final /* synthetic */ long f51267f;

    /* renamed from: g */
    public final /* synthetic */ z5 f51268g;

    public y5(z5 z5Var, boolean z16, long j16, long j17) {
        this.f51268g = z5Var;
        this.f51265d = z16;
        this.f51266e = j16;
        this.f51267f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        z5 z5Var;
        g6 g6Var;
        long j16;
        long j17;
        synchronized (this.f51268g.f51285g.f50821z) {
            z5Var = this.f51268g;
            g6Var = z5Var.f51285g;
            g6Var.f50821z[0] = this.f51265d;
        }
        if (z5Var.f51283e) {
            synchronized (g6Var.f50817v) {
                z5 z5Var2 = this.f51268g;
                g6 g6Var2 = z5Var2.f51285g;
                g6Var2.f50818w = z5Var2.f51284f;
                j17 = this.f51266e;
                g6Var2.f50819x = j17;
                g6Var2.f50820y = this.f51267f;
            }
            b5.e("MicroMsg.StartupCostReporter", "[tomys] cold startup, tinkerLoadCost:%s, startupCost:%s", Long.valueOf(j17), Long.valueOf(this.f51267f));
        } else {
            synchronized (g6Var.A) {
                z5 z5Var3 = this.f51268g;
                g6 g6Var3 = z5Var3.f51285g;
                g6Var3.B = z5Var3.f51284f;
                j16 = this.f51267f;
                g6Var3.C = j16;
            }
            b5.e("MicroMsg.StartupCostReporter", "[tomys] hot startup, startupCost:%s", Long.valueOf(j16));
        }
        this.f51268g.f51285g.f50802d.post(new x5(this));
    }
}
