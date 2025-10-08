package rb2;

import g32.i4;
import wq4.fm1;
import wq4.gm1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes.dex */
public final class b1 extends y {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(int i16, long j16, long j17, String objectNonceId, com.tencent.mm.protobuf.g gVar, int i17, kotlin.jvm.internal.i iVar) {
        super(null, 1, null);
        gVar = (i17 & 16) != 0 ? null : gVar;
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        fm1 fm1Var = new fm1();
        fm1Var.set(3, Integer.valueOf(i16));
        fm1Var.set(1, i4.f235504a.a(6484));
        fm1Var.set(2, np2.c.f(this.f338750n));
        fm1Var.set(4, Long.valueOf(j16));
        fm1Var.set(5, Long.valueOf(j17));
        fm1Var.set(7, gVar);
        fm1Var.set(6, objectNonceId);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = fm1Var;
        gm1 gm1Var = new gm1();
        gm1Var.set(0, new kd());
        kd kdVar = (kd) gm1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = gm1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetlotteryhistory";
        lVar.f66577d = 6484;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveLotteryHistory", "CgiFinderLiveLotteryHistory init, finderUsername = " + fm1Var.getString(2) + ", liveId = " + j16 + ", objectId = " + j17 + ", objectNonceId = " + objectNonceId + ", scene = " + i16 + ",  lastBuffer = " + gVar, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        gm1 resp = (gm1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveLotteryHistory", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
