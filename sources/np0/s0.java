package np0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import rq0.y8;

/* loaded from: classes6.dex */
public final class s0 implements rr0.j {

    /* renamed from: a, reason: collision with root package name */
    public MJTime f313204a = MJTime.ZeroTime;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j2 f313205b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f313206c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f313207d;

    public s0(j2 j2Var, pq0.a0 a0Var, int i16) {
        this.f313205b = j2Var;
        this.f313206c = a0Var;
        this.f313207d = i16;
    }

    @Override // rr0.j
    public void a(boolean z16) {
        j2 j2Var = this.f313205b;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(j2Var.s4().getCurrentScrolledX() / this.f313206c.s(j2Var.s4().getTimelineLayoutType()));
        y8 y8VarG3 = j2Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, true, 0L);
        j2Var.x4(mJTimeFromSeconds);
        kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new q0(j2Var, mJTimeFromSeconds, null), 3, null);
    }

    @Override // rr0.j
    public void b(boolean z16, boolean z17) {
        double dS;
        pq0.r rVarN = this.f313206c.n();
        if (rVarN != null && z17) {
            MJTime mJTimeH = z16 ? rVarN.h() : rVarN.i().getEndTime().sub(MJTime.fromSeconds(0.1d));
            kotlin.jvm.internal.o.d(mJTimeH);
            j2 j2Var = this.f313205b;
            j2Var.J4(mJTimeH);
            j2Var.getClass();
            pq0.a0 a0VarT4 = j2Var.t4();
            if (a0VarT4 != null) {
                MJTime mJTimeH2 = z16 ? rVarN.h() : rVarN.i().getEndTime();
                if (z16 || a0VarT4.E(rVarN.f329848b) || rVarN.f329850d) {
                    double dS2 = a0VarT4.s(j2Var.s4().getTimelineLayoutType());
                    double seconds = mJTimeH2.toSeconds();
                    dS = dS2 * seconds;
                    j2Var.s4().g(dS);
                } else {
                    dS = (a0VarT4.s(j2Var.s4().getTimelineLayoutType()) * mJTimeH2.toSeconds()) - (j2Var.s4().getGapWidth() / 2);
                    j2Var.s4().g(dS);
                }
            }
            kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new r0(j2Var, mJTimeH, this, null), 3, null);
        }
    }

    @Override // rr0.j
    public void c(boolean z16) {
        this.f313205b.E3().U3();
        MJTime mJTime = (MJTime) this.f313206c.f329786p.getValue();
        if (mJTime == null) {
            mJTime = MJTime.ZeroTime;
        }
        this.f313204a = mJTime;
    }

    @Override // rr0.j
    public void d() {
    }

    @Override // rr0.j
    public void e() {
        j2 j2Var = this.f313205b;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(j2Var.s4().getCurrentScrolledX() / this.f313206c.s(j2Var.s4().getTimelineLayoutType()));
        y8 y8VarG3 = j2Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, false, 0L);
        j2Var.x4(mJTimeFromSeconds);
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
        pq0.r rVarN = this.f313206c.n();
        pq0.f fVar = rVarN instanceof pq0.f ? (pq0.f) rVarN : null;
        if (fVar == null) {
            return;
        }
        j2 j2Var = this.f313205b;
        mq0.h timelineLayoutCalc = j2Var.s4().getTimelineLayoutCalc();
        if (timelineLayoutCalc == null) {
            return;
        }
        int iOrdinal = fVar.f329814j.ordinal();
        MJID mjid = fVar.f329848b;
        int i16 = (iOrdinal == 1 || iOrdinal != 2) ? timelineLayoutCalc.b(mjid, false).left : timelineLayoutCalc.b(mjid, false).right;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds((i16 - this.f313207d) / r0.s(j2Var.s4().getTimelineLayoutType()));
        y8 y8VarG3 = j2Var.G3();
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, false, 8L);
    }
}
