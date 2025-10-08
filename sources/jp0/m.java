package jp0;

import android.graphics.Rect;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView;
import java.util.EnumSet;
import ph5.z;
import pq0.a0;
import qr0.t;

/* loaded from: classes12.dex */
public final class m implements rr0.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClipTimelineView f281671a;

    public m(ClipTimelineView clipTimelineView) {
        this.f281671a = clipTimelineView;
    }

    @Override // rr0.j
    public void a(boolean z16) {
        rr0.j jVar = this.f281671a.K;
        if (jVar != null) {
            jVar.a(z16);
        }
    }

    @Override // rr0.j
    public void b(boolean z16, boolean z17) {
        a0 timelineVM;
        pq0.o oVarO;
        int i16 = ClipTimelineView.L;
        ClipTimelineView clipTimelineView = this.f281671a;
        mq0.h timelineLayoutCalc = clipTimelineView.getTimelineLayoutCalc();
        if (timelineLayoutCalc != null && (timelineVM = clipTimelineView.getTimelineVM()) != null && (oVarO = timelineVM.o()) != null) {
            MJTimeRange mJTimeRangeQ = timelineVM.q();
            Segment segment = oVarO.f329847a;
            MJTimeRange mJTimeRangeV = segment.v();
            kotlin.jvm.internal.o.f(mJTimeRangeV, "getAbsoluteTimeRange(...)");
            MJTime startTime = mJTimeRangeV.getStartTime();
            kotlin.jvm.internal.o.f(startTime, "getStartTime(...)");
            MJTime startTime2 = mJTimeRangeQ.getStartTime();
            kotlin.jvm.internal.o.f(startTime2, "getStartTime(...)");
            boolean z18 = true;
            boolean z19 = startTime.smallThan(startTime2) || startTime.equalsTo(startTime2);
            MJTimeRange mJTimeRangeV2 = segment.v();
            kotlin.jvm.internal.o.f(mJTimeRangeV2, "getAbsoluteTimeRange(...)");
            MJTime endTime = mJTimeRangeV2.getEndTime();
            kotlin.jvm.internal.o.f(endTime, "getEndTime(...)");
            MJTime endTime2 = mJTimeRangeQ.getEndTime();
            kotlin.jvm.internal.o.f(endTime2, "getEndTime(...)");
            if (!endTime.bigThan(endTime2) && !endTime.equalsTo(endTime2)) {
                z18 = false;
            }
            if (!z19 || !z18) {
                MusicSegment musicSegment = oVarO.f329834q;
                musicSegment.getClass();
                Timeline timelineD = musicSegment.D();
                if (timelineD != null) {
                    MusicSegment.M1(musicSegment, false, timelineD);
                }
                musicSegment.getClass();
                Timeline timelineD2 = musicSegment.D();
                if (timelineD2 != null) {
                    MusicSegment.z1(musicSegment, false, timelineD2);
                }
            }
            timelineVM.g();
            timelineLayoutCalc.a();
        }
        clipTimelineView.o();
        rr0.j jVar = clipTimelineView.K;
        if (jVar != null) {
            jVar.b(z16, z17);
        }
    }

    @Override // rr0.j
    public void c(boolean z16) {
        pq0.r rVarN;
        mq0.h timelineLayoutCalc;
        ClipTimelineView clipTimelineView = this.f281671a;
        rr0.j jVar = clipTimelineView.K;
        if (jVar != null) {
            jVar.c(z16);
        }
        a0 timelineVM = clipTimelineView.getTimelineVM();
        if (timelineVM == null || (rVarN = timelineVM.n()) == null || (timelineLayoutCalc = clipTimelineView.getTimelineLayoutCalc()) == null) {
            return;
        }
        Rect rectB = timelineLayoutCalc.b(rVarN.f329848b, false);
        if (z.E(new bg.m[]{bg.m.ImageClip, bg.m.VideoClip, bg.m.MovieClip}, rVarN.f329849c)) {
            a0 timelineVM2 = clipTimelineView.getTimelineVM();
            pq0.r rVarN2 = timelineVM2 != null ? timelineVM2.n() : null;
            pq0.f fVar = rVarN2 instanceof pq0.f ? (pq0.f) rVarN2 : null;
            if (fVar != null) {
                if (z16) {
                    mq0.h timelineLayoutCalc2 = clipTimelineView.getTimelineLayoutCalc();
                    if (timelineLayoutCalc2 != null) {
                        MJID segmentID = fVar.f329848b;
                        kotlin.jvm.internal.o.g(segmentID, "segmentID");
                        timelineLayoutCalc2.f306230l = timelineLayoutCalc2.b(segmentID, false).width();
                    }
                } else {
                    mq0.h timelineLayoutCalc3 = clipTimelineView.getTimelineLayoutCalc();
                    if (timelineLayoutCalc3 != null) {
                        timelineLayoutCalc3.f306229k = 0;
                        timelineLayoutCalc3.f306230l = 0;
                    }
                }
            }
            x3.d dVarA = x3.d.a(clipTimelineView.getInitTimelineInsets().f419668a + rectB.width(), clipTimelineView.getInitTimelineInsets().f419669b, clipTimelineView.getInitTimelineInsets().f419670c + rectB.width(), clipTimelineView.getInitTimelineInsets().f419671d);
            int iWidth = rectB.width();
            mq0.h timelineLayoutCalc4 = clipTimelineView.getTimelineLayoutCalc();
            if (timelineLayoutCalc4 != null) {
                mq0.f fVar2 = timelineLayoutCalc4.f306222d;
                fVar2.getClass();
                fVar2.f306211r = dVarA;
                fVar2.f306210q = true;
                fVar2.f306212s.markSequenceMapperDirty();
                fVar2.b();
            }
            qr0.q insetsItemDecoration = clipTimelineView.getInsetsItemDecoration();
            if (insetsItemDecoration != null) {
                clipTimelineView.getRecyclerView().R0(insetsItemDecoration);
            }
            qr0.q qVar = new qr0.q(dVarA);
            clipTimelineView.getRecyclerView().N(qVar);
            clipTimelineView.setInsetsItemDecoration(qVar);
            mq0.j uiStyle = clipTimelineView.getUiStyle();
            uiStyle.getClass();
            uiStyle.f306240a = dVarA;
            a0 timelineVM3 = clipTimelineView.getTimelineVM();
            if (timelineVM3 != null) {
                EnumSet enumSetOf = EnumSet.of(nq0.d.f313321f);
                kotlin.jvm.internal.o.f(enumSetOf, "of(...)");
                timelineVM3.J(enumSetOf, null);
            }
            t scrollHelper = clipTimelineView.getScrollHelper();
            if (scrollHelper != null) {
                scrollHelper.d(clipTimelineView.getScrolledX() + iWidth, false);
            }
            clipTimelineView.j();
            clipTimelineView.getRecyclerView().C0();
        }
    }

    @Override // rr0.j
    public void d() {
    }

    @Override // rr0.j
    public void e() {
        rr0.j jVar = this.f281671a.K;
        if (jVar != null) {
            jVar.e();
        }
    }

    @Override // rr0.j
    public void f() {
    }

    @Override // rr0.j
    public void g() {
        rr0.j jVar = this.f281671a.K;
        if (jVar != null) {
            jVar.g();
        }
    }

    @Override // rr0.j
    public void h() {
    }

    @Override // rr0.j
    public void i() {
        rr0.j jVar = this.f281671a.K;
        if (jVar != null) {
            jVar.i();
        }
    }
}
