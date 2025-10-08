package g32;

import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.qh2;
import wq4.rh2;
import wq4.rq0;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class f2 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235450t;

    /* renamed from: u, reason: collision with root package name */
    public final qh2 f235451u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(xa1 appMsg, tb2.e roomData, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(appMsg, "appMsg");
        kotlin.jvm.internal.o.g(roomData, "roomData");
        this.f235450t = "Finder.CgiFinderPostBoxMsg";
        qh2 qh2Var = new qh2();
        this.f235451u = qh2Var;
        qh2Var.set(2, com.tencent.mm.protobuf.g.b(((zd2.x0) ((zd2.v0) roomData.a(zd2.v0.class)).business(zd2.x0.class)).f444314n));
        qh2Var.set(3, appMsg);
        qh2Var.set(4, Long.valueOf(((zd2.x0) roomData.a(zd2.x0.class)).f444317q.getLong(0)));
        qh2Var.set(5, Long.valueOf(((zd2.x0) roomData.a(zd2.x0.class)).f444313m));
        qh2Var.set(6, ((zd2.x0) roomData.a(zd2.x0.class)).f444321u);
        qh2Var.set(7, 2);
        qh2Var.set(8, np2.c.f(al2Var));
        i4 i4Var = i4.f235504a;
        qh2Var.set(1, i4Var.a(6888));
        i4Var.h((rq0) qh2Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(((zd2.x0) roomData.a(zd2.x0.class)).f444313m))), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = qh2Var;
        rh2 rh2Var = new rh2();
        rh2Var.set(0, new kd());
        kd kdVar = (kd) rh2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = rh2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpostliveappmsg";
        lVar.f66577d = 6888;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("CgiFinderPostBoxMsg init ");
        sb6.append(qh2Var.getLong(4));
        sb6.append(",msgType ");
        xa1 xa1Var = (xa1) qh2Var.getCustom(3);
        sb6.append(xa1Var != null ? Integer.valueOf(xa1Var.getInteger(1)) : null);
        sb6.append(", client_msg_id:");
        xa1 xa1Var2 = (xa1) qh2Var.getCustom(3);
        sb6.append(xa1Var2 != null ? xa1Var2.getString(2) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderPostBoxMsg", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        rh2 resp = (rh2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235450t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
