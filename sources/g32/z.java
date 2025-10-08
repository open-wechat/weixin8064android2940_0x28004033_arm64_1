package g32;

import wq4.al2;
import wq4.fw0;
import wq4.gw0;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes.dex */
public final class z extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(al2 al2Var, String posterFinderUsername, long j16, String sourceFeedId, int i16) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(posterFinderUsername, "posterFinderUsername");
        kotlin.jvm.internal.o.g(sourceFeedId, "sourceFeedId");
        fw0 fw0Var = new fw0();
        fw0Var.set(1, i4.f235504a.b(13468, al2Var));
        fw0Var.set(2, posterFinderUsername);
        fw0Var.set(3, Long.valueOf(j16));
        fw0Var.set(4, sourceFeedId);
        fw0Var.set(5, Integer.valueOf(i16));
        gw0 gw0Var = new gw0();
        gw0Var.set(0, new kd());
        kd kdVar = (kd) gw0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = fw0Var;
        lVar.f66575b = gw0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderdramapurchase";
        lVar.f66577d = 13468;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        gw0 resp = (gw0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderDramaPurchase", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
