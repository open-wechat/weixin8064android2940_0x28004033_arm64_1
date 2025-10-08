package com.tencent.mm.plugin.scanner.model;

import wq4.ej;
import wq4.fj;

/* loaded from: classes2.dex */
public final class f0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f149528d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f149529e;

    public f0(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ej();
        lVar.f66575b = new fj();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/finder/bizfinderliveqrcode";
        lVar.f66577d = 5900;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149529e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BizFinderLiveQrCodeReq");
        ((ej) fVar).f398225d = url;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f149528d = u0Var;
        return dispatch(sVar, this.f149529e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5900;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBizFinderLiveQrCode", "#onGYNetEnd errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f149528d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
