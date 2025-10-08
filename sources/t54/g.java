package t54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import e64.j1;
import e64.k1;

/* loaded from: classes2.dex */
public final class g extends n1 implements l0 {

    /* renamed from: d */
    public u0 f361633d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f361634e;

    /* renamed from: f */
    public k1 f361635f;

    public g(String statusId, com.tencent.mm.protobuf.g gVar) {
        kotlin.jvm.internal.o.g(statusId, "statusId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6621;
        lVar.f66576c = "/cgi-bin/micromsg-bin/textstatusgetselflikeds";
        lVar.f66574a = new j1();
        lVar.f66575b = new k1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f361634e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusGetSelfLikedsReq");
        j1 j1Var = (j1) fVar;
        j1Var.f219193d = statusId;
        j1Var.f219194e = gVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f361633d = callback;
        return dispatch(dispatcher, this.f361634e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6621;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetSelfLikeds", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f361634e.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusGetSelfLikedsResp");
            this.f361635f = (k1) fVar;
        }
        u0 u0Var = this.f361633d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
