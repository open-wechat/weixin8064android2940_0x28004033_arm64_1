package com.tencent.mm.modelsimple;

import wq4.c80;
import wq4.d80;

/* loaded from: classes2.dex */
public class c0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, p90.e {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f67155d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f67156e;

    public c0(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c80();
        lVar.f66575b = new d80();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_delavatar";
        lVar.f66577d = 2700;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67155d = oVarA;
        ((c80) oVarA.f66620a.f66594a).f396221d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67156e = u0Var;
        return dispatch(sVar, this.f67155d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2700;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f67156e.onSceneEnd(i17, i18, str, this);
    }
}
