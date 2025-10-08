package com.tencent.mm.modelsimple;

import wq4.h55;
import wq4.i55;

/* loaded from: classes2.dex */
public class w0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67296d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f67297e;

    /* renamed from: f */
    public int f67298f = 1;

    /* renamed from: g */
    public final int f67299g;

    public w0(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new h55();
        lVar.f66575b = new i55();
        lVar.f66576c = "/cgi-bin/micromsg-bin/queryhaspasswd";
        lVar.f66577d = 255;
        lVar.f66578e = 132;
        lVar.f66579f = 1000000132;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67297e = oVarA;
        ((h55) oVarA.f66620a.f66594a).f400555d = i16;
        this.f67299g = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67296d = u0Var;
        return dispatch(sVar, this.f67297e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 255;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        this.f67296d.onSceneEnd(i17, i18, str, this);
    }
}
