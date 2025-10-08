package li2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.kd;
import wq4.oh5;
import wq4.qc0;
import wq4.rc0;

/* loaded from: classes.dex */
public final class c extends j {

    /* renamed from: t, reason: collision with root package name */
    public final String f298279t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String orderId) {
        super(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
        o.g(orderId, "orderId");
        this.f298279t = "Finder.CgiFinderLiveEcCustomerGetOrderInfo";
        qc0 qc0Var = new qc0();
        qc0Var.set(1, orderId);
        l lVar = new l();
        lVar.f66574a = qc0Var;
        rc0 rc0Var = new rc0();
        rc0Var.set(0, new kd());
        kd kdVar = (kd) rc0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = rc0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/eccustomergetorderinfo";
        lVar.f66577d = 10063;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveEcCustomerGetOrderInfo", "init CgiFinderLiveEcCustomerGetOrderInfo", null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, f fVar, n1 n1Var) {
        rc0 resp = (rc0) fVar;
        o.g(resp, "resp");
        m2.j(this.f298279t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
