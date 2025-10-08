package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f90634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f90635e;

    public q1(o2 o2Var, boolean z16) {
        this.f90635e = o2Var;
        this.f90634d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = !this.f90634d;
        o2 o2Var = this.f90635e;
        if (z16 == o2Var.Y) {
            return;
        }
        o2Var.Y = z16;
        g0.f90470c.SwitchAV(z16 ? 1 : 0, o2Var.Z ? 1 : 0, 0);
    }
}
