package g32;

import java.util.Objects;
import wq4.al2;
import wq4.kw5;
import wq4.mg2;
import wq4.ng2;

/* loaded from: classes2.dex */
public final class a6 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235366g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235367h;

    /* JADX WARN: Illegal instructions before constructor call */
    public a6(kw5 location, al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        al2Var = (i16 & 2) != 0 ? null : al2Var;
        kotlin.jvm.internal.o.g(location, "location");
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 19576;
        mg2 mg2Var = new mg2();
        mg2Var.set(1, i4.f235504a.b(19576, al2Var));
        mg2Var.set(2, location.getString(5));
        mg2Var.set(4, 0);
        lVar.f66574a = mg2Var;
        lVar.f66577d = 19576;
        lVar.f66575b = new ng2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpoibasicinfo";
        this.f235366g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPoiBasicInfo", "poi_name=" + location.getString(3) + " poiAddress=" + location.getString(4) + " City=" + location.getString(2) + " country=" + location.getString(15) + "poiId=" + location.getString(5), null);
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            Objects.toString(mg2Var.toJSON());
        }
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPoiBasicInfo", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            com.tencent.mm.protobuf.f fVar = this.f235366g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiBasicInfoResponse");
            Objects.toString(((ng2) fVar).toJSON());
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235367h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235367h = u0Var;
        return dispatch(sVar, this.f235366g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 19576;
    }
}
