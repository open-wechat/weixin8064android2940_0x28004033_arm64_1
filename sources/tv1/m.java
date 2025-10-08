package tv1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ue3;
import wq4.ve3;

/* loaded from: classes4.dex */
public final class m extends n1 implements l0 {

    /* renamed from: d */
    public u0 f367198d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f367199e;

    /* renamed from: f */
    public ve3 f367200f;

    public m(ue3 request) {
        kotlin.jvm.internal.o.g(request, "request");
        m2.j("MicroMsg.Sport.NetSceneGetSportHistory", "create NetSceneGetSportHistory, " + request.f411563d, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4835;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/rank/getsportrecordhistory";
        lVar.f66574a = request;
        lVar.f66575b = new ve3();
        this.f367199e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f367198d = u0Var;
        return dispatch(sVar, this.f367199e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4835;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.o oVar = this.f367199e;
            com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetSportRecordHistoryResponse");
            this.f367200f = (ve3) fVar;
        }
        u0 u0Var = this.f367198d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
