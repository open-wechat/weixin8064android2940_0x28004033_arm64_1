package com.tencent.mm.wallet_core.model;

import wq4.oq;
import wq4.pq;

/* loaded from: classes4.dex */
public class q0 extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f200626d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f200627e;

    public q0(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new oq();
        lVar.f66575b = new pq();
        lVar.f66576c = "/cgi-bin/mmpay-bin/cancelqrpay";
        lVar.f66577d = 410;
        lVar.f66578e = j61.b1.CTRL_INDEX;
        lVar.f66579f = 1000000198;
        com.tencent.mm.wallet_core.ui.r1.L(str2);
        lVar.f66581h = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200627e = oVarA;
        oq oqVar = (oq) oVarA.f66620a.f66594a;
        oqVar.f406727d = str;
        oqVar.f406728e = str2;
        oqVar.f406729f = rf4.g0.b();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f200626d = u0Var;
        return dispatch(sVar, this.f200627e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 410;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        this.f200626d.onSceneEnd(i17, i18, str, this);
    }
}
