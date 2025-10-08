package oa4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.nr4;
import wq4.or4;
import wq4.rr4;

/* loaded from: classes9.dex */
public final class y extends n1 implements l0, cb0.n {

    /* renamed from: d */
    public final int f317592d;

    /* renamed from: e */
    public final String f317593e;

    /* renamed from: f */
    public final com.tencent.mm.modelbase.o f317594f;

    /* renamed from: g */
    public u0 f317595g;

    /* renamed from: h */
    public hj1.n f317596h;

    public y(String baseId, String patchId, LinkedList targets, int i16) {
        kotlin.jvm.internal.o.g(baseId, "baseId");
        kotlin.jvm.internal.o.g(patchId, "patchId");
        kotlin.jvm.internal.o.g(targets, "targets");
        this.f317592d = i16;
        this.f317593e = "MicroMsg.Updater.NetSceneManualCheckWxUpdate";
        nr4 nr4Var = new nr4();
        nr4Var.f405948d = baseId;
        nr4Var.f405949e = patchId;
        nr4Var.f405950f = targets;
        nr4Var.f405955n = 1;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = nr4Var;
        lVar.f66575b = new or4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/prconfig";
        lVar.f66577d = 3899;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f317594f = lVar.a();
        m2.j("MicroMsg.Updater.NetSceneManualCheckWxUpdate", "Create NetSceneManualCheckWxUpdate baseId:" + baseId + " patchId:" + patchId, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f317595g = u0Var;
        return dispatch(sVar, this.f317594f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3899;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j(this.f317593e, "errType:" + i17 + ", errCode:" + i18 + ", errMsg:" + str, null);
        if (i17 == 0 && i18 == 0) {
            kotlin.jvm.internal.o.e(v0Var, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
            com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.PRConfigResponse");
            rr4 rr4Var = ((or4) fVar).f406751d;
            if (rr4Var != null) {
                this.f317596h = new TinkerSyncResponse(rr4Var);
            }
        }
        hj1.n nVar = this.f317596h;
        if (nVar != null) {
            kotlin.jvm.internal.o.e(nVar, "null cannot be cast to non-null type com.tencent.mm.plugin.hp.util.TinkerSyncResponse");
            hy2.p.c((TinkerSyncResponse) nVar);
        }
        u0 u0Var = this.f317595g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
