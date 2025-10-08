package g32;

import wq4.kd;
import wq4.oh5;
import wq4.s41;
import wq4.t41;

/* loaded from: classes.dex */
public final class j1 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235518t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(String finderUsername, long j16, long j17, int i16, String ecSource, String productCardKey, int i17) {
        super(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(ecSource, "ecSource");
        kotlin.jvm.internal.o.g(productCardKey, "productCardKey");
        this.f235518t = "Finder.CgiFinderGetShareProductInfo";
        s41 s41Var = new s41();
        s41Var.set(1, i4.f235504a.b(4117, null));
        s41Var.set(2, finderUsername);
        s41Var.set(3, Long.valueOf(j16));
        s41Var.set(4, Long.valueOf(j17));
        s41Var.set(5, Integer.valueOf(i16));
        s41Var.set(9, ecSource);
        s41Var.set(10, Integer.valueOf(i17));
        s41Var.set(11, productCardKey);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = s41Var;
        t41 t41Var = new t41();
        t41Var.set(0, new kd());
        kd kdVar = (kd) t41Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = t41Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetshareproductinfo";
        lVar.f66577d = 4117;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetShareProductInfo", "init finderUsername:" + finderUsername + ", objectId:" + ah0.v.t(j16) + ", productId:" + ah0.v.t(j17) + ", shareScene:" + i16 + " reqType:" + i17, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        t41 resp = (t41) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235518t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
