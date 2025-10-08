package bi1;

import b94.l3;
import b94.n3;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import f74.j4;
import f74.k8;
import gf5.ad0;
import gf5.cb0;
import gf5.kb0;
import gf5.vc0;
import gf5.yc0;
import pa0.f3;
import pa0.m4;
import vj.aa;
import vj.ba;
import vj.i9;
import vj.k9;
import vj.ka;
import vj.t8;
import vj.u8;

/* loaded from: classes9.dex */
public final class g extends zh1.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f16261a;

    public g(a0 a0Var) {
        this.f16261a = a0Var;
    }

    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        a0 a0Var = this.f16261a;
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "FloatBallAudioPanelView onDeleteClick %s", a0Var.f16239s);
        ba baVar = ba.f382964e;
        wt.a0.r0(a0Var, 1, null, 2, null);
        a0.g2(a0Var, aa.f382944g);
    }

    @Override // zh1.d0, zh1.c0
    public void K0(BallInfo ballInfo) {
        a0 a0Var = this.f16261a;
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "FloatBallAudioPanelView onPlayClick %s", a0Var.f16239s);
        gi1.b bVar = a0Var.f16239s;
        if (bVar != null) {
            if (((k8) a0Var.j2()).Pa()) {
                a0Var.F = ka.f383154i;
                ((k8) a0Var.j2()).lb();
                l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
                if (l3VarIa != null) {
                    kb0 kb0VarHb = ((k8) ((i9) bv4.n0.c(i9.class))).Hb();
                    if (kb0VarHb == null) {
                        kb0VarHb = new kb0();
                    }
                    ((n3) l3VarIa).o0(kb0VarHb, vc0.TingScene_Minimization, 0, e.f16253d);
                }
                a0.g2(a0Var, aa.f382943f);
            } else if (((k8) a0Var.j2()).Sa()) {
                a0Var.F = ka.f383152g;
                ((k8) a0Var.j2()).Mb();
                c();
                a0.g2(a0Var, aa.f382945h);
            } else {
                x74.e eVar = new x74.e(null, 0, ((k8) a0Var.j2()).ya(), false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
                x74.l.r(eVar, false, null, null, 12, null);
                a0Var.F = ka.f383152g;
                if (((k8) a0Var.j2()).Hb() == null) {
                    ad0 ad0VarYa = ((m4) ((k9) bv4.n0.c(k9.class))).ya(bVar);
                    if (ad0VarYa != null) {
                        boolean[] zArr = ad0VarYa.f238292n;
                        if (zArr[3] || zArr[1]) {
                            ((k8) a0Var.j2()).Db(ad0VarYa, eVar);
                        }
                    }
                    m2.e("MicroMsg.AudioPanelFloatBallHelper", "tingTaskSnapshot do not has PlayingItem and TapeItem", null);
                    return;
                }
                ((k8) a0Var.j2()).c();
                c();
                a0.g2(a0Var, aa.f382945h);
            }
            a0Var.t2(a0Var.F, null);
        }
    }

    @Override // zh1.d0, zh1.c0
    public void a(BallInfo ballInfo) {
        bv4.m mVarC = bv4.n0.c(i9.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        i9.s8((i9) mVarC, null, 1, null);
    }

    public final void c() {
        l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
        if (l3VarIa != null) {
            kb0 kb0VarHb = ((k8) ((i9) bv4.n0.c(i9.class))).Hb();
            if (kb0VarHb == null) {
                kb0VarHb = new kb0();
            }
            ((n3) l3VarIa).o0(kb0VarHb, vc0.TingScene_Minimization, 0, f.f16255d);
        }
    }

    @Override // zh1.d0, zh1.c0
    public void k(BallInfo ballInfo, int i16, int i17, int i18, int i19) {
        yc0 yc0VarC;
        cb0 cb0VarB;
        StringBuilder sb6 = new StringBuilder("onFloatBallCollapseStateChanged ballInfo.type: ");
        sb6.append(ballInfo != null ? Integer.valueOf(ballInfo.f87634d) : null);
        sb6.append(", oldCollapseState: ");
        sb6.append(i16);
        sb6.append(", newCollapseState: ");
        sb6.append(i17);
        sb6.append(", collapseReason: ");
        sb6.append(i18);
        sb6.append(", expandReason: ");
        sb6.append(i19);
        m2.j("MicroMsg.AudioPanelFloatBallHelper", sb6.toString(), null);
        do5.j jVarNa = ((k8) ((i9) bv4.n0.c(i9.class))).Na();
        ad0 ad0VarJ0 = jVarNa != null ? ((do5.k) jVarNa).j0() : null;
        t8 t8Var = (t8) bv4.n0.c(t8.class);
        a0 a0Var = this.f16261a;
        ((f3) t8Var).fa(((k8) a0Var.j2()).ya(), a0Var.F.f383156d, i17, i18, i19, ad0VarJ0 != null ? ad0VarJ0.b() : null, (ad0VarJ0 == null || (yc0VarC = ad0VarJ0.c()) == null || (cb0VarB = yc0VarC.b()) == null) ? null : cb0VarB.b());
        if (!zh1.j.a(i17)) {
            if ((i17 == 0) || zh1.j.b(i17)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                a0Var.E.c(zh1.y.f444807h, Long.valueOf(jCurrentTimeMillis));
                a0Var.E.c(zh1.y.f444809m, Long.valueOf(jCurrentTimeMillis));
                a0Var.E.c(zh1.y.f444804e, Long.valueOf(jCurrentTimeMillis));
                return;
            }
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (i18 == 2 || i18 == 3) {
            a0Var.E.c(zh1.y.f444805f, Long.valueOf(jCurrentTimeMillis2));
            a0Var.E.c(zh1.y.f444809m, Long.valueOf(jCurrentTimeMillis2));
            a0Var.E.c(zh1.y.f444806g, Long.valueOf(jCurrentTimeMillis2));
        } else {
            if (i18 == 1) {
                a0Var.E.c(zh1.y.f444805f, Long.valueOf(jCurrentTimeMillis2));
                a0Var.E.c(zh1.y.f444807h, Long.valueOf(jCurrentTimeMillis2));
                a0Var.E.c(zh1.y.f444808i, Long.valueOf(jCurrentTimeMillis2));
            }
        }
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
        a0 a0Var = this.f16261a;
        if (((Boolean) ((oh5.n) a0Var.D).getValue()).booleanValue()) {
            gi1.b bVar = a0Var.f16239s;
            if (bVar != null) {
                ((j4) ((u8) bv4.n0.c(u8.class))).aa(bVar, false, a0Var.C);
            }
            a0.g2(a0Var, aa.f382942e);
        }
    }

    @Override // zh1.d0, zh1.c0
    public void v0(BallInfo ballInfo, BallInfo ballInfo2) {
        BallReportInfo ballReportInfo;
        Object[] objArr = new Object[1];
        Integer numValueOf = null;
        objArr[0] = ballInfo != null ? Integer.valueOf(ballInfo.f87634d) : null;
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "onFloatBallInfoReplaced type: %s", objArr);
        if (ballInfo != null && ballInfo.f87634d == 36) {
            ba baVar = ba.f382964e;
            if (ballInfo2 != null && (ballReportInfo = ballInfo2.M) != null) {
                numValueOf = Integer.valueOf(ballReportInfo.f87673f);
            }
            this.f16261a.n2(4, numValueOf);
        }
    }
}
