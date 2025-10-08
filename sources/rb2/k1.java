package rb2;

import wq4.gg2;
import wq4.hg2;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes.dex */
public final class k1 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final j1 f343989u;

    /* renamed from: v, reason: collision with root package name */
    public final String f343990v;

    public k1(long j16, String str, long j17, int i16, int i17, int i18, j1 j1Var) {
        super(null, 1, null);
        this.f343989u = j1Var;
        this.f343990v = "Finder.CgiFinderLivePause";
        gg2 gg2Var = new gg2();
        gg2Var.set(3, Long.valueOf(j16));
        gg2Var.set(1, str);
        gg2Var.set(2, Long.valueOf(j17));
        gg2Var.set(4, Integer.valueOf(i16));
        gg2Var.set(5, Integer.valueOf(i17));
        gg2Var.set(6, Integer.valueOf(i18));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = gg2Var;
        hg2 hg2Var = new hg2();
        hg2Var.set(0, new kd());
        kd kdVar = (kd) hg2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = hg2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpauselive";
        lVar.f66577d = 4197;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLivePause", "CgiFinderLivePause init " + gg2Var.getLong(3) + ',' + gg2Var.getString(1) + ",pause_second:" + gg2Var.getInteger(4) + ",pause_mode:" + gg2Var.getInteger(5), null);
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        hg2 resp = (hg2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343990v, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        j1 j1Var = this.f343989u;
        if (j1Var != null) {
            j1Var.a(i16, i17, str, resp);
        }
    }
}
