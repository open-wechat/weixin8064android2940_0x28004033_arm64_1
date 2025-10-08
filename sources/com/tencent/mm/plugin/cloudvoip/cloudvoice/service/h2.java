package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class h2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i2 f90479d;

    public h2(i2 i2Var) {
        this.f90479d = i2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i2 i2Var = this.f90479d;
        o2 o2Var = i2Var.f90484b;
        if (o2Var.f90570n == n2.NotInRoom) {
            o2Var.f90570n = n2.SdkInRoom;
        }
        o2Var.f90596z1 = true;
        o2Var.u(i2Var.f90483a);
    }
}
