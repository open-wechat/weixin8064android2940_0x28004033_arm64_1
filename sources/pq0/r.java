package pq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;

/* loaded from: classes6.dex */
public abstract class r {

    /* renamed from: a */
    public final Segment f329847a;

    /* renamed from: b */
    public final MJID f329848b;

    /* renamed from: c */
    public final bg.m f329849c;

    /* renamed from: d */
    public final boolean f329850d;

    /* renamed from: e */
    public lq0.b f329851e;

    public r(Segment segment) {
        kotlin.jvm.internal.o.g(segment, "segment");
        this.f329847a = segment;
        MJID mjid = segment.f29972a;
        kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
        this.f329848b = mjid;
        bg.m mVarC = segment.C();
        kotlin.jvm.internal.o.f(mVarC, "getSegmentType(...)");
        this.f329849c = mVarC;
        Timeline timelineD = segment.D();
        if (timelineD != null) {
            Segment.o(segment, timelineD);
        }
        this.f329850d = segment.x();
        this.f329851e = lq0.b.f299244d;
    }

    public void d() {
    }

    public void e() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f329847a, ((r) obj).f329847a);
    }

    public MJTime f() {
        MJTime mJTimeW = this.f329847a.w();
        kotlin.jvm.internal.o.f(mJTimeW, "getDuration(...)");
        return mJTimeW;
    }

    public MJTime g() {
        MJTime mJTimeZ = this.f329847a.z();
        kotlin.jvm.internal.o.f(mJTimeZ, "getPresentationDuration(...)");
        return mJTimeZ;
    }

    public MJTime h() {
        MJTime mJTimeA = this.f329847a.A();
        kotlin.jvm.internal.o.f(mJTimeA, "getPresentationStartTime(...)");
        return mJTimeA;
    }

    public int hashCode() {
        return this.f329847a.hashCode();
    }

    public MJTimeRange i() {
        MJTimeRange mJTimeRangeB = this.f329847a.B();
        kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
        return mJTimeRangeB;
    }

    public MJTimeRange j() {
        Segment segment = this.f329847a;
        ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
        if (clipSegment != null) {
            return clipSegment.x1();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean k(com.tencent.maas.model.time.MJTime r7) {
        /*
            r6 = this;
            java.lang.String r0 = "time"
            kotlin.jvm.internal.o.g(r7, r0)
            bg.m r0 = r6.f329849c
            int r0 = r0.ordinal()
            r1 = 0
            switch(r0) {
                case 2: goto L11;
                case 3: goto L11;
                case 4: goto L11;
                case 5: goto L4e;
                case 6: goto L10;
                case 7: goto L4e;
                case 8: goto L4e;
                case 9: goto L4e;
                case 10: goto L4e;
                case 11: goto L11;
                default: goto L10;
            }
        L10:
            goto L4e
        L11:
            com.tencent.maas.moviecomposing.segments.Segment r0 = r6.f329847a
            boolean r2 = r0 instanceof com.tencent.maas.moviecomposing.segments.ElementSegment
            if (r2 == 0) goto L1a
            com.tencent.maas.moviecomposing.segments.ElementSegment r0 = (com.tencent.maas.moviecomposing.segments.ElementSegment) r0
            goto L1b
        L1a:
            r0 = 0
        L1b:
            if (r0 == 0) goto L4e
            com.tencent.maas.model.time.MJTime r2 = r0.A()
            com.tencent.maas.model.time.MJTime r2 = r7.sub(r2)
            com.tencent.maas.model.time.MJTime r3 = r0.f29964c
            int r2 = r2.compare(r3)
            r4 = 1
            if (r2 < 0) goto L4a
            com.tencent.maas.model.time.MJTimeRange r2 = com.tencent.maas.model.time.MJTimeRange.ZeroTimeRange
            com.tencent.maas.moviecomposing.Timeline r5 = r0.D()
            if (r5 == 0) goto L3a
            com.tencent.maas.model.time.MJTimeRange r2 = com.tencent.maas.moviecomposing.segments.ElementSegment.V(r0, r5)
        L3a:
            com.tencent.maas.model.time.MJTime r0 = r2.getEndTime()
            com.tencent.maas.model.time.MJTime r7 = r0.sub(r7)
            int r7 = r7.compare(r3)
            if (r7 < 0) goto L4a
            r7 = r4
            goto L4b
        L4a:
            r7 = r1
        L4b:
            if (r7 != r4) goto L4e
            r1 = r4
        L4e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.r.k(com.tencent.maas.model.time.MJTime):boolean");
    }

    public boolean l() {
        return ao0.i0.a(this.f329847a);
    }

    public boolean m() {
        switch (this.f329849c.ordinal()) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return true;
            case 6:
            default:
                return false;
        }
    }

    public void n(nq0.b mutationEntry) {
        kotlin.jvm.internal.o.g(mutationEntry, "mutationEntry");
        Segment segment = this.f329847a;
        segment.getClass();
        Timeline timelineD = segment.D();
        if (timelineD != null) {
            Segment.o(segment, timelineD);
        }
    }

    public String toString() {
        return "<SegmentViewModel " + this.f329847a + ' ' + this.f329851e.name() + '>';
    }
}
