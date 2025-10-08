package rb2;

import g32.i4;
import wq4.kd;
import wq4.lp1;
import wq4.mp1;
import wq4.oh5;

/* loaded from: classes3.dex */
public final class a1 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f343929u;

    /* renamed from: v, reason: collision with root package name */
    public final z0 f343930v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(long j16, long j17, String finderUsername, String stockId, int i16, int i17, long j18, z0 callback) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(stockId, "stockId");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f343929u = "Finder.CgiFinderLiveIssueCoupon";
        this.f343930v = callback;
        lp1 lp1Var = new lp1();
        lp1Var.set(1, i4.f235504a.a(5941));
        lp1Var.set(4, Long.valueOf(j16));
        lp1Var.set(3, Long.valueOf(j17));
        lp1Var.set(2, finderUsername);
        lp1Var.set(5, stockId);
        lp1Var.set(6, Integer.valueOf(i16));
        lp1Var.set(7, Integer.valueOf(i17));
        lp1Var.set(8, Long.valueOf(j18));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = lp1Var;
        mp1 mp1Var = new mp1();
        mp1Var.set(0, new kd());
        kd kdVar = (kd) mp1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = mp1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveissuecoupon";
        lVar.f66577d = 5941;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveIssueCoupon", "init " + lp1Var.getLong(4) + ", " + lp1Var.getString(2), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        mp1 resp = (mp1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343929u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        qb2.i2 i2Var = (qb2.i2) this.f343930v;
        i2Var.getClass();
        ah0.v.V(new qb2.h2(i16, i17, i2Var.f334467a, str, resp));
    }
}
