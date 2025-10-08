package rb2;

import g32.i4;
import wq4.kd;
import wq4.oh5;
import wq4.te1;
import wq4.ue1;

/* loaded from: classes.dex */
public final class a0 extends y {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(int i16, long j16, com.tencent.mm.protobuf.g gVar, String finderUserName) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        te1 te1Var = new te1();
        te1Var.set(1, Integer.valueOf(i16));
        te1Var.set(2, Long.valueOf(j16));
        te1Var.set(3, i4.f235504a.a(4013));
        te1Var.set(4, gVar);
        te1Var.set(5, finderUserName);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = te1Var;
        ue1 ue1Var = new ue1();
        ue1Var.set(0, new kd());
        kd kdVar = (kd) ue1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ue1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveattendlottery";
        lVar.f66577d = 4013;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveAttendLottery", "init " + te1Var.getInteger(1) + ", " + te1Var.getLong(2), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ue1 resp = (ue1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveAttendLottery", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveAttendLottery", "coupon list result:" + ah0.b0.g(resp), null);
        }
    }
}
