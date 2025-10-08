package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ch0;
import wq4.dh0;

/* loaded from: classes4.dex */
public class g0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f67183d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f67184e;

    public g0(String str, int i16, String str2, byte[] bArr, int i17) {
        m2.j("MicroMsg.NetSceneEnterTempSession", "NetSceneEnterTempSession %s, %s, %s, %d", str, Integer.valueOf(i16), str2, Integer.valueOf(i17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ch0();
        lVar.f66575b = new dh0();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/entertempsession";
        lVar.f66577d = 1066;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67184e = oVarA;
        if (str2 == null) {
            str2 = "";
        } else if (str2.length() > 32 && i16 != 19) {
            str2 = str2.substring(0, 32);
        }
        ch0 ch0Var = (ch0) oVarA.f66620a.f66594a;
        ch0Var.f396391d = str;
        ch0Var.f396392e = i16;
        ch0Var.f396393f = com.tencent.mm.protobuf.g.c(str2);
        if (bArr == null) {
            ch0Var.f396394g = com.tencent.mm.protobuf.g.b(new byte[0]);
        } else {
            ch0Var.f396394g = com.tencent.mm.protobuf.g.b(bArr);
        }
        ch0Var.f396395h = i17;
        m2.j("MicroMsg.NetSceneEnterTempSession", "NetSceneEnterTempSession %s, %s, %s", str, Integer.valueOf(i16), Integer.valueOf(ch0Var.f396394g.f181696a.length));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67183d = u0Var;
        return dispatch(sVar, this.f67184e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1066;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneEnterTempSession", "onGYNetEnd: %d, %d, %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f67183d.onSceneEnd(i17, i18, str, this);
    }
}
