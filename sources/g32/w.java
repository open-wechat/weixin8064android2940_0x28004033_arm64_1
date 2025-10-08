package g32;

import wq4.kd;
import wq4.oh5;
import wq4.ov0;
import wq4.pv0;

/* loaded from: classes.dex */
public final class w extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235767t;

    public w(long j16) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        this.f235767t = "Finder.CgiFinderDelCollectionWatching";
        ov0 ov0Var = new ov0();
        ov0Var.set(1, i4.f235504a.b(22894, this.f338750n));
        ov0Var.set(2, Long.valueOf(j16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ov0Var;
        pv0 pv0Var = new pv0();
        pv0Var.set(0, new kd());
        kd kdVar = (kd) pv0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = pv0Var;
        lVar.f66576c = " /cgi-bin/micromsg-bin/finderdelcollectionwatching";
        lVar.f66577d = 22894;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        pv0 resp = (pv0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235767t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
