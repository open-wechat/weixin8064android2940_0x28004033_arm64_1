package if2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.sn0;
import wq4.tn0;

/* loaded from: classes9.dex */
public final class e extends j {

    /* renamed from: t, reason: collision with root package name */
    public final sn0 f269761t;

    public e(al2 al2Var, String str, int i16, int i17, int i18) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        sn0 sn0Var = new sn0();
        this.f269761t = sn0Var;
        sn0Var.f410036d = i4.f235504a.b(8732, al2Var);
        sn0Var.f410037e = str;
        sn0Var.f410038f = i16;
        sn0Var.f410039g = i17;
        sn0Var.f410041i = String.valueOf(i18);
        l lVar = new l();
        lVar.f66574a = sn0Var;
        tn0 tn0Var = new tn0();
        tn0Var.setBaseResponse(new kd());
        kd baseResponse = tn0Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = tn0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/fetchfindersubscribemembershippaybill";
        lVar.f66577d = 8732;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        tn0 resp = (tn0) fVar;
        o.g(resp, "resp");
        m2.j("Cgi.FinderFetchSubscribeMembershipPayBillCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + " inletSource=" + this.f269761t.f410041i, null);
    }
}
