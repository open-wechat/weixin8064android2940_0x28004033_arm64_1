package t54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import e64.a2;
import e64.z1;
import nt0.kc;
import r44.f0;

/* loaded from: classes8.dex */
public final class j extends n1 implements l0 {

    /* renamed from: d */
    public final String f361641d;

    /* renamed from: e */
    public final int f361642e;

    /* renamed from: f */
    public u0 f361643f;

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f361644g;

    public j(String topicId, String statusId, String userName, int i16, int i17) {
        kotlin.jvm.internal.o.g(topicId, "topicId");
        kotlin.jvm.internal.o.g(statusId, "statusId");
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f361641d = statusId;
        this.f361642e = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4099;
        lVar.f66576c = "/cgi-bin/micromsg-bin/textstatuslike";
        lVar.f66574a = new z1();
        lVar.f66575b = new a2();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f361644g = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusLikeReq");
        z1 z1Var = (z1) fVar;
        z1Var.f219411d = topicId;
        z1Var.f219412e = statusId;
        z1Var.f219413f = userName;
        z1Var.f219414g = i16;
        z1Var.f219415h = i17;
        z1Var.f219416i = statusId + kc.a();
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusLike", "topicId:" + topicId + ", statusId:" + statusId + ", username:" + userName + ", action:" + i16 + ", type:" + i17, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f361643f = callback;
        return dispatch(dispatcher, this.f361644g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4099;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusLike", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f361644g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusLikeResp");
            f0.f341985a.x(this.f361641d, this.f361642e != 1);
        }
        u0 u0Var = this.f361643f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
