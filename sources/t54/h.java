package t54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import e64.h1;
import e64.i1;
import r44.f0;

/* loaded from: classes2.dex */
public final class h extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f361636d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f361637e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f361638f;

    public h(String str) {
        this.f361636d = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5215;
        lVar.f66576c = "/cgi-bin/micromsg-bin/textstatusgetselfinfo";
        lVar.f66574a = new h1();
        lVar.f66575b = new i1();
        this.f361638f = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f361637e = callback;
        return dispatch(dispatcher, this.f361638f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5215;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetSelfinfo", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f361638f.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusGetSelfInfoResp");
            i1 i1Var = (i1) fVar;
            f0 f0Var = f0.f341985a;
            b64.f fVarC = f0Var.H().c(tf1.a.a());
            Object[] objArr = new Object[4];
            String str2 = this.f361636d;
            objArr[0] = str2;
            objArr[1] = fVarC != null ? fVarC.field_StatusID : null;
            objArr[2] = Integer.valueOf(i1Var.f219163d);
            objArr[3] = Integer.valueOf(i1Var.f219165f);
            m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetSelfinfo", "GetSelfinfo back reqStatusId:%s, curStatusId:%s like:%s ref:%s", objArr);
            if (fVarC != null && kotlin.jvm.internal.o.b(fVarC.field_StatusID, str2)) {
                fVarC.field_LikeCount = i1Var.f219163d;
                fVarC.field_referenceCount = i1Var.f219165f;
                j54.a.i(f0Var.H(), fVarC, false, 2, null);
            }
        }
        u0 u0Var = this.f361637e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
