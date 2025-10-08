package rb2;

import wq4.kd;
import wq4.o10;
import wq4.oh5;
import wq4.p10;

/* loaded from: classes2.dex */
public final class p2 extends y {

    /* renamed from: u */
    public final String f344028u;

    public p2(int i16, int i17, int i18, int i19, int i26) {
        super(null, 1, null);
        this.f344028u = "Finder.CgiTestClientSpeed";
        o10 o10Var = new o10();
        o10Var.set(1, Integer.valueOf(i16));
        o10Var.set(2, Integer.valueOf(i17));
        o10Var.set(3, Integer.valueOf(i18));
        o10Var.set(4, Integer.valueOf(i19));
        o10Var.set(5, Integer.valueOf(i26));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiTestClientSpeed", "sceneCode:" + i16 + " opCode:" + i17 + " uploadSize:" + i18 + " downloadSize:" + i19 + " concurrentNum:" + i26, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = o10Var;
        p10 p10Var = new p10();
        p10Var.set(0, new kd());
        kd kdVar = (kd) p10Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = p10Var;
        lVar.f66576c = " /cgi-bin/micromsg-bin/clientspeedtest";
        lVar.f66577d = 4138;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        p10 resp = (p10) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f344028u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
