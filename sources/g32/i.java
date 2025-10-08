package g32;

import com.tencent.midas.data.APMidasPluginInfo;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.u41;
import wq4.v41;

/* loaded from: classes.dex */
public final class i extends qp2.j {
    public i(al2 al2Var, long j16, long j17, long j18, com.tencent.mm.protobuf.g gVar) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        u41 u41Var = new u41();
        u41Var.set(1, i4.f235504a.b(15018, al2Var));
        u41Var.set(4, Long.valueOf(j16));
        u41Var.set(2, Long.valueOf(j17));
        u41Var.set(3, Long.valueOf(j18));
        if (gVar != null) {
            u41Var.set(5, gVar);
        }
        lVar.f66574a = u41Var;
        v41 v41Var = new v41();
        v41Var.set(0, new kd());
        kd kdVar = (kd) v41Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = v41Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetsubtitle";
        lVar.f66577d = 15018;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("CgiFInderGetSubtitle", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        v41 resp = (v41) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("CgiFInderGetSubtitle", "onCgiEnd " + resp, null);
    }
}
