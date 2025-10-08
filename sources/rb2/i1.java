package rb2;

import g32.i4;
import wq4.eu1;
import wq4.fu1;
import wq4.kd;
import wq4.ms0;
import wq4.oh5;

/* loaded from: classes3.dex */
public final class i1 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f343975u;

    /* renamed from: v, reason: collision with root package name */
    public final h1 f343976v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(long j16, long j17, String audienceUsername, ms0 finderCmdItem, h1 callback) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(audienceUsername, "audienceUsername");
        kotlin.jvm.internal.o.g(finderCmdItem, "finderCmdItem");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f343975u = "Finder.CgiFinderLiveModifyShopShelf";
        this.f343976v = callback;
        eu1 eu1Var = new eu1();
        eu1Var.set(3, Long.valueOf(j16));
        eu1Var.set(2, Long.valueOf(j17));
        eu1Var.set(5, np2.c.f(this.f338750n));
        eu1Var.set(1, i4.f235504a.a(6675));
        eu1Var.set(4, finderCmdItem);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = eu1Var;
        fu1 fu1Var = new fu1();
        fu1Var.set(0, new kd());
        kd kdVar = (kd) fu1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = fu1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivemodshopshelf";
        lVar.f66577d = 6675;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("init ");
        sb6.append(eu1Var.getLong(3));
        sb6.append(',');
        ms0 ms0Var = (ms0) eu1Var.getCustom(4);
        sb6.append(ms0Var != null ? Integer.valueOf(ms0Var.getInteger(0)) : null);
        sb6.append(',');
        sb6.append(eu1Var.getString(5));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveModifyShopShelf", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        fu1 resp = (fu1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343975u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        qb2.k2 k2Var = (qb2.k2) this.f343976v;
        k2Var.getClass();
        ah0.v.V(new qb2.j2(i16, i17, k2Var.f334526a, resp, str, k2Var.f334527b, k2Var.f334528c));
    }
}
