package com.tencent.mm.modelsimple;

import wq4.ld3;
import wq4.md3;

/* loaded from: classes2.dex */
public class p0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f67249d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f67250e;

    public p0() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ld3();
        lVar.f66575b = new md3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getremind";
        lVar.f66577d = 866;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f67250e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67249d = u0Var;
        return dispatch(sVar, this.f67250e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 866;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f67249d.onSceneEnd(i17, i18, str, this);
    }
}
