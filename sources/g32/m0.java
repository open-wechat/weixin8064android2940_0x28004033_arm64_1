package g32;

import wq4.kd;
import wq4.oh5;
import wq4.r01;
import wq4.s01;

/* loaded from: classes.dex */
public final class m0 extends qp2.j {
    public m0(long j16, int i16, String str) {
        super(null, null, 3, null);
        r01 r01Var = new r01();
        r01Var.set(3, str);
        r01Var.set(1, Long.valueOf(j16));
        r01Var.set(2, Integer.valueOf(i16));
        s01 s01Var = new s01();
        s01Var.set(0, new kd());
        kd kdVar = (kd) s01Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = r01Var;
        lVar.f66575b = s01Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetfeedhelppromotionedlist";
        lVar.f66577d = 14058;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetFeedHelpPromotionedList", "init lastBuffer:" + str, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        s01 resp = (s01) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetFeedHelpPromotionedList", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
