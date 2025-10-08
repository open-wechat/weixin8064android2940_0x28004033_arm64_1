package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.List;
import wq4.nh;
import wq4.ni5;
import wq4.oi5;

/* loaded from: classes4.dex */
public final class e0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f149518d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f149519e;

    public e0(List reqKeyList, boolean z16, nh nhVar, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? true : z16;
        kotlin.jvm.internal.o.g(reqKeyList, "reqKeyList");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ni5();
        lVar.f66575b = new oi5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmbizscan_v2_retrieval_lite";
        lVar.f66577d = 5057;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        r4 r4Var = h1.f149567i;
        lVar.f66582i = r4Var != null ? r4Var.getInt("scan_config_retrieval_timeout", 5000) : 5000;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149519e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ScanV2RetrievalLiteRequest");
        ni5 ni5Var = (ni5) fVar;
        ni5Var.f405674d.addAll(reqKeyList);
        ni5Var.f405675e = z16;
        ph5.n0.e0(reqKeyList, ",", null, null, 0, null, null, 62, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f149518d = u0Var;
        return dispatch(sVar, this.f149519e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5057;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBizAiScanImageRetrieval", "AiScanImageRetrieval onGYNetEnd errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f149518d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
