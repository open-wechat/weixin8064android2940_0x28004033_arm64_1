package g32;

import java.util.LinkedList;
import wq4.vw0;
import wq4.ww0;

/* loaded from: classes2.dex */
public final class q6 extends qp2.u {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235659g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235660h;

    public q6(com.tencent.mm.protobuf.g gVar, String str) {
        super(null, 1, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6833;
        vw0 vw0Var = new vw0();
        vw0Var.set(2, str == null ? "" : str);
        vw0Var.set(3, gVar);
        vw0Var.set(1, i4.f235504a.a(6833));
        lVar.f66574a = vw0Var;
        lVar.f66575b = new ww0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findereventuserpage";
        this.f235659g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetActivityList", "NetSceneFinderGetActivityList init ", null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetActivityList", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        StringBuilder sb6 = new StringBuilder("firstPage ");
        com.tencent.mm.modelbase.o oVar = this.f235659g;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        ww0 ww0Var = fVar instanceof ww0 ? (ww0) fVar : null;
        sb6.append((ww0Var != null ? ww0Var.getByteString(2) : null) == null);
        sb6.append(", get ");
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderEventUserPageResponse");
        LinkedList list = ((ww0) fVar2).getList(1);
        kotlin.jvm.internal.o.f(list, "getEventList(...)");
        sb6.append(list.size());
        sb6.append(" activity");
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetActivityList", sb6.toString(), null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235660h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235660h = u0Var;
        return dispatch(sVar, this.f235659g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6833;
    }
}
