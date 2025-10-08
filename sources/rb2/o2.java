package rb2;

import g32.i4;
import wq4.kd;
import wq4.oh5;
import wq4.pn1;
import wq4.qn1;

/* loaded from: classes.dex */
public final class o2 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f344022u;

    public o2(long j16) {
        super(null, 1, null);
        this.f344022u = "Finder.CgiGetProductReplayUrl";
        pn1 pn1Var = new pn1();
        pn1Var.set(1, i4.f235504a.a(6613));
        pn1Var.set(2, Long.valueOf(j16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = pn1Var;
        qn1 qn1Var = new qn1();
        qn1Var.set(0, new kd());
        kd kdVar = (kd) qn1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = qn1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetreplayurl";
        lVar.f66577d = 6613;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetProductReplayUrl", "init " + pn1Var.getLong(2), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        qn1 resp = (qn1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f344022u, "errcode " + i17 + " , errType:" + i16, null);
    }
}
