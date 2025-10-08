package g32;

import wq4.yr2;
import wq4.zr2;

/* loaded from: classes2.dex */
public final class p6 extends qp2.u {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235644g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235645h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(String friendUsername, String poiId) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(friendUsername, "friendUsername");
        kotlin.jvm.internal.o.g(poiId, "poiId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6495;
        yr2 yr2Var = new yr2();
        yr2Var.set(1, i4.f235504a.a(6495));
        yr2Var.set(3, friendUsername);
        yr2Var.set(2, poiId);
        lVar.f66574a = yr2Var;
        lVar.f66575b = new zr2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderunbindpoi";
        this.f235644g = lVar.a();
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderUnBindPoiStream", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235645h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235645h = u0Var;
        return dispatch(sVar, this.f235644g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6495;
    }
}
