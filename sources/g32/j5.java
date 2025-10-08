package g32;

import wq4.a11;
import wq4.z01;

/* loaded from: classes2.dex */
public final class j5 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235527g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235528h;

    /* renamed from: i, reason: collision with root package name */
    public final String f235529i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(com.tencent.mm.protobuf.g gVar, String userName) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f235529i = "Finder.NetSceneFinderGetFollowTopicList";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 712;
        z01 z01Var = new z01();
        z01Var.set(1, gVar);
        z01Var.set(3, i4.f235504a.a(712));
        z01Var.set(2, userName);
        lVar.f66574a = z01Var;
        lVar.f66575b = new a11();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetfollowtopiclist";
        this.f235527g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetFollowTopicList", "NetSceneFinderGetFollowList init ", null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235529i, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            ql3.f.INSTANCE.idkeyStat(1279L, 7L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1279L, 8L, 1L, false);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235528h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235528h = u0Var;
        return dispatch(sVar, this.f235527g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 712;
    }
}
