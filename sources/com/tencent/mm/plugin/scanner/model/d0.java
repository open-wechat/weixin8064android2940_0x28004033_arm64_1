package com.tencent.mm.plugin.scanner.model;

import wq4.qh;
import wq4.rh;

/* loaded from: classes2.dex */
public final class d0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f149510d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f149511e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f149512f;

    public d0(String str, String str2, int i16) {
        this.f149510d = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qh();
        lVar.f66575b = new rh();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/aiscan_image_retrieval";
        lVar.f66577d = 1532;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149512f = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BizAiScanImageRetrievalRequest");
        qh qhVar = (qh) fVar;
        qhVar.f408269d = str2;
        qhVar.f408270e = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f149511e = u0Var;
        return dispatch(sVar, this.f149512f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1532;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBizAiScanImageRetrieval", "onGYNetEnd errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f149511e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
