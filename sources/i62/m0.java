package i62;

import android.content.Context;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import md2.k4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.qh2;
import wq4.rh2;
import wq4.rq0;
import wq4.xa1;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class m0 extends qp2.j {

    /* renamed from: w */
    public static final l0 f267338w = new l0(null);

    /* renamed from: t */
    public final tb2.e f267339t;

    /* renamed from: u */
    public final di5.r f267340u;

    /* renamed from: v */
    public final String f267341v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(xa1 appMsg, tb2.e roomData, al2 al2Var, di5.r rVar) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(appMsg, "appMsg");
        kotlin.jvm.internal.o.g(roomData, "roomData");
        this.f267339t = roomData;
        this.f267340u = rVar;
        this.f267341v = "Finder.CgiFinderPostLiveAppMsg";
        qh2 qh2Var = new qh2();
        qh2Var.set(2, com.tencent.mm.protobuf.g.b(((x0) ((v0) roomData.a(v0.class)).business(x0.class)).f444314n));
        qh2Var.set(3, appMsg);
        qh2Var.set(4, Long.valueOf(((x0) roomData.a(x0.class)).f444317q.getLong(0)));
        qh2Var.set(5, Long.valueOf(((x0) roomData.a(x0.class)).f444313m));
        qh2Var.set(6, ((x0) roomData.a(x0.class)).f444321u);
        qh2Var.set(7, Integer.valueOf(k4.f304092a.A1() ? 1 : 2));
        qh2Var.set(8, np2.c.f(al2Var));
        i4 i4Var = i4.f235504a;
        qh2Var.set(1, i4Var.a(6888));
        i4Var.h((rq0) qh2Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(((x0) roomData.a(x0.class)).f444313m))), null);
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
        StringBuilder sb6 = new StringBuilder("CgiFinderPostLiveAppMsg init ");
        sb6.append(qh2Var.getLong(4));
        sb6.append(",msgType ");
        xa1 xa1Var = (xa1) qh2Var.getCustom(3);
        sb6.append(xa1Var != null ? Integer.valueOf(xa1Var.getInteger(1)) : null);
        sb6.append(",is_float:");
        xa1 xa1Var2 = (xa1) qh2Var.getCustom(3);
        sb6.append(xa1Var2 != null ? Integer.valueOf(xa1Var2.getInteger(9)) : null);
        sb6.append(",floatType:");
        xa1 xa1Var3 = (xa1) qh2Var.getCustom(3);
        sb6.append(xa1Var3 != null ? Integer.valueOf(xa1Var3.getInteger(10)) : null);
        sb6.append(", replyMsgSeq:");
        xa1 xa1Var4 = (xa1) qh2Var.getCustom(3);
        sb6.append(xa1Var4 != null ? Long.valueOf(xa1Var4.getLong(3)) : null);
        m2.j("Finder.CgiFinderPostLiveAppMsg", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        rh2 resp = (rh2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267341v, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        k4 k4Var = k4.f304092a;
        int integer = resp.getInteger(6);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k4Var.L(integer, context, this.f267339t);
        di5.r rVar = this.f267340u;
        if (rVar != null) {
            rVar.E(Integer.valueOf(i16), Integer.valueOf(i17), str, resp);
        }
    }
}
