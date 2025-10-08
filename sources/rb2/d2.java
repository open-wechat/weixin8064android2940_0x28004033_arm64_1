package rb2;

import g32.i4;
import nt0.kc;
import wq4.kd;
import wq4.ku1;
import wq4.o52;
import wq4.p52;

/* loaded from: classes.dex */
public final class d2 extends y {

    /* renamed from: u */
    public final String f343949u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(tb2.e liveData, ku1 msg, int i16) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f343949u = "Finder.CgiFinderLiveTopComment";
        o52 o52Var = new o52();
        o52Var.set(1, i4.f235504a.a(6295));
        o52Var.set(3, Long.valueOf(((zd2.x0) liveData.a(zd2.x0.class)).f444317q.getLong(0)));
        o52Var.set(2, Long.valueOf(((zd2.x0) liveData.a(zd2.x0.class)).f444313m));
        o52Var.set(7, msg.getString(6) + '_' + kc.e() + '_' + ((zd2.v0) liveData.a(zd2.v0.class)).s4());
        o52Var.set(6, com.tencent.mm.protobuf.g.b(((zd2.x0) liveData.a(zd2.x0.class)).f444314n));
        o52Var.set(4, Long.valueOf(msg.getLong(5)));
        o52Var.set(5, Integer.valueOf(i16));
        o52Var.set(8, Long.valueOf(ah0.v.Y(((zd2.x0) liveData.a(zd2.x0.class)).f444321u)));
        o52Var.set(9, np2.c.f(this.f338750n));
        o52Var.set(10, ((zd2.x0) liveData.a(zd2.x0.class)).f444321u);
        o52Var.set(12, msg.getString(6));
        ((zd2.v0) liveData.a(zd2.v0.class)).f444212r4.add(o52Var.getString(7));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = o52Var;
        p52 p52Var = new p52();
        p52Var.set(0, new kd());
        lVar.f66575b = p52Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivetopcomment";
        lVar.f66577d = 6295;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveTopComment", "CgiFinderLiveTopComment init " + o52Var.getLong(3) + ',' + np2.c.f(this.f338750n) + ',' + msg.getString(2) + " opType:" + o52Var.getInteger(5), null);
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        p52 resp = (p52) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343949u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
