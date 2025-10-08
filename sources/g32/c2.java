package g32;

import wq4.kd;
import wq4.oh5;
import wq4.ug2;
import wq4.vg2;

/* loaded from: classes2.dex */
public final class c2 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235389t;

    public c2(String str, String str2) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        this.f235389t = "Finder.CgiFinderPoiSearch";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ug2 ug2Var = new ug2();
        ug2Var.set(2, str);
        ug2Var.set(3, str2);
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        ug2Var.set(4, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        ug2Var.set(5, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        lVar.f66574a = ug2Var;
        vg2 vg2Var = new vg2();
        vg2Var.set(0, new kd());
        kd kdVar = (kd) vg2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = vg2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpoisearch";
        lVar.f66577d = 5884;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderPoiSearch", "[init] query:" + str + ", finder_username:" + str2, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        vg2 resp = (vg2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235389t, "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
