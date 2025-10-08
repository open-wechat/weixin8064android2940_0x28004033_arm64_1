package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.vm4;

/* loaded from: classes10.dex */
public class j2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ int f167639a;

    /* renamed from: b */
    public final /* synthetic */ v2 f167640b;

    public j2(v2 v2Var, int i16) {
        this.f167640b = v2Var;
        this.f167639a = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "CgiLqtOnClickPurchase end, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            b3.c(((vm4) fVar.f66523d).B);
            l0 l0Var = l0.f167643q;
            l0Var.e(((vm4) fVar.f66523d).f412636f, true, false, "");
            l0Var.f((vm4) fVar.f66523d, this.f167639a);
        }
        e65.b bVar = this.f167640b.f167713l;
        if (bVar == null) {
            return null;
        }
        bVar.resume();
        return null;
    }
}
