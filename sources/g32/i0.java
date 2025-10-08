package g32;

import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.rz0;
import wq4.sz0;

/* loaded from: classes2.dex */
public final class i0 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public int f235496t;

    /* JADX WARN: Illegal instructions before constructor call */
    public i0(String str, com.tencent.mm.protobuf.g gVar, al2 al2Var, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        al2 al2Var2 = null;
        byte b16 = 0;
        byte b17 = 0;
        al2Var = (i18 & 4) != 0 ? null : al2Var;
        i16 = (i18 & 8) != 0 ? 0 : i16;
        i17 = (i18 & 16) != 0 ? 0 : i17;
        super(al2Var2, b17 == true ? 1 : 0, 3, b16 == true ? 1 : 0);
        this.f235496t = 2;
        rz0 rz0Var = new rz0();
        rz0Var.set(1, i4.f235504a.b(10149, al2Var));
        rz0Var.set(2, str);
        rz0Var.set(3, gVar);
        rz0Var.set(4, Integer.valueOf(i16));
        rz0Var.set(5, Integer.valueOf(i17));
        sz0 sz0Var = new sz0();
        sz0Var.set(0, new kd());
        kd kdVar = (kd) sz0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = rz0Var;
        lVar.f66575b = sz0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetcollectionlist";
        lVar.f66577d = 10149;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetCollectionList", "init userName = " + str + ", lastBuffer:" + gVar, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        sz0 resp = (sz0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetCollectionList", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
