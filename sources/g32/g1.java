package g32;

import com.tencent.midas.data.APMidasPluginInfo;
import wq4.al2;
import wq4.j41;
import wq4.k41;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class g1 extends qp2.j {
    public g1(al2 al2Var, String str) {
        super(al2Var, null, 2, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        j41 j41Var = new j41();
        j41Var.set(1, i4.f235504a.b(8755, al2Var));
        j41Var.set(2, str);
        lVar.f66574a = j41Var;
        k41 k41Var = new k41();
        k41Var.set(0, new kd());
        kd kdVar = (kd) k41Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = k41Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetrecommendreasonheader";
        lVar.f66577d = 16734;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderGetRecommendReasonHeader", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        k41 resp = (k41) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderGetRecommendReasonHeader", "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " resp=" + resp, null);
    }
}
