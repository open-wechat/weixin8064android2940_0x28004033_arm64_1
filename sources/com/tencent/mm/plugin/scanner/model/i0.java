package com.tencent.mm.plugin.scanner.model;

import wq4.kj;
import wq4.lj;

/* loaded from: classes4.dex */
public class i0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f149593d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f149594e;

    /* renamed from: f, reason: collision with root package name */
    public final String f149595f;

    /* renamed from: g, reason: collision with root package name */
    public final int f149596g;

    /* renamed from: h, reason: collision with root package name */
    public final String f149597h;

    public i0(String str, int i16, String str2) {
        this.f149595f = str;
        this.f149596g = i16;
        this.f149597h = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f149593d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new kj();
        lVar.f66575b = new lj();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/bizscangetproductinfo";
        lVar.f66577d = 1063;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149594e = oVarA;
        kj kjVar = (kj) oVarA.f66620a.f66594a;
        kjVar.f403174d = this.f149595f;
        kjVar.f403175e = this.f149596g;
        kjVar.f403176f = this.f149597h;
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1063;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f149593d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        String str;
        kj kjVar = (kj) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        if (kjVar.f403175e >= 0 && (str = kjVar.f403174d) != null && str.length() > 0) {
            return com.tencent.mm.modelbase.p1.EOk;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.NetSceneGetProductInfo", "ERR: Security Check Failed, Scene = %s", Integer.valueOf(kjVar.f403175e));
        return com.tencent.mm.modelbase.p1.EFailed;
    }
}
