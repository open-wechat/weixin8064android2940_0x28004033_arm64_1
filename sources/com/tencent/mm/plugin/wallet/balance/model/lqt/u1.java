package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.q74;

/* loaded from: classes4.dex */
public class u1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e65.b f167698a;

    public u1(v1 v1Var, e65.b bVar) {
        this.f167698a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtPlanHomeInteractor", "errCode: %s, errType: %s, resp: %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a), fVar.f66523d);
        int i16 = fVar.f66520a;
        e65.b bVar = this.f167698a;
        if (i16 != 0 || fVar.f66521b != 0) {
            bVar.a(rf4.j0.b(fVar.f66521b, i16));
            return null;
        }
        q74 q74Var = (q74) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtPlanHomeInteractor", "retCode: %s, retMsg: %s", Integer.valueOf(q74Var.f408085d), q74Var.f408086e);
        int i17 = q74Var.f408085d;
        if (i17 == 0) {
            bVar.c(q74Var);
            return null;
        }
        bVar.a(rf4.j0.c(i17, q74Var.f408086e));
        return null;
    }
}
