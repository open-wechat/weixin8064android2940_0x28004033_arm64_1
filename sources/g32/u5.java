package g32;

import wq4.al2;
import wq4.kd;
import wq4.q92;
import wq4.r92;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class u5 extends qp2.u {

    /* renamed from: g */
    public final int f235743g;

    /* renamed from: h */
    public final Long f235744h;

    /* renamed from: i */
    public final com.tencent.mm.modelbase.o f235745i;

    /* renamed from: m */
    public com.tencent.mm.modelbase.u0 f235746m;

    public u5(int i16, Long l16, String str, Long l17, al2 al2Var) {
        super(al2Var);
        this.f235743g = i16;
        this.f235744h = l17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5909;
        q92 q92Var = new q92();
        if (l16 != null) {
            q92Var.set(2, Long.valueOf(l16.longValue()));
        }
        q92Var.set(5, str);
        if (l17 != null) {
            q92Var.set(4, Long.valueOf(l17.longValue()));
        }
        q92Var.set(3, Integer.valueOf(i16));
        q92Var.set(1, i4.f235504a.b(5909, al2Var));
        rq0 rq0Var = (rq0) q92Var.getCustom(1);
        if (rq0Var != null) {
            rq0Var.set(1, Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0));
        }
        lVar.f66574a = q92Var;
        r92 r92Var = new r92();
        r92Var.set(0, new kd());
        lVar.f66575b = r92Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermodevent";
        this.f235745i = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderModEvent", "NetSceneFinderModEvent init eventTopicId: " + l16 + " userName: " + str + ", objectId:" + l17, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderModEvent", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235746m;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235746m = u0Var;
        return dispatch(sVar, this.f235745i, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5909;
    }
}
