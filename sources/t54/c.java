package t54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f361608d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f361609e;

    /* renamed from: f, reason: collision with root package name */
    public e64.f f361610f;

    public c(String iconId, int i16) {
        kotlin.jvm.internal.o.g(iconId, "iconId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4301;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/rank/getcheerssignatureforwerun";
        lVar.f66574a = new e64.e();
        lVar.f66575b = new e64.f();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f361609e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.GetCheersSignatureForWerunReq");
        e64.e eVar = (e64.e) fVar;
        eVar.f219068d = iconId;
        eVar.f219069e = i16;
        m2.j("MicroMsg.TextStatus.NetSceneSportTextStatus", "iconId:" + iconId + " source:" + i16, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f361608d = u0Var;
        return dispatch(sVar, this.f361609e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4301;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TextStatus.NetSceneSportTextStatus", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f361609e.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.GetCheersSignatureForWerunResp");
            this.f361610f = (e64.f) fVar;
        }
        u0 u0Var = this.f361608d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
