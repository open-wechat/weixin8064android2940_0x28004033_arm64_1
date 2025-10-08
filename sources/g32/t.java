package g32;

import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.ou0;
import wq4.pu0;

/* loaded from: classes.dex */
public final class t extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(al2 al2Var, String posterFinderUsername, long j16, String sourceFeedId, int i16) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(posterFinderUsername, "posterFinderUsername");
        kotlin.jvm.internal.o.g(sourceFeedId, "sourceFeedId");
        ou0 ou0Var = new ou0();
        ou0Var.set(1, i4.f235504a.b(7421, al2Var));
        ou0Var.set(2, posterFinderUsername);
        ou0Var.set(3, Long.valueOf(j16));
        ou0Var.set(4, sourceFeedId);
        ou0Var.set(5, Integer.valueOf(i16));
        pu0 pu0Var = new pu0();
        pu0Var.set(0, new kd());
        kd kdVar = (kd) pu0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ou0Var;
        lVar.f66575b = pu0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercoursepurchase";
        lVar.f66577d = 7421;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        pu0 resp = (pu0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderCoursePurchase", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
