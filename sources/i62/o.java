package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import vn.w0;
import wq4.kd;
import wq4.oh5;
import wq4.xk1;
import wq4.yk1;

/* loaded from: classes.dex */
public final class o extends qp2.j {

    /* renamed from: t */
    public final String f267343t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String appid, int i16, String ticket, int i17, int i18, String gameUserId) {
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(ticket, "ticket");
        kotlin.jvm.internal.o.g(gameUserId, "gameUserId");
        this.f267343t = "Finder.CgiFinderLiveGetAuthorization";
        xk1 xk1Var = new xk1();
        xk1Var.set(1, i4.f235504a.a(4261));
        xk1Var.set(2, np2.c.f(this.f338750n));
        xk1Var.set(3, w0.k());
        xk1Var.set(4, ticket);
        xk1Var.set(5, appid);
        xk1Var.set(6, Integer.valueOf(i16));
        xk1Var.set(7, Integer.valueOf(i17));
        xk1Var.set(8, Integer.valueOf(i18));
        xk1Var.set(9, gameUserId);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = xk1Var;
        yk1 yk1Var = new yk1();
        yk1Var.set(0, new kd());
        kd kdVar = (kd) yk1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = yk1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetauthorization";
        lVar.f66577d = 4261;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveGetAuthorization", "init " + appid + ", " + i16, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        yk1 resp = (yk1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267343t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
