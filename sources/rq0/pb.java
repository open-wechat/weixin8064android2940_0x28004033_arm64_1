package rq0;

import android.graphics.PointF;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Storyline;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.TimelineOpDesc;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ContentDescSegment;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingCaptionPanelOneScreenTimeS;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingClipPanelOneScreenTimeS;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingNarrationPanelOneScreenTimeS;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class pb extends ao0.p {
    public com.tencent.mm.ui.widget.dialog.c4 A;

    /* renamed from: w */
    public pq0.a0 f348262w;

    /* renamed from: x */
    public final float f348263x;

    /* renamed from: y */
    public final oh5.g f348264y;

    /* renamed from: z */
    public final oh5.g f348265z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f348263x = activity.getResources().getDisplayMetrics().density;
        this.f348264y = oh5.h.a(new ob(this));
        this.f348265z = oh5.h.a(new jb(this));
    }

    public static final void O3(pb pbVar) {
        int i16 = pbVar.getContext().getResources().getDisplayMetrics().widthPixels;
        ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).getClass();
        float fLb = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).lb(new RepairerConfigMovieComposingClipPanelOneScreenTimeS());
        ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).getClass();
        float fLb2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).lb(new RepairerConfigMovieComposingNarrationPanelOneScreenTimeS());
        ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).getClass();
        float f16 = i16;
        float f17 = f16 / fLb;
        float f18 = f16 / fLb2;
        float fLb3 = f16 / ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).lb(new RepairerConfigMovieComposingCaptionPanelOneScreenTimeS());
        pq0.a0 a0Var = pbVar.f348262w;
        if (a0Var != null) {
            a0Var.f329789s.setValue(Float.valueOf(f17));
            a0Var.f329790t.setValue(Float.valueOf(f18));
            a0Var.f329791u.setValue(Float.valueOf(fLb3));
            a0Var.f329792v.setValue(Float.valueOf(fLb3));
        }
    }

    public final void P3(ElementSegment elementSegment) {
        kotlin.jvm.internal.o.g(elementSegment, "elementSegment");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return;
        }
        PointF pointFM0 = elementSegment.m0();
        kotlin.jvm.internal.o.f(pointFM0, "getLayerPosition(...)");
        float fN0 = elementSegment.n0();
        PointF pointFO0 = elementSegment.o0();
        kotlin.jvm.internal.o.f(pointFO0, "getLayerScale(...)");
        bg.m mVarC = elementSegment.C();
        kotlin.jvm.internal.o.f(mVarC, "getSegmentType(...)");
        List list = a0Var.f329777g.f329858f;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((pq0.r) next).f329849c == mVarC) {
                arrayList.add(next);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Segment segment = ((pq0.r) it5.next()).f329847a;
            ElementSegment elementSegment2 = segment instanceof ElementSegment ? (ElementSegment) segment : null;
            if (elementSegment2 != null) {
                Timeline timelineD = elementSegment2.D();
                if (timelineD != null) {
                    ElementSegment.Z(elementSegment2, pointFM0, timelineD);
                }
                Timeline timelineD2 = elementSegment2.D();
                if (timelineD2 != null) {
                    ElementSegment.J(elementSegment2, fN0, timelineD2);
                }
                elementSegment2.t0(pointFO0);
            }
        }
    }

    public final void Q3(pq0.q narrationSegmentVM) {
        kotlin.jvm.internal.o.g(narrationSegmentVM, "narrationSegmentVM");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return;
        }
        NarrationSegment narrationSegment = narrationSegmentVM.f329842q;
        narrationSegment.getClass();
        Timeline timelineD = narrationSegment.D();
        String strC1 = timelineD != null ? NarrationSegment.C1(narrationSegment, timelineD) : "";
        narrationSegment.getClass();
        Timeline timelineD2 = narrationSegment.D();
        String strK1 = timelineD2 != null ? NarrationSegment.K1(narrationSegment, timelineD2) : "";
        narrationSegment.getClass();
        Timeline timelineD3 = narrationSegment.D();
        String strG1 = timelineD3 != null ? NarrationSegment.G1(narrationSegment, timelineD3) : "";
        List list = a0Var.f329777g.f329858f;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((pq0.r) next).f329849c == bg.m.Narration) {
                arrayList.add(next);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            pq0.r rVar = (pq0.r) it5.next();
            pq0.q qVar = rVar instanceof pq0.q ? (pq0.q) rVar : null;
            if (qVar != null) {
                qVar.L(strC1);
                qVar.J(strK1);
                qVar.I(strG1);
            }
        }
    }

    public final Object R3(Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new hb(this, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    public final ClipSegment S3(ClipSegment segment) {
        kotlin.jvm.internal.o.g(segment, "segment");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return null;
        }
        MJTime endTime = segment.B().getEndTime();
        kotlin.jvm.internal.o.d(endTime);
        pq0.c cVarD = pq0.i0.d(a0Var, endTime);
        Segment segment2 = cVarD != null ? cVarD.f329847a : null;
        if (segment2 instanceof ClipSegment) {
            return (ClipSegment) segment2;
        }
        return null;
    }

    public final Segment T3(MJID segmentId) {
        kotlin.jvm.internal.o.g(segmentId, "segmentId");
        Timeline timelineI4 = i4();
        if (timelineI4 != null) {
            return timelineI4.m(segmentId);
        }
        return null;
    }

    public final List U3() {
        Storyline storyline;
        Segment[] segmentArrL;
        Timeline timelineI4 = i4();
        if (timelineI4 == null || (storyline = timelineI4.f29855a) == null || (segmentArrL = storyline.l()) == null) {
            return ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList();
        for (Segment segment : segmentArrL) {
            ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            if (clipSegment != null) {
                arrayList.add(clipSegment);
            }
        }
        return arrayList;
    }

    public final List V3() {
        Storyline storyline;
        Segment[] segmentArrL;
        Timeline timelineI4 = i4();
        if (timelineI4 == null || (storyline = timelineI4.f29855a) == null || (segmentArrL = storyline.l()) == null) {
            return ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList();
        for (Segment segment : segmentArrL) {
            ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            ContentDescSegment contentDescSegmentH0 = clipSegment != null ? clipSegment.h0() : null;
            if (contentDescSegmentH0 != null) {
                arrayList.add(contentDescSegmentH0);
            }
        }
        return arrayList;
    }

    public final pq0.b W3(MJTime time) {
        Object next;
        kotlin.jvm.internal.o.g(time, "time");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return null;
        }
        pq0.v vVar = a0Var.f329777g;
        vVar.getClass();
        Iterator it = ((ArrayList) vVar.f329860h).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((pq0.b) next).f329847a.B().containsTime(time)) {
                break;
            }
        }
        pq0.r rVar = (pq0.r) next;
        if (rVar instanceof pq0.b) {
            return (pq0.b) rVar;
        }
        return null;
    }

    public final pq0.c X3(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return null;
        }
        pq0.r rVarG = a0Var.f329777g.g(segmentID);
        pq0.c cVar = rVarG instanceof pq0.c ? (pq0.c) rVarG : null;
        if (cVar != null) {
            return cVar;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    public final pq0.c Y3(MJTime time) {
        kotlin.jvm.internal.o.g(time, "time");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return null;
        }
        return pq0.i0.d(a0Var, time);
    }

    public final pq0.d a4(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return null;
        }
        pq0.r rVarG = a0Var.f329777g.g(segmentID);
        pq0.d dVar = rVarG instanceof pq0.d ? (pq0.d) rVarG : null;
        if (dVar != null) {
            return dVar;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    public final int b4() {
        pq0.a0 a0Var = this.f348262w;
        if (a0Var != null) {
            return a0Var.f329771a.c();
        }
        return 0;
    }

    public final pq0.h c4(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return null;
        }
        pq0.r rVarG = a0Var.f329777g.g(segmentID);
        pq0.h hVar = rVarG instanceof pq0.h ? (pq0.h) rVarG : null;
        if (hVar != null) {
            return hVar;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    public final int d4() {
        pq0.a0 a0Var = this.f348262w;
        if (a0Var != null) {
            return a0Var.f329771a.d();
        }
        return 0;
    }

    public final MovieTitleSegment e4() {
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null || !k4()) {
            return null;
        }
        Storyline storyline = a0Var.f329772b.f29855a;
        storyline.getClass();
        Timeline timeline = (Timeline) storyline.f29845a.get();
        if (timeline != null) {
            return Storyline.i(storyline, timeline);
        }
        return null;
    }

    public final pq0.l f4(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return null;
        }
        pq0.r rVarG = a0Var.f329777g.g(segmentID);
        pq0.l lVar = rVarG instanceof pq0.l ? (pq0.l) rVarG : null;
        if (lVar != null) {
            return lVar;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    public final pq0.o g4(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return null;
        }
        pq0.r rVarG = a0Var.f329777g.g(segmentID);
        pq0.o oVar = rVarG instanceof pq0.o ? (pq0.o) rVarG : null;
        if (oVar != null) {
            return oVar;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    public final pq0.q h4(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return null;
        }
        return pq0.i0.f(a0Var, segmentID);
    }

    public final Timeline i4() {
        pq0.a0 a0Var = this.f348262w;
        if (a0Var != null) {
            return a0Var.f329772b;
        }
        return null;
    }

    public final pq0.k0 j4(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return null;
        }
        pq0.r rVarG = a0Var.f329777g.g(segmentID);
        pq0.k0 k0Var = rVarG instanceof pq0.k0 ? (pq0.k0) rVarG : null;
        if (k0Var != null) {
            return k0Var;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    public final boolean k4() {
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return false;
        }
        Storyline storyline = a0Var.f329772b.f29855a;
        Boolean boolValueOf = Boolean.FALSE;
        Timeline timeline = (Timeline) storyline.f29845a.get();
        if (timeline != null) {
            boolValueOf = Boolean.valueOf(storyline.nativeHasMovieTitleSegment(timeline));
        }
        return boolValueOf.booleanValue();
    }

    public final void l4(String actionDesc, MJTime mJTime) {
        MJID mjid;
        kotlin.jvm.internal.o.g(actionDesc, "actionDesc");
        pq0.a0 a0Var = this.f348262w;
        if (a0Var == null) {
            return;
        }
        if (mJTime == null && (mJTime = (MJTime) a0Var.f329786p.getValue()) == null) {
            mJTime = MJTime.ZeroTime;
        }
        pq0.r rVarN = a0Var.n();
        a0Var.f329771a.h(new TimelineOpDesc(actionDesc, mJTime, (rVarN == null || (mjid = rVarN.f329848b) == null) ? null : mjid.value()));
        a0Var.S();
    }
}
