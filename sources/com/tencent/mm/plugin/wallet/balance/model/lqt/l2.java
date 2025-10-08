package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.e35;

/* loaded from: classes10.dex */
public class l2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f167664a;

    public l2(v2 v2Var) {
        this.f167664a = v2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "CgiPurchaseFromBankGuide end, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            b3.c(((e35) fVar.f66523d).f397890f);
        }
        e65.b bVar = this.f167664a.f167713l;
        if (bVar == null) {
            return null;
        }
        bVar.resume();
        return null;
    }
}
