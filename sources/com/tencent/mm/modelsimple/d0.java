package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.g90;
import wq4.h90;

/* loaded from: classes2.dex */
public class d0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67163d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f67164e;

    public d0(String str, byte[] bArr) {
        m2.j("MicroMsg.NetSceneDelTempSession", "NetSceneDelTempSession %s", str);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new g90();
        lVar.f66575b = new h90();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/deltempsession";
        lVar.f66577d = 1067;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67164e = oVarA;
        g90 g90Var = (g90) oVarA.f66620a.f66594a;
        g90Var.f399725d = str;
        if (bArr == null) {
            g90Var.f399726e = com.tencent.mm.protobuf.g.b(new byte[0]);
        } else {
            g90Var.f399726e = com.tencent.mm.protobuf.g.b(bArr);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67163d = u0Var;
        return dispatch(sVar, this.f67164e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1067;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneDelTempSession", "onGYNetEnd: %d, %d, %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f67163d.onSceneEnd(i17, i18, str, this);
    }
}
