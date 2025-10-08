package g32;

import wq4.gt2;
import wq4.ht2;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class r3 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235668t;

    public r3(String str, com.tencent.mm.protobuf.g gVar) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        this.f235668t = "Finder.CgiFinderPoiSearch";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        gt2 gt2Var = new gt2();
        gt2Var.set(3, str);
        gt2Var.set(4, gVar);
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        gt2Var.set(5, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        gt2Var.set(6, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        lVar.f66574a = gt2Var;
        ht2 ht2Var = new ht2();
        ht2Var.set(0, new kd());
        kd kdVar = (kd) ht2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ht2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderuserpoi";
        lVar.f66577d = 4035;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderPoiSearch", "[init] finder_username:" + str, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ht2 resp = (ht2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235668t, "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
