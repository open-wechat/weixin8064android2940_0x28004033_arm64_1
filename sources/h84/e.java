package h84;

import b94.a2;
import b94.e2;
import b94.k2;
import b94.z1;
import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import ji1.v;
import pa0.f3;
import vj.aa;
import vj.ba;
import vj.t8;
import zh1.d0;
import zh1.y;

/* loaded from: classes9.dex */
public final class e extends d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f259897a;

    public e(g gVar) {
        this.f259897a = gVar;
    }

    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        g gVar = this.f259897a;
        m2.j(gVar.f259899n, "onFloatBallDeleteButtonClick", null);
        gVar.m2();
        gVar.x2(aa.f382944g);
        gVar.w2(true, ba.f382964e);
    }

    @Override // zh1.d0, zh1.c0
    public void K0(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onFloatBallPlayButtonClick status: ");
        g gVar = this.f259897a;
        q74.b bVar = gVar.f259900o;
        sb6.append(bVar != null ? Integer.valueOf(bVar.f333584c) : null);
        m2.j(gVar.f259899n, sb6.toString(), null);
        gVar.s2();
    }

    @Override // zh1.d0, zh1.c0
    public void a(BallInfo ballInfo) {
        this.f259897a.t2(ballInfo);
    }

    @Override // zh1.d0, zh1.c0
    public void k(BallInfo ballInfo, int i16, int i17, int i18, int i19) {
        z1 z1VarV1;
        BaseObjectDef baseObjectDefG0;
        g gVar = this.f259897a;
        q74.b bVar = gVar.f259900o;
        if (bVar != null) {
            t8 t8Var = (t8) n0.c(t8.class);
            e2 e2VarL2 = gVar.l2();
            int iJ0 = (e2VarL2 == null || (z1VarV1 = ((k2) e2VarL2).v1()) == null || (baseObjectDefG0 = ((a2) z1VarV1).g0()) == null) ? 0 : ((do5.c) baseObjectDefG0).j0();
            int i26 = bVar.f333584c;
            q74.b bVar2 = gVar.f259900o;
            ((f3) t8Var).fa(iJ0, i26, i17, i18, i19, bVar2 != null ? bVar2.f333587f : null, bVar2 != null ? bVar2.f333588g : null);
        }
        boolean zA = zh1.j.a(i17);
        v vVar = gVar.f259906u;
        if (!zA) {
            if ((i17 == 0) || zh1.j.b(i17)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                vVar.c(y.f444807h, Long.valueOf(jCurrentTimeMillis));
                vVar.c(y.f444809m, Long.valueOf(jCurrentTimeMillis));
                vVar.c(y.f444804e, Long.valueOf(jCurrentTimeMillis));
                return;
            }
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (i18 == 2 || i18 == 3) {
            vVar.c(y.f444805f, Long.valueOf(jCurrentTimeMillis2));
            vVar.c(y.f444809m, Long.valueOf(jCurrentTimeMillis2));
            vVar.c(y.f444806g, Long.valueOf(jCurrentTimeMillis2));
        } else {
            if (i18 == 1) {
                vVar.c(y.f444805f, Long.valueOf(jCurrentTimeMillis2));
                vVar.c(y.f444807h, Long.valueOf(jCurrentTimeMillis2));
                vVar.c(y.f444808i, Long.valueOf(jCurrentTimeMillis2));
            }
        }
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
        g gVar = this.f259897a;
        if (gVar.a()) {
            gVar.x2(aa.f382942e);
            gVar.k();
        }
    }

    @Override // zh1.d0, zh1.c0
    public void v0(BallInfo ballInfo, BallInfo ballInfo2) {
        BallReportInfo ballReportInfo;
        g gVar = this.f259897a;
        gVar.getClass();
        Object[] objArr = new Object[1];
        Integer numValueOf = null;
        boolean z16 = false;
        objArr[0] = ballInfo != null ? Integer.valueOf(ballInfo.f87634d) : null;
        m2.j(gVar.f259899n, "onFloatBallInfoReplaced type: %s", objArr);
        if (ballInfo != null && ballInfo.f87634d == gVar.j2()) {
            z16 = true;
        }
        if (z16) {
            if (ballInfo2 != null && (ballReportInfo = ballInfo2.M) != null) {
                numValueOf = Integer.valueOf(ballReportInfo.f87673f);
            }
            gVar.f259905t = numValueOf;
            gVar.w2(true, ba.f382965f);
            gVar.u2(ballInfo, ballInfo2);
        }
    }
}
