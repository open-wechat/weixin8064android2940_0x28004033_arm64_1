package g32;

import com.tencent.midas.data.APMidasPluginInfo;
import java.util.List;
import wq4.kd;
import wq4.oh5;
import wq4.w41;
import wq4.x41;

/* loaded from: classes.dex */
public final class k1 extends qp2.j {

    /* renamed from: t */
    public final String f235534t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(List exptIds) {
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(exptIds, "exptIds");
        this.f235534t = "Finder.CgiFinderGetSvrExptConfig";
        w41 w41Var = new w41();
        w41Var.set(1, i4.f235504a.b(5864, this.f338750n));
        w41Var.getList(2).addAll(exptIds);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = w41Var;
        x41 x41Var = new x41();
        x41Var.set(0, new kd());
        kd kdVar = (kd) x41Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = x41Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetsvrexptconfig";
        lVar.f66577d = 5864;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetSvrExptConfig", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        x41 resp = (x41) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235534t, "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
