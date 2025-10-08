package com.tencent.mm.modelbase;

/* loaded from: classes10.dex */
public class q2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f66653d;

    /* renamed from: e */
    public final /* synthetic */ boolean f66654e;

    /* renamed from: f */
    public final /* synthetic */ r2 f66655f;

    public q2(r2 r2Var, boolean z16, boolean z17) {
        this.f66655f = r2Var;
        this.f66653d = z16;
        this.f66654e = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        r2 r2Var = this.f66655f;
        r2Var.f66663d.f66709m.D("push process's network haven't callback in 5.5min!!!! cancelStatus:" + this.f66653d + " hasCallbackStatus:" + this.f66654e);
        Object[] objArr = new Object[2];
        n1 n1Var = r2Var.f66663d.f66707h;
        objArr[0] = Integer.valueOf(n1Var == null ? 0 : n1Var.hashCode());
        n1 n1Var2 = r2Var.f66663d.f66707h;
        objArr[1] = Integer.valueOf(n1Var2 != null ? n1Var2.getType() : 0);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemoteOnGYNetEnd", "time exceed, force to callback . kill push fin. hash:%d type:%d", objArr);
    }
}
