package g32;

import com.tencent.midas.data.APMidasPluginInfo;
import wq4.ek2;
import wq4.fk2;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class l2 extends qp2.j {

    /* renamed from: t */
    public final String f235542t;

    public l2(int i16) {
        super(null, null, 2, null);
        this.f235542t = "Finder.CgiFinderRecommendNickname";
        ek2 ek2Var = new ek2();
        ek2Var.set(1, Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ek2Var;
        fk2 fk2Var = new fk2();
        fk2Var.set(0, new kd());
        kd kdVar = (kd) fk2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = fk2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderrecommendnickname";
        lVar.f66577d = 4076;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderRecommendNickname", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        fk2 resp = (fk2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235542t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
