package rb2;

import g32.i4;
import wq4.fn1;
import wq4.gn1;

/* loaded from: classes.dex */
public final class s2 extends qp2.u {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f344050g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f344051h;

    /* renamed from: i */
    public int f344052i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(int i16, long j16, long j17, String objectNonceId, com.tencent.mm.protobuf.g gVar) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 22440;
        fn1 fn1Var = new fn1();
        fn1Var.set(3, Integer.valueOf(i16));
        fn1Var.set(1, i4.f235504a.a(22440));
        fn1Var.set(2, np2.c.f(this.f338769d));
        fn1Var.set(4, Long.valueOf(j16));
        fn1Var.set(5, Long.valueOf(j17));
        fn1Var.set(7, gVar);
        fn1Var.set(6, objectNonceId);
        lVar.f66574a = fn1Var;
        lVar.f66575b = new gn1();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetprizehistory";
        this.f344050g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderLiveLotteryHistory", "NetSceneFinderLiveLotteryHistory init, finderUsername = " + fn1Var.getString(2) + ", liveId = " + j16 + ", objectId = " + j17 + ", objectNonceId = " + objectNonceId + ", scene = " + i16 + ",  lastBuffer = " + gVar, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderLiveLotteryHistory", "onGYNetEnd, errType:" + i17 + ", errCode:" + i18 + ", errMsg:" + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f344051h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f344051h = u0Var;
        return dispatch(sVar, this.f344050g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 22440;
    }
}
