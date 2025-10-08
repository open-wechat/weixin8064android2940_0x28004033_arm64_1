package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Objects;
import wq4.al2;
import wq4.kw5;
import wq4.sg2;
import wq4.tg2;

/* loaded from: classes2.dex */
public final class d6 extends qp2.u {

    /* renamed from: g */
    public final long f235423g;

    /* renamed from: h */
    public final com.tencent.mm.modelbase.o f235424h;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f235425i;

    /* JADX WARN: Illegal instructions before constructor call */
    public d6(long j16, String poiBasicInfo2RecommendDishesDetailByPass, kw5 location, al2 al2Var, long j17, int i16, kotlin.jvm.internal.i iVar) {
        al2Var = (i16 & 8) != 0 ? null : al2Var;
        j17 = (i16 & 16) != 0 ? 0L : j17;
        kotlin.jvm.internal.o.g(poiBasicInfo2RecommendDishesDetailByPass, "poiBasicInfo2RecommendDishesDetailByPass");
        kotlin.jvm.internal.o.g(location, "location");
        super(al2Var);
        this.f235423g = j17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8364;
        sg2 sg2Var = new sg2();
        sg2Var.set(1, i4.f235504a.b(8364, al2Var));
        sg2Var.set(2, location.getString(5));
        sg2Var.set(3, Long.valueOf(j16));
        sg2Var.set(4, poiBasicInfo2RecommendDishesDetailByPass);
        lVar.f66574a = sg2Var;
        lVar.f66577d = 8364;
        lVar.f66575b = new tg2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpoirecommenddishesdetail";
        this.f235424h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPoiRecommendDishesDetail", "poi_name=" + location.getString(3) + " poiAddress=" + location.getString(4) + " City=" + location.getString(2) + " country=" + location.getString(15) + "poiId=" + location.getString(5), null);
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            Objects.toString(sg2Var.toJSON());
        }
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        FinderItem finderItemH;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPoiRecommendDishesDetail", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            com.tencent.mm.protobuf.f fVar = this.f235424h.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiRecommendDishesDetailResponse");
            Objects.toString(((tg2) fVar).toJSON());
        }
        if (i17 == 0 && i18 == 0 && (finderItemH = cl2.k.f24702a.h(this.f235423g)) != null) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Kg(finderItemH.getFeedObject(), this.f338769d);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235425i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235425i = u0Var;
        return dispatch(sVar, this.f235424h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 8364;
    }
}
