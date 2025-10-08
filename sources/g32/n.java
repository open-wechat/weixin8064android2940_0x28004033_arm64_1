package g32;

import wq4.al2;
import wq4.kd;
import wq4.np0;
import wq4.oh5;
import wq4.op0;

/* loaded from: classes.dex */
public final class n extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String finderUsername, int i16, int i17, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        np0 np0Var = new np0();
        np0Var.set(1, i4.f235504a.b(14597, al2Var));
        np0Var.set(2, finderUsername);
        np0Var.set(3, Integer.valueOf(i16));
        np0Var.set(4, Integer.valueOf(i17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = np0Var;
        op0 op0Var = new op0();
        op0Var.set(0, new kd());
        kd kdVar = (kd) op0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = op0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderapplystorepromotionrights";
        lVar.f66577d = 14597;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderApplyStorePromotionRights", "[init] finderUsername:" + finderUsername + " permissionType:" + i16 + ", operType:" + i17, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        op0 resp = (op0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderApplyStorePromotionRights", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        k12.b.f285577e.i0(3).j();
    }
}
