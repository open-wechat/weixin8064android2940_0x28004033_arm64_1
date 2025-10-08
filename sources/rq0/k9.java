package rq0;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k9 extends ao0.p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object O3(k9 k9Var, Segment segment, MJTime mJTime, Continuation continuation) {
        k9Var.getClass();
        if ((segment instanceof bg.d) && !((bg.d) segment).l() && segment.x()) {
            ((bg.d) segment).a();
        }
        y8 y8VarG3 = k9Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        Object objT3 = y8.T3(y8VarG3, null, mJTime, false, continuation, 5, null);
        return objT3 == uh5.a.f373049d ? objT3 : oh5.f0.f319900a;
    }

    public static void V3(k9 k9Var, kq0.d dVar, MJTime previewTime, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            dVar = null;
        }
        if ((i16 & 2) != 0) {
            previewTime = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(previewTime, "InvalidTime");
        }
        k9Var.getClass();
        kotlin.jvm.internal.o.g(previewTime, "previewTime");
        kotlinx.coroutines.l.d(k9Var.getMainScope(), null, null, new i9(dVar, k9Var, previewTime, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object W3(rq0.k9 r7, boolean r8, kotlin.coroutines.Continuation r9, int r10, java.lang.Object r11) {
        /*
            r11 = 1
            r10 = r10 & r11
            if (r10 == 0) goto L5
            r8 = r11
        L5:
            rq0.pb r10 = r7.L3()
            com.tencent.maas.moviecomposing.segments.MovieTitleSegment r10 = r10.e4()
            oh5.f0 r11 = oh5.f0.f319900a
            if (r10 != 0) goto L12
            goto L3f
        L12:
            boolean r10 = r7.U3(r10)
            if (r10 == 0) goto L39
            if (r8 != 0) goto L1b
            goto L39
        L1b:
            rq0.y8 r0 = r7.G3()
            java.lang.String r7 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r0, r7)
            r1 = 0
            com.tencent.maas.model.time.MJTime r2 = com.tencent.maas.model.time.MJTime.InvalidTime
            java.lang.String r7 = "InvalidTime"
            kotlin.jvm.internal.o.f(r2, r7)
            r3 = 0
            r5 = 5
            r6 = 0
            r4 = r9
            java.lang.Object r7 = rq0.y8.T3(r0, r1, r2, r3, r4, r5, r6)
            uh5.a r8 = uh5.a.f373049d
            if (r7 != r8) goto L39
            goto L3a
        L39:
            r7 = r11
        L3a:
            uh5.a r8 = uh5.a.f373049d
            if (r7 != r8) goto L3f
            r11 = r7
        L3f:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.k9.W3(rq0.k9, boolean, kotlin.coroutines.Continuation, int, java.lang.Object):java.lang.Object");
    }

    public static boolean X3(k9 k9Var, MJID segmentID, boolean z16, boolean z17, int i16, Object obj) {
        boolean z18 = (i16 & 2) != 0 ? true : z16;
        boolean z19 = (i16 & 4) != 0 ? false : z17;
        k9Var.getClass();
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.a0 a0Var = k9Var.L3().f348262w;
        if (a0Var == null) {
            return false;
        }
        boolean zG = a0Var.G(segmentID, true, lq0.e.f299255d);
        kotlinx.coroutines.l.d(k9Var.getMainScope(), null, null, new j9(k9Var, zG, z18, z19, null), 3, null);
        return zG;
    }

    public final void P3(Segment segment, MJTimeRange timeRange, di5.a aVar) {
        kotlin.jvm.internal.o.g(segment, "segment");
        kotlin.jvm.internal.o.g(timeRange, "timeRange");
        kotlinx.coroutines.l.d(getMainScope(), null, null, new f9(this, segment, timeRange, aVar, null), 3, null);
    }

    public final void Q3(Segment segment, di5.a aVar) {
        kotlin.jvm.internal.o.g(segment, "segment");
        kotlinx.coroutines.l.d(getMainScope(), null, null, new g9(this, segment, aVar, null), 3, null);
    }

    public final void R3(MJTime previewTime) {
        kotlin.jvm.internal.o.g(previewTime, "previewTime");
        MovieTitleSegment movieTitleSegmentE4 = L3().e4();
        if (movieTitleSegmentE4 == null) {
            return;
        }
        d05.e.launchUI$default(this, null, null, new h9(this, movieTitleSegmentE4, previewTime, null), 3, null);
    }

    public final MJTime S3() {
        MJTime mJTimeA4 = G3().a4();
        if (mJTimeA4.isValid()) {
            return mJTimeA4;
        }
        MJTime ZeroTime = MJTime.ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        return ZeroTime;
    }

    public final MJTimeRange T3(bg.m segmentType) {
        kotlin.jvm.internal.o.g(segmentType, "segmentType");
        switch (segmentType) {
            case None:
            case Transition:
            case MovieClip:
            case VideoClip:
            case ImageClip:
            case Music:
            case Narration:
            case Caption:
                MJTime mJTime = MJTime.ZeroTime;
                return new MJTimeRange(mJTime, mJTime);
            case MovieTitle:
                double dSa = ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).sa();
                return new MJTimeRange(S3(), !Double.isInfinite(dSa) && !Double.isNaN(dSa) ? MJTime.fromSeconds(((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).sa()) : MJTime.fromSeconds(2.0d));
            case ContentDesc:
            case FancyText:
            case WhenWhere:
            case Emoticon:
                MJTime mJTimeS3 = S3();
                MJTime mJTimeFromSeconds = MJTime.fromSeconds(3.0d);
                MJTime mJTimeC4 = G3().c4();
                if (mJTimeC4.isValid()) {
                    MJTime mJTimeSub = mJTimeC4.sub(S3());
                    if (mJTimeSub.smallThan(mJTimeFromSeconds)) {
                        mJTimeFromSeconds = mJTimeSub;
                    } else {
                        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
                    }
                } else {
                    kotlin.jvm.internal.o.d(mJTimeFromSeconds);
                }
                return new MJTimeRange(mJTimeS3, mJTimeFromSeconds);
            default:
                throw new oh5.j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean U3(Segment segment) {
        if (!(segment instanceof bg.d) || !((bg.d) segment).l() || !segment.x()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("SegmentEditingStateUIC", "leaveEditingState: " + segment.C(), null);
        ((bg.d) segment).j();
        return true;
    }
}
