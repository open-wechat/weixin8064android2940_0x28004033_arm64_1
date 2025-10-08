package pq0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import com.tencent.maas.moviecomposing.segments.WhenWhereSegment;

/* loaded from: classes6.dex */
public final class k0 extends f {

    /* renamed from: p, reason: collision with root package name */
    public final WhenWhereSegment f329825p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(WhenWhereSegment whenWhereSegment) {
        super(whenWhereSegment);
        kotlin.jvm.internal.o.g(whenWhereSegment, "whenWhereSegment");
        this.f329825p = whenWhereSegment;
    }

    public final boolean x(GeographicInfo geographicInfo) {
        kotlin.jvm.internal.o.g(geographicInfo, "geographicInfo");
        WhenWhereSegment whenWhereSegment = this.f329825p;
        whenWhereSegment.getClass();
        Boolean boolB0 = Boolean.FALSE;
        Timeline timelineD = whenWhereSegment.D();
        if (timelineD != null) {
            boolB0 = WhenWhereSegment.B0(whenWhereSegment, geographicInfo, timelineD);
        }
        return boolB0.booleanValue();
    }

    public final boolean y(long j16) {
        WhenWhereSegment whenWhereSegment = this.f329825p;
        whenWhereSegment.getClass();
        Boolean boolD0 = Boolean.FALSE;
        Timeline timelineD = whenWhereSegment.D();
        if (timelineD != null) {
            boolD0 = WhenWhereSegment.D0(whenWhereSegment, j16, timelineD);
        }
        return boolD0.booleanValue();
    }
}
