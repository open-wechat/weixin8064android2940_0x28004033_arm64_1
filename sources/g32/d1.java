package g32;

import wq4.kd;
import wq4.oh5;
import wq4.pl4;
import wq4.t31;
import wq4.u31;

/* loaded from: classes2.dex */
public final class d1 extends qp2.j {
    public d1(long j16, long j17) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        t31 t31Var = new t31();
        t31Var.set(1, i4.f235504a.b(8577, this.f338750n));
        t31Var.set(2, Long.valueOf(j16));
        t31Var.set(3, Long.valueOf(j17));
        t31Var.set(4, (pl4) ((oh5.n) ji2.q.f280231h.a().f280239g).getValue());
        u31 u31Var = new u31();
        u31Var.set(0, new kd());
        kd kdVar = (kd) u31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = t31Var;
        lVar.f66575b = u31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetnpssurvey";
        lVar.f66577d = 8577;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetNpsSurvey", "init objectId = " + j16 + ' ', null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        u31 resp = (u31) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetNpsSurvey", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
