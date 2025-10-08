package g32;

import wq4.al2;
import wq4.t01;
import wq4.u01;

/* loaded from: classes2.dex */
public final class k5 extends qp2.u {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235537g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235538h;

    public k5(com.tencent.mm.protobuf.g gVar, long j16, boolean z16, al2 al2Var) {
        super(null, 1, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3593;
        t01 t01Var = new t01();
        t01Var.set(2, np2.c.f(al2Var));
        t01Var.set(4, gVar);
        t01Var.set(5, Long.valueOf(j16));
        t01Var.set(3, Integer.valueOf(z16 ? 2 : 1));
        t01Var.set(1, i4.f235504a.a(3593));
        lVar.f66574a = t01Var;
        lVar.f66575b = new u01();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetfeedlikedlist";
        this.f235537g = lVar.a();
        StringBuilder sb6 = new StringBuilder("NetSceneFinderGetFriendRecommendList feedId:");
        sb6.append(j16);
        sb6.append(", scene: $");
        sb6.append(t01Var.getInteger(3));
        sb6.append(", lastBuff is Null? ");
        sb6.append(gVar == null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetFriendRecommendList", sb6.toString(), null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetFriendRecommendList", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235538h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235538h = u0Var;
        return dispatch(sVar, this.f235537g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3593;
    }
}
