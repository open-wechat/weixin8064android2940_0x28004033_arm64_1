package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class s2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e3 f166752d;

    public s2(e3 e3Var) {
        this.f166752d = e3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e3 e3Var = this.f166752d;
        e3Var.g(2);
        g1 g1Var = e3Var.f166394a;
        g1Var.H();
        g1Var.U.post(new r0(g1Var));
    }
}
