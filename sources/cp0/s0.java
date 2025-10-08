package cp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import rq0.y8;

/* loaded from: classes6.dex */
public final class s0 implements rr0.j {

    /* renamed from: a, reason: collision with root package name */
    public MJTime f205020a = MJTime.ZeroTime;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f205021b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205022c;

    public s0(i1 i1Var, pq0.a0 a0Var) {
        this.f205021b = i1Var;
        this.f205022c = a0Var;
    }

    @Override // rr0.j
    public void a(boolean z16) {
        i1 i1Var = this.f205021b;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(i1Var.j4().getCurrentScrolledX() / this.f205022c.s(i1Var.j4().getTimelineLayoutType()));
        y8 y8VarG3 = i1Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, true, 0L);
        i1Var.n4(mJTimeFromSeconds);
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new o0(i1Var, mJTimeFromSeconds, null), 3, null);
    }

    @Override // rr0.j
    public void b(boolean z16, boolean z17) {
        double dS;
        pq0.r rVarN = this.f205022c.n();
        if (rVarN == null) {
            return;
        }
        i1 i1Var = this.f205021b;
        if (!z17) {
            kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new p0(i1Var, null), 3, null);
            return;
        }
        MJTime mJTimeH = z16 ? rVarN.h() : rVarN.i().getEndTime().sub(MJTime.fromSeconds(0.1d));
        kotlin.jvm.internal.o.d(mJTimeH);
        i1Var.q4(mJTimeH);
        i1Var.getClass();
        pq0.a0 a0VarK4 = i1Var.k4();
        if (a0VarK4 != null) {
            MJTime mJTimeH2 = z16 ? rVarN.h() : rVarN.i().getEndTime();
            if (z16 || a0VarK4.E(rVarN.f329848b) || rVarN.f329850d) {
                double dS2 = a0VarK4.s(i1Var.j4().getTimelineLayoutType());
                double seconds = mJTimeH2.toSeconds();
                dS = dS2 * seconds;
                i1Var.j4().g(dS);
            } else {
                dS = (a0VarK4.s(i1Var.j4().getTimelineLayoutType()) * mJTimeH2.toSeconds()) - (i1Var.j4().getGapWidth() / 2);
                i1Var.j4().g(dS);
            }
        }
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new q0(i1Var, mJTimeH, this, null), 3, null);
    }

    @Override // rr0.j
    public void c(boolean z16) {
        i1 i1Var = this.f205021b;
        i1Var.E3().U3();
        pq0.a0 a0Var = this.f205022c;
        pq0.r rVarN = a0Var.n();
        pq0.f fVar = rVarN instanceof pq0.f ? (pq0.f) rVarN : null;
        if (fVar != null) {
            pq0.r rVarH4 = i1Var.h4();
            if ((rVarH4 != null ? rVarH4.f329849c : null) == bg.m.Music) {
                a0Var.I(fVar);
            }
        }
        MJTime mJTime = (MJTime) a0Var.f329786p.getValue();
        if (mJTime == null) {
            mJTime = MJTime.ZeroTime;
        }
        this.f205020a = mJTime;
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new r0(i1Var, null), 3, null);
    }

    @Override // rr0.j
    public void d() {
    }

    @Override // rr0.j
    public void e() {
        i1 i1Var = this.f205021b;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(i1Var.j4().getCurrentScrolledX() / this.f205022c.s(i1Var.j4().getTimelineLayoutType()));
        y8 y8VarG3 = i1Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, false, 0L);
        i1Var.n4(mJTimeFromSeconds);
    }

    @Override // rr0.j
    public void f() {
    }

    @Override // rr0.j
    public void g() {
    }

    @Override // rr0.j
    public void h() {
    }

    @Override // rr0.j
    public void i() {
        i1 i1Var = this.f205021b;
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new h1(i1Var, null), 3, null);
        pq0.a0 a0VarK4 = i1Var.k4();
        if (a0VarK4 == null) {
            return;
        }
        pq0.r rVarN = a0VarK4.n();
        pq0.f fVar = rVarN instanceof pq0.f ? (pq0.f) rVarN : null;
        if (fVar == null) {
            return;
        }
        if (fVar.f329849c == bg.m.ImageClip) {
            y8 y8VarG3 = i1Var.G3();
            MJTime ZeroTime = MJTime.ZeroTime;
            kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
            y8VarG3.R3(ZeroTime, false);
            return;
        }
        MJTimeRange mJTimeRangeJ = fVar.j();
        if (mJTimeRangeJ == null) {
            return;
        }
        int iOrdinal = fVar.f329814j.ordinal();
        if (iOrdinal == 1) {
            y8 y8VarG32 = i1Var.G3();
            MJTime startTime = mJTimeRangeJ.getStartTime();
            kotlin.jvm.internal.o.f(startTime, "getStartTime(...)");
            y8VarG32.R3(startTime, false);
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        y8 y8VarG33 = i1Var.G3();
        MJTime endTime = mJTimeRangeJ.getEndTime();
        kotlin.jvm.internal.o.f(endTime, "getEndTime(...)");
        y8VarG33.R3(endTime, false);
    }
}
