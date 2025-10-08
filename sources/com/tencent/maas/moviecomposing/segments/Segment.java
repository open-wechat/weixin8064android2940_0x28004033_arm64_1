package com.tencent.maas.moviecomposing.segments;

import bg.m;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.Segment;
import java.lang.ref.WeakReference;
import o0.a;

/* loaded from: classes6.dex */
public class Segment {

    /* renamed from: a, reason: collision with root package name */
    public final MJID f29972a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f29973b;

    public Segment(String str, Timeline timeline) {
        this.f29972a = MJID.of(str);
        this.f29973b = new WeakReference(timeline);
    }

    public static MJTime m(Segment segment, Timeline timeline) {
        MJTime mJTimeNativeGetDuration = segment.nativeGetDuration(timeline, segment.f29972a.value());
        return mJTimeNativeGetDuration == null ? MJTime.ZeroTime : mJTimeNativeGetDuration;
    }

    private native MJTimeRange nativeGetAbsoluteTimeRange(Timeline timeline, String str);

    private native MJTime nativeGetDuration(Timeline timeline, String str);

    private native int nativeGetLayerID(Timeline timeline, String str);

    private native MJTimeRange nativeGetPresentationTimeRange(Timeline timeline, String str);

    private native String nativeGetSegmentTitle(Timeline timeline, String str);

    private native int nativeGetSegmentType(Timeline timeline, String str);

    private native boolean nativeIsAnchored(Timeline timeline, String str);

    private native boolean nativeIsClipSegment(Timeline timeline, String str);

    private native boolean nativeIsElementSegment(Timeline timeline, String str);

    private native boolean nativeIsTransitionSegment(Timeline timeline, String str);

    private native void nativeSetLayerID(Timeline timeline, String str, int i16);

    private native void nativeSetSegmentTitle(Timeline timeline, String str, String str2);

    public static String o(Segment segment, Timeline timeline) {
        String strNativeGetSegmentTitle = segment.nativeGetSegmentTitle(timeline, segment.f29972a.value());
        return strNativeGetSegmentTitle == null ? "" : strNativeGetSegmentTitle;
    }

    public static MJTimeRange p(Segment segment, Timeline timeline) {
        MJTimeRange mJTimeRangeNativeGetAbsoluteTimeRange = segment.nativeGetAbsoluteTimeRange(timeline, segment.f29972a.value());
        return mJTimeRangeNativeGetAbsoluteTimeRange == null ? MJTimeRange.ZeroTimeRange : mJTimeRangeNativeGetAbsoluteTimeRange;
    }

    public static MJTimeRange r(Segment segment, Timeline timeline) {
        MJTimeRange mJTimeRangeNativeGetPresentationTimeRange = segment.nativeGetPresentationTimeRange(timeline, segment.f29972a.value());
        return mJTimeRangeNativeGetPresentationTimeRange == null ? MJTimeRange.ZeroTimeRange : mJTimeRangeNativeGetPresentationTimeRange;
    }

    public static m s(Segment segment, Timeline timeline) {
        int iNativeGetSegmentType = segment.nativeGetSegmentType(timeline, segment.f29972a.value());
        for (m mVar : m.values()) {
            if (mVar.f15192d == iNativeGetSegmentType) {
                return mVar;
            }
        }
        return m.None;
    }

    public MJTime A() {
        return B().getStartTime();
    }

    public MJTimeRange B() {
        return (MJTimeRange) u(MJTimeRange.ZeroTimeRange, new a() { // from class: bg.j$$b
            @Override // o0.a
            public final Object apply(Object obj) {
                return Segment.r(this.f15172a, (Timeline) obj);
            }
        });
    }

    public m C() {
        return (m) u(m.None, new a() { // from class: bg.j$$d
            @Override // o0.a
            public final Object apply(Object obj) {
                return Segment.s(this.f15174a, (Timeline) obj);
            }
        });
    }

    public Timeline D() {
        return (Timeline) this.f29973b.get();
    }

    public Object u(Object obj, a aVar) {
        Timeline timelineD = D();
        return timelineD != null ? aVar.apply(timelineD) : obj;
    }

    public MJTimeRange v() {
        return (MJTimeRange) u(MJTimeRange.ZeroTimeRange, new a() { // from class: bg.j$$f
            @Override // o0.a
            public final Object apply(Object obj) {
                return Segment.p(this.f15176a, (Timeline) obj);
            }
        });
    }

    public MJTime w() {
        return (MJTime) u(MJTime.ZeroTime, new a() { // from class: bg.j$$a
            @Override // o0.a
            public final Object apply(Object obj) {
                return Segment.m(this.f15171a, (Timeline) obj);
            }
        });
    }

    public boolean x() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.j$$e
            @Override // o0.a
            public final Object apply(Object obj) {
                Segment segment = this.f15175a;
                return Boolean.valueOf(segment.nativeIsAnchored((Timeline) obj, segment.f29972a.value()));
            }
        })).booleanValue();
    }

    public boolean y() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.j$$c
            @Override // o0.a
            public final Object apply(Object obj) {
                Segment segment = this.f15173a;
                return Boolean.valueOf(segment.nativeIsElementSegment((Timeline) obj, segment.f29972a.value()));
            }
        })).booleanValue();
    }

    public MJTime z() {
        return B().getDuration();
    }
}
