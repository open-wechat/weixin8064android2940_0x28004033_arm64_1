package pq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ElementSegment;

/* loaded from: classes6.dex */
public abstract class c extends f {

    /* renamed from: p, reason: collision with root package name */
    public final ClipSegment f329799p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ClipSegment clipSegment) {
        super(clipSegment);
        kotlin.jvm.internal.o.g(clipSegment, "clipSegment");
        this.f329799p = clipSegment;
    }

    public final boolean A() {
        ClipSegment clipSegment = this.f329799p;
        clipSegment.getClass();
        Boolean boolD1 = Boolean.FALSE;
        Timeline timelineD = clipSegment.D();
        if (timelineD != null) {
            boolD1 = ClipSegment.d1(clipSegment, timelineD);
        }
        return boolD1.booleanValue();
    }

    public final void B(float f16) {
        float f17 = f16 * 2.0f;
        ClipSegment clipSegment = this.f329799p;
        clipSegment.getClass();
        Timeline timelineD = clipSegment.D();
        if (timelineD != null) {
            ClipSegment.m1(clipSegment, f17, timelineD);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean C(double r8) {
        /*
            r7 = this;
            com.tencent.maas.moviecomposing.segments.ClipSegment r0 = r7.f329799p
            com.tencent.maas.moviecomposing.Timeline r1 = r0.D()
            r2 = 0
            if (r1 == 0) goto L77
            com.tencent.maas.model.time.MJTime r1 = r1.f29857c
            if (r1 != 0) goto Le
            goto L77
        Le:
            bg.m r3 = r0.C()
            bg.m r4 = bg.m.ImageClip
            if (r3 != r4) goto L28
            com.tencent.maas.model.time.MJTimeRange r3 = r7.y()
            com.tencent.maas.model.time.MJTime r3 = r3.getDuration()
            double r3 = r3.toSeconds()
            double r3 = r3 / r8
            com.tencent.maas.model.time.MJTime r3 = com.tencent.maas.model.time.MJTime.fromSeconds(r3)
            goto L39
        L28:
            com.tencent.maas.model.time.MJTimeRange r3 = r0.x1()
            com.tencent.maas.model.time.MJTime r3 = r3.getDuration()
            double r3 = r3.toSeconds()
            double r3 = r3 / r8
            com.tencent.maas.model.time.MJTime r3 = com.tencent.maas.model.time.MJTime.fromSeconds(r3)
        L39:
            r0.getClass()
            com.tencent.maas.model.time.MJTime r4 = com.tencent.maas.model.time.MJTime.ZeroTime
            com.tencent.maas.moviecomposing.Timeline r5 = r0.D()
            if (r5 == 0) goto L49
            com.tencent.maas.model.time.MJTime r5 = com.tencent.maas.moviecomposing.segments.ElementSegment.Q(r0, r5)
            goto L4a
        L49:
            r5 = r4
        L4a:
            java.lang.String r6 = "getTransInDuration(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            com.tencent.maas.model.time.MJTime r3 = r3.sub(r5)
            r0.getClass()
            com.tencent.maas.moviecomposing.Timeline r5 = r0.D()
            if (r5 == 0) goto L60
            com.tencent.maas.model.time.MJTime r4 = com.tencent.maas.moviecomposing.segments.ElementSegment.b0(r0, r5)
        L60:
            java.lang.String r5 = "getTransOutDuration(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            com.tencent.maas.model.time.MJTime r3 = r3.sub(r4)
            boolean r4 = r3.bigThan(r1)
            if (r4 != 0) goto L75
            boolean r1 = r3.equalsTo(r1)
            if (r1 == 0) goto L77
        L75:
            r1 = 1
            goto L78
        L77:
            r1 = r2
        L78:
            if (r1 != 0) goto L7b
            return r2
        L7b:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            com.tencent.maas.moviecomposing.Timeline r2 = r0.D()
            if (r2 == 0) goto L87
            java.lang.Boolean r1 = com.tencent.maas.moviecomposing.segments.ClipSegment.D0(r0, r8, r2)
        L87:
            boolean r8 = r1.booleanValue()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.c.C(double):boolean");
    }

    public final long x() {
        ClipSegment clipSegment = this.f329799p;
        clipSegment.getClass();
        MJTime mJTimeM0 = MJTime.InvalidTime;
        Timeline timelineD = clipSegment.D();
        MJTime mJTimeG1 = timelineD != null ? ClipSegment.g1(clipSegment, timelineD) : mJTimeM0;
        kotlin.jvm.internal.o.f(mJTimeG1, "getCreationTime(...)");
        if (!mJTimeG1.isValid()) {
            clipSegment.getClass();
            Timeline timelineD2 = clipSegment.D();
            if (timelineD2 != null) {
                mJTimeM0 = ClipSegment.M0(clipSegment, timelineD2);
            }
            kotlin.jvm.internal.o.f(mJTimeM0, "getModificationTime(...)");
            mJTimeG1 = mJTimeM0;
        }
        return !mJTimeG1.isValid() ? System.currentTimeMillis() : (long) mJTimeG1.toMilliseconds();
    }

    public final MJTimeRange y() {
        MJTime startTime = i().getStartTime();
        ClipSegment clipSegment = this.f329799p;
        clipSegment.getClass();
        MJTime mJTimeB0 = MJTime.ZeroTime;
        Timeline timelineD = clipSegment.D();
        MJTime mJTimeQ = timelineD != null ? ElementSegment.Q(clipSegment, timelineD) : mJTimeB0;
        kotlin.jvm.internal.o.f(mJTimeQ, "getTransInDuration(...)");
        MJTime mJTimeSub = startTime.sub(mJTimeQ);
        MJTime endTime = i().getEndTime();
        clipSegment.getClass();
        Timeline timelineD2 = clipSegment.D();
        if (timelineD2 != null) {
            mJTimeB0 = ElementSegment.b0(clipSegment, timelineD2);
        }
        kotlin.jvm.internal.o.f(mJTimeB0, "getTransOutDuration(...)");
        MJTimeRange mJTimeRangeFromStartEnd = MJTimeRange.fromStartEnd(mJTimeSub, endTime.add(mJTimeB0));
        kotlin.jvm.internal.o.f(mJTimeRangeFromStartEnd, "fromStartEnd(...)");
        return mJTimeRangeFromStartEnd;
    }

    public final float z() {
        ClipSegment clipSegment = this.f329799p;
        clipSegment.getClass();
        Float fValueOf = Float.valueOf(1.0f);
        Timeline timelineD = clipSegment.D();
        if (timelineD != null) {
            fValueOf = ClipSegment.A0(clipSegment, timelineD);
        }
        return fValueOf.floatValue() / 2.0f;
    }
}
