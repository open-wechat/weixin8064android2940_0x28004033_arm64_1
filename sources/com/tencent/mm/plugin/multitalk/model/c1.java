package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f1 f141097d;

    public c1(f1 f1Var) {
        this.f141097d = f1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n2 n2VarC = o2.c();
        f1 f1Var = this.f141097d;
        v0 v0Var = f1Var.f141150a;
        n2 n2Var = v0Var.E;
        if (n2VarC == n2Var) {
            v0Var.Z(v0Var.f141355h, v0Var.f141369s1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "network not change: %s", f1Var.f141150a.E.name());
            return;
        }
        v0Var.E = n2VarC;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "steve: network change: %s -> %s", n2Var.name(), f1Var.f141150a.E.name());
        v0 v0Var2 = f1Var.f141150a;
        v0Var2.Z(v0Var2.f141355h, e3.sa().f141358m);
        v0 v0Var3 = f1Var.f141150a;
        z zVar = v0Var3.C;
        if (zVar != null) {
            zVar.n1(n2Var, v0Var3.E);
        }
    }
}
