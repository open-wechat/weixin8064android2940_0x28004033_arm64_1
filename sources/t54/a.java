package t54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import e64.a1;
import e64.z0;
import p64.f1;
import r44.f0;

/* loaded from: classes2.dex */
public final class a extends n1 implements l0 {

    /* renamed from: d */
    public final String f361596d;

    /* renamed from: e */
    public final int f361597e;

    /* renamed from: f */
    public u0 f361598f;

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f361599g;

    public a(String statusId, int i16) {
        kotlin.jvm.internal.o.g(statusId, "statusId");
        this.f361596d = statusId;
        this.f361597e = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5967;
        lVar.f66576c = "/cgi-bin/micromsg-bin/textstatusdeleteselfhistory";
        lVar.f66574a = new z0();
        lVar.f66575b = new a1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f361599g = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusDeleteSelfHistoryReq");
        z0 z0Var = (z0) fVar;
        z0Var.f219409d = statusId;
        z0Var.f219410e = i16;
        m2.j("MicroMsg.TextStatus.NetSceneDeleteSelfHistory", "statusId:" + statusId, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f361598f = callback;
        return dispatch(dispatcher, this.f361599g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5967;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneDeleteSelfHistory", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            f0.f341985a.H().s(f1.a(), this.f361596d);
        }
        u0 u0Var = this.f361598f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
