package rb2;

import g32.i4;
import wq4.kd;
import wq4.oh5;
import wq4.q81;
import wq4.r81;

/* loaded from: classes2.dex */
public final class z extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(long j16, long j17, int i16, String reportData) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(reportData, "reportData");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        q81 q81Var = new q81();
        q81Var.set(1, i4.f235504a.a(8488));
        q81Var.set(3, Long.valueOf(j17));
        q81Var.set(4, Integer.valueOf(i16));
        q81Var.set(2, Long.valueOf(j16));
        q81Var.set(5, reportData);
        lVar.f66574a = q81Var;
        r81 r81Var = new r81();
        r81Var.set(0, new kd());
        kd kdVar = (kd) r81Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = r81Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveadreport";
        lVar.f66577d = 8488;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderLiveAdReport", "[CgiFinderLiveAdReport] feedId=" + j16 + " liveId=" + j17 + " scene=" + i16, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        r81 resp = (r81) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderLiveAdReport", "[CgiFinderLiveAdReport] failed errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
