package com.tencent.mm.pluginsdk.model.app;

import wq4.nh5;
import wq4.u7;
import wq4.v7;

/* loaded from: classes9.dex */
public class q3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f178821d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f178822e;

    /* renamed from: f */
    public final int f178823f;

    /* renamed from: g */
    public final p3 f178824g;

    public q3(int i16, p3 p3Var) {
        this.f178823f = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u7();
        lVar.f66575b = new v7();
        lVar.f66576c = "/cgi-bin/micromsg-bin/appcenter";
        lVar.f66577d = 452;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f178822e = oVarA;
        u7 u7Var = (u7) oVarA.f66620a.f66594a;
        byte[] bArrC = p3Var.c();
        if (bArrC != null) {
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrC);
            u7Var.f411384e = nh5Var;
        }
        u7Var.f411383d = i16;
        this.f178824g = p3Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f178821d = u0Var;
        return dispatch(sVar, this.f178822e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 452;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            this.f178824g.a(yy0.j1.d(((v7) this.f178822e.f66621b.f66604a).f412311d));
            this.f178824g.onGYNetEnd(i16, i17, i18, str, this.f178822e, bArr);
            this.f178821d.onSceneEnd(i17, i18, str, this);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneAppCenter", "errType = " + i17 + ", errCode = " + i18, null);
        this.f178821d.onSceneEnd(i17, i18, str, this);
    }
}
