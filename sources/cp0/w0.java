package cp0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import rq0.y8;

/* loaded from: classes6.dex */
public final class w0 implements rr0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f205084a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205085b;

    public w0(i1 i1Var, pq0.a0 a0Var) {
        this.f205084a = i1Var;
        this.f205085b = a0Var;
    }

    @Override // rr0.h
    public void a(MJID segmentID) {
        pq0.r rVarK;
        MJTimeRange mJTimeRangeY;
        MJTime mJTimeSub;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        i1 i1Var = this.f205084a;
        if (i1Var.G3().e4()) {
            if ((i1Var.j4().recyclerView.getScrollState() != 0) || (rVarK = this.f205085b.K(segmentID)) == null) {
                return;
            }
            bg.m[] mVarArr = {bg.m.MovieClip, bg.m.ImageClip, bg.m.VideoClip, bg.m.Music, bg.m.Transition};
            bg.m mVar = rVarK.f329849c;
            if (ph5.z.E(mVarArr, mVar)) {
                MJTime mJTimeFromSeconds = MJTime.fromSeconds(i1Var.j4().getCurrentScrolledX() / (i1Var.k4() != null ? r1.s(i1Var.j4().getTimelineLayoutType()) : 1.0f));
                kotlin.jvm.internal.o.f(mJTimeFromSeconds, "fromSeconds(...)");
                int iOrdinal = mVar.ordinal();
                if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                    mJTimeRangeY = (rVarK instanceof pq0.c ? (pq0.c) rVarK : null) != null ? ((pq0.c) rVarK).y() : rVarK.i();
                } else {
                    mJTimeRangeY = rVarK.i();
                }
                if (mJTimeFromSeconds.smallThan(mJTimeRangeY.getStartTime())) {
                    mJTimeSub = rVarK.i().getStartTime();
                } else {
                    MJTime endTime = mJTimeRangeY.getEndTime();
                    kotlin.jvm.internal.o.f(endTime, "getEndTime(...)");
                    mJTimeSub = mJTimeFromSeconds.bigThan(endTime) || mJTimeFromSeconds.equalsTo(endTime) ? rVarK.i().getEndTime().sub(new MJTime(1L)) : MJTime.InvalidTime;
                }
                if (mJTimeSub.isValid()) {
                    y8 y8VarG3 = i1Var.G3();
                    kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
                    y8VarG3.h4(mJTimeSub, true, 0L);
                    i1Var.n4(mJTimeSub);
                }
            }
        }
    }

    @Override // rr0.h
    public void b(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        a(segmentID);
    }
}
