package g32;

import wq4.kd;
import wq4.oh5;
import wq4.yh2;
import wq4.zh2;

/* loaded from: classes.dex */
public final class h2 extends qp2.j {

    /* renamed from: t */
    public final String f235477t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(int i16, String username) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(username, "username");
        this.f235477t = "Finder.CgiFinderPoiSearch";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        yh2 yh2Var = new yh2();
        yh2Var.set(3, Integer.valueOf(i16));
        yh2Var.set(2, username);
        lVar.f66574a = yh2Var;
        zh2 zh2Var = new zh2();
        zh2Var.set(0, new kd());
        kd kdVar = (kd) zh2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = zh2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetpostprevdata";
        lVar.f66577d = 4139;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderPoiSearch", "[init] dataType:" + i16, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        zh2 resp = (zh2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235477t, "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
