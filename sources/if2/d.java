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
import wq4.qn0;
import wq4.rn0;

/* loaded from: classes2.dex */
public final class d extends j {

    /* renamed from: t, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f269760t;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(al2 al2Var, String finderUsername, com.tencent.mm.protobuf.g gVar, int i16, kotlin.jvm.internal.i iVar) {
        al2 al2Var2 = null;
        byte b16 = 0;
        byte b17 = 0;
        al2Var = (i16 & 1) != 0 ? null : al2Var;
        gVar = (i16 & 4) != 0 ? null : gVar;
        o.g(finderUsername, "finderUsername");
        super(al2Var2, b17 == true ? 1 : 0, 3, b16 == true ? 1 : 0);
        qn0 qn0Var = new qn0();
        this.f269760t = gVar;
        qn0Var.f408404d = i4.f235504a.b(8718, al2Var);
        qn0Var.f408405e = finderUsername;
        qn0Var.f408406f = gVar;
        l lVar = new l();
        lVar.f66574a = qn0Var;
        rn0 rn0Var = new rn0();
        rn0Var.setBaseResponse(new kd());
        kd baseResponse = rn0Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = rn0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/fetchfindermymembershipsubscriber";
        lVar.f66577d = 8718;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        rn0 resp = (rn0) fVar;
        o.g(resp, "resp");
        m2.j("Cgi.FinderFetchMyMembershipSubscriberCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
