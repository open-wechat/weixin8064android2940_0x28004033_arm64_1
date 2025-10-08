package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.te4;

/* loaded from: classes10.dex */
public class n1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f167670a;

    public n1(p1 p1Var, e65.b bVar) {
        this.f167670a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtPlanAddInteractor", "errCode: %s, errType: %s, resp: %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a), fVar.f66523d);
        int i16 = fVar.f66520a;
        e65.b bVar = this.f167670a;
        if (i16 != 0 || fVar.f66521b != 0) {
            bVar.a(rf4.j0.b(fVar.f66521b, i16));
            return null;
        }
        te4 te4Var = (te4) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtPlanAddInteractor", "retCode: %s, retMsg: %s", Integer.valueOf(te4Var.f410719d), te4Var.f410720e);
        int i17 = te4Var.f410719d;
        if (i17 == 0) {
            bVar.c(te4Var);
            return null;
        }
        bVar.a(rf4.j0.c(i17, te4Var.f410720e));
        return null;
    }
}
