package g32;

import wq4.al2;
import wq4.kd;
import wq4.ms0;
import wq4.oh5;
import wq4.pt2;
import wq4.qt2;

/* loaded from: classes.dex */
public final class s3 extends qp2.j {
    /* JADX WARN: Illegal instructions before constructor call */
    public s3(int i16, String url, int i17, ms0 ms0Var, al2 al2Var, String str, com.tencent.mm.protobuf.g gVar, int i18, kotlin.jvm.internal.i iVar) {
        url = (i18 & 2) != 0 ? "" : url;
        i17 = (i18 & 4) != 0 ? 0 : i17;
        ms0Var = (i18 & 8) != 0 ? null : ms0Var;
        al2Var = (i18 & 16) != 0 ? null : al2Var;
        str = (i18 & 32) != 0 ? null : str;
        gVar = (i18 & 64) != 0 ? null : gVar;
        kotlin.jvm.internal.o.g(url, "url");
        super(al2Var, null, 2, null);
        pt2 pt2Var = new pt2();
        pt2Var.set(1, i4.f235504a.b(4046, al2Var));
        pt2Var.set(2, str == null ? np2.c.f(al2Var) : str);
        pt2Var.set(3, Integer.valueOf(i16));
        pt2Var.set(4, url);
        pt2Var.set(6, Integer.valueOf(i17));
        pt2Var.set(7, ms0Var);
        pt2Var.set(8, gVar);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = pt2Var;
        qt2 qt2Var = new qt2();
        qt2Var.set(0, new kd());
        kd kdVar = (kd) qt2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = qt2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderutils";
        lVar.f66577d = 4046;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderUtils", "init type:" + i16 + ", url:" + url, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        qt2 resp = (qt2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderUtils", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
