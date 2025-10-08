package com.tencent.mm.modelbase;

/* loaded from: classes10.dex */
public class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t2 f66663d;

    public r2(t2 t2Var) {
        this.f66663d = t2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        t2 t2Var = this.f66663d;
        boolean z17 = t2Var.f66706g;
        if (z17 || (z16 = t2Var.f66710n)) {
            Object[] objArr = new Object[2];
            n1 n1Var = t2Var.f66707h;
            objArr[0] = Integer.valueOf(n1Var == null ? 0 : n1Var.hashCode());
            n1 n1Var2 = t2Var.f66707h;
            objArr[1] = Integer.valueOf(n1Var2 != null ? n1Var2.getType() : 0);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteOnGYNetEnd", "time exceed But removeCallbacks failed hash:%d type:%d", objArr);
            return;
        }
        au0.t0.f9252a.d(t2Var.f66707h);
        Object[] objArr2 = new Object[2];
        n1 n1Var3 = t2Var.f66707h;
        objArr2[0] = Integer.valueOf(n1Var3 == null ? 0 : n1Var3.hashCode());
        n1 n1Var4 = t2Var.f66707h;
        objArr2[1] = Integer.valueOf(n1Var4 != null ? n1Var4.getType() : 0);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemoteOnGYNetEnd", "time exceed, force to callback hash:%d type:%d", objArr2);
        t2Var.f66706g = true;
        ot4.d.b(new q2(this, z17, z16), "RemoteOnGYNetEnd_killPush");
        if (t2.c(t2Var, null)) {
            return;
        }
        t2Var.f66704e.onGYNetEnd(-1, 3, -1, "time exceed, force to callback", t2Var.f66703d, null);
    }
}
