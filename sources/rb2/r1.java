package rb2;

import g32.i4;
import wq4.al2;
import wq4.is5;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;
import wq4.rx1;
import wq4.sx1;

/* loaded from: classes3.dex */
public final class r1 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f344043u;

    /* renamed from: v, reason: collision with root package name */
    public final q1 f344044v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(long j16, long j17, String audienceUsername, long j18, int i16, long j19, int i17, int i18, al2 al2Var, int i19, q1 q1Var) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(audienceUsername, "audienceUsername");
        this.f344043u = "Finder.CgiFinderLivePromoteProduct";
        this.f344044v = q1Var;
        rx1 rx1Var = new rx1();
        rx1Var.set(3, Long.valueOf(j16));
        rx1Var.set(4, Long.valueOf(j17));
        rx1Var.set(2, audienceUsername);
        rx1Var.set(5, Long.valueOf(j18));
        is5 is5Var = new is5();
        is5Var.set(0, Long.valueOf(j18));
        is5Var.set(1, Integer.valueOf(i19));
        rx1Var.set(14, is5Var);
        rx1Var.set(6, Integer.valueOf(i17));
        rx1Var.set(8, Integer.valueOf(i16));
        rx1Var.set(9, Long.valueOf(j19));
        rx1Var.set(13, Integer.valueOf(i18));
        i4 i4Var = i4.f235504a;
        rx1Var.set(1, i4Var.a(5800));
        i4Var.h((rq0) rx1Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(j17))), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = rx1Var;
        sx1 sx1Var = new sx1();
        sx1Var.set(0, new kd());
        kd kdVar = (kd) sx1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = sx1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivepromoteproduct";
        lVar.f66577d = 5800;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLivePromoteProduct", "CgiFinderLivePromoteProduct init " + rx1Var.getLong(3) + ',' + rx1Var.getString(2) + ",productId:" + rx1Var.getLong(5) + ",ad_id:" + rx1Var.getLong(9) + ",promoteType:" + rx1Var.getInteger(8) + ",scene:" + rx1Var.getInteger(6), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        sx1 resp = (sx1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f344043u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        q1 q1Var = this.f344044v;
        if (q1Var != null) {
            q1Var.a(i16, i17, str, resp);
        }
    }
}
