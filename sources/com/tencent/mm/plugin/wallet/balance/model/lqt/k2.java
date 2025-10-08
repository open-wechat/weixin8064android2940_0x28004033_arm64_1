package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.zm4;

/* loaded from: classes10.dex */
public class k2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ v2 f167642a;

    public k2(v2 v2Var) {
        this.f167642a = v2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "CgiLqtOnClickRedeem end, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            b3.c(((zm4) fVar.f66523d).C);
            l1.b().c((zm4) fVar.f66523d);
            l0.f167643q.e(((zm4) fVar.f66523d).f416209m, false, false, "");
        }
        e65.b bVar = this.f167642a.f167713l;
        if (bVar == null) {
            return null;
        }
        bVar.resume();
        return null;
    }
}
