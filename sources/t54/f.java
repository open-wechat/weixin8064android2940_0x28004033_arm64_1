package t54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import e64.f1;
import e64.g1;
import oh5.f0;

/* loaded from: classes4.dex */
public final class f extends n1 implements l0 {

    /* renamed from: d */
    public u0 f361627d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f361628e;

    /* renamed from: f */
    public g1 f361629f;

    /* renamed from: g */
    public final Integer f361630g;

    /* renamed from: h */
    public final f1 f361631h;

    /* renamed from: i */
    public String f361632i;

    public f(com.tencent.mm.protobuf.g gVar, Long l16, Long l17, Long l18, Integer num, int i16, kotlin.jvm.internal.i iVar) {
        f0 f0Var = null;
        gVar = (i16 & 1) != 0 ? null : gVar;
        l16 = (i16 & 2) != 0 ? null : l16;
        l17 = (i16 & 4) != 0 ? null : l17;
        l18 = (i16 & 8) != 0 ? null : l18;
        num = (i16 & 16) != 0 ? null : num;
        this.f361630g = -1;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4245;
        lVar.f66576c = "/cgi-bin/micromsg-bin/textstatusgetselfhistories";
        lVar.f66574a = new f1();
        lVar.f66575b = new g1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f361628e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusGetSelfHistoriesReq");
        f1 f1Var = (f1) fVar;
        this.f361631h = f1Var;
        f1Var.f219082d = gVar;
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetSelfHistories", "init: op=" + l16 + ", requestOp=" + num + ", startKey=" + l17 + ", limit=" + l18, null);
        if (l16 != null) {
            l16.longValue();
            f1Var.f219083e = l16.longValue();
            this.f361630g = Integer.valueOf((int) l16.longValue());
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            this.f361630g = 0;
        }
        if (num != null) {
            num.intValue();
            this.f361630g = num;
        }
        if (l17 != null) {
            l17.longValue();
            f1Var.f219084f = l17.longValue();
        }
        if (l18 != null) {
            l18.longValue();
            f1Var.f219085g = l18.longValue();
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f361627d = callback;
        return dispatch(dispatcher, this.f361628e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4245;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetSelfHistories", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f361628e.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusGetSelfHistoriesResp");
            this.f361629f = (g1) fVar;
        }
        u0 u0Var = this.f361627d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
