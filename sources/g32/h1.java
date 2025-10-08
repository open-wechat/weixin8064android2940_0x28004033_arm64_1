package g32;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import wq4.al2;
import wq4.kd;
import wq4.l41;
import wq4.m41;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class h1 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public int f235476t;

    public h1(al2 al2Var, String str, com.tencent.mm.protobuf.g gVar, Integer num) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        l41 l41Var = new l41();
        i4 i4Var = i4.f235504a;
        l41Var.set(1, i4Var.b(21396, al2Var));
        l41Var.set(2, str);
        l41Var.set(3, gVar);
        if (num != null) {
            num.intValue();
            l41Var.set(5, Integer.valueOf(num.intValue()));
        }
        l41Var.set(4, i4Var.m());
        lVar.f66574a = l41Var;
        m41 m41Var = new m41();
        m41Var.set(0, new kd());
        kd kdVar = (kd) m41Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = m41Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetrecommendreasonstream";
        lVar.f66577d = 21396;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderGetRecommendReasonHeader", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList<FinderObject> list;
        m41 resp = (m41) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderGetRecommendReasonHeader", "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " resp=" + resp, null);
        if (i16 == 0 && i17 == 0 && (list = resp.getList(2)) != null) {
            for (FinderObject finderObject : list) {
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.d(finderObject);
                f3Var.Kg(finderObject, this.f338750n);
            }
        }
    }
}
