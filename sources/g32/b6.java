package g32;

import java.util.Objects;
import wq4.al2;
import wq4.kw5;
import wq4.og2;
import wq4.pg2;

/* loaded from: classes2.dex */
public final class b6 extends qp2.u {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235380g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235381h;

    /* JADX WARN: Illegal instructions before constructor call */
    public b6(kw5 location, String byPass, String lastBuf, int i16, al2 al2Var, long j16, int i17, kotlin.jvm.internal.i iVar) {
        al2Var = (i17 & 16) != 0 ? null : al2Var;
        kotlin.jvm.internal.o.g(location, "location");
        kotlin.jvm.internal.o.g(byPass, "byPass");
        kotlin.jvm.internal.o.g(lastBuf, "lastBuf");
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 12900;
        og2 og2Var = new og2();
        og2Var.set(1, i4.f235504a.b(12900, al2Var));
        og2Var.set(2, location.getString(5));
        og2Var.set(3, byPass);
        og2Var.set(4, lastBuf);
        og2Var.set(5, Integer.valueOf(i16));
        lVar.f66574a = og2Var;
        lVar.f66577d = 12900;
        lVar.f66575b = new pg2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpoigroupbuy";
        this.f235380g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPoiGroupBuy", "poi_name=" + location.getString(3) + " poiAddress=" + location.getString(4) + " City=" + location.getString(2) + " country=" + location.getString(15) + "poiId=" + location.getString(5), null);
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            Objects.toString(og2Var.toJSON());
        }
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPoiGroupBuy", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            com.tencent.mm.protobuf.f fVar = this.f235380g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiGroupBuyResponse");
            Objects.toString(((pg2) fVar).toJSON());
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235381h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235381h = u0Var;
        return dispatch(sVar, this.f235380g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 12900;
    }
}
