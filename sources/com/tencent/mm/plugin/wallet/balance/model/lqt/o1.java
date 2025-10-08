package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.i45;

/* loaded from: classes10.dex */
public class o1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f167674a;

    public o1(p1 p1Var, e65.b bVar) {
        this.f167674a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtPlanAddInteractor", "errCode: %s, errType: %s, resp: %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a), fVar.f66523d);
        int i16 = fVar.f66520a;
        e65.b bVar = this.f167674a;
        if (i16 != 0 || fVar.f66521b != 0) {
            bVar.a(rf4.j0.b(fVar.f66521b, i16));
            return null;
        }
        i45 i45Var = (i45) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtPlanAddInteractor", "retCode: %s, retMsg: %s", Integer.valueOf(i45Var.f401325d), i45Var.f401326e);
        int i17 = i45Var.f401325d;
        if (i17 == 0) {
            bVar.c(i45Var);
            return null;
        }
        bVar.a(rf4.j0.c(i17, i45Var.f401326e));
        return null;
    }
}
