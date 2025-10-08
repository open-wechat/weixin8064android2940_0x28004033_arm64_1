package bp2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.ho1;
import wq4.io1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes.dex */
public final class c extends j {
    public c(String str, g gVar) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        l lVar = new l();
        ho1 ho1Var = new ho1();
        ho1Var.set(1, i4.f235504a.a(7485));
        ho1Var.set(3, str);
        ho1Var.set(2, gVar);
        lVar.f66574a = ho1Var;
        io1 io1Var = new io1();
        io1Var.set(0, new kd());
        kd kdVar = (kd) io1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = io1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetvotinghistory";
        lVar.f66577d = 7485;
        k(lVar.a());
        m2.j("CgiFinderLiveGetVotingHistory", "[CgiFinderLiveGetVotingHistory] init", null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, f fVar, n1 n1Var) {
        io1 resp = (io1) fVar;
        o.g(resp, "resp");
        m2.j("CgiFinderLiveGetVotingHistory", "[CgiFinderLiveGetVotingHistory] CgiEnd errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
