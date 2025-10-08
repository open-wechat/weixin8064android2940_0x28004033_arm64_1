package com.tencent.maas.moviecomposing.segments;

import bg.d;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.e;
import com.tencent.maas.moviecomposing.segments.WhenWhereSegment;
import o0.a;

/* loaded from: classes6.dex */
public class WhenWhereSegment extends ElementSegment implements d {
    public static Long A0(WhenWhereSegment whenWhereSegment, Timeline timeline) {
        return Long.valueOf(whenWhereSegment.nativeGetTimeStamp(timeline, whenWhereSegment.f29972a.value()));
    }

    public static Boolean B0(WhenWhereSegment whenWhereSegment, GeographicInfo geographicInfo, Timeline timeline) {
        return Boolean.valueOf(whenWhereSegment.nativeUpdateLocation(timeline, whenWhereSegment.f29972a.value(), geographicInfo));
    }

    public static GeographicInfo C0(WhenWhereSegment whenWhereSegment, Timeline timeline) {
        return whenWhereSegment.nativeGetGeographicInfo(timeline, whenWhereSegment.f29972a.value());
    }

    public static Boolean D0(WhenWhereSegment whenWhereSegment, long j16, Timeline timeline) {
        return Boolean.valueOf(whenWhereSegment.nativeUpdateTimestamp(timeline, whenWhereSegment.f29972a.value(), j16));
    }

    public static Boolean E0(WhenWhereSegment whenWhereSegment, String str, Timeline timeline) {
        return Boolean.valueOf(whenWhereSegment.nativeUpdateStyle(timeline, whenWhereSegment.f29972a.value(), str));
    }

    public static e F0(WhenWhereSegment whenWhereSegment, Timeline timeline) {
        int iNativeGetDateTimeDisplayOptions = whenWhereSegment.nativeGetDateTimeDisplayOptions(timeline, whenWhereSegment.f29972a.value());
        return new e((iNativeGetDateTimeDisplayOptions & 1) != 0, (iNativeGetDateTimeDisplayOptions & 2) != 0, (iNativeGetDateTimeDisplayOptions & 4) != 0, (iNativeGetDateTimeDisplayOptions & 8) != 0, (iNativeGetDateTimeDisplayOptions & 16) != 0, (iNativeGetDateTimeDisplayOptions & 32) != 0);
    }

    public static String G0(WhenWhereSegment whenWhereSegment, Timeline timeline) {
        String strNativeGetMaterialID = whenWhereSegment.nativeGetMaterialID(timeline, whenWhereSegment.f29972a.value());
        return strNativeGetMaterialID == null ? "" : strNativeGetMaterialID;
    }

    private native void nativeEnterEditingState(Timeline timeline, String str);

    private native int nativeGetDateTimeDisplayOptions(Timeline timeline, String str);

    private native GeographicInfo nativeGetGeographicInfo(Timeline timeline, String str);

    private native String nativeGetMaterialID(Timeline timeline, String str);

    private native long nativeGetTimeStamp(Timeline timeline, String str);

    private native boolean nativeIsDisplayingDateTime(Timeline timeline, String str);

    private native boolean nativeIsDisplayingLocation(Timeline timeline, String str);

    private native boolean nativeIsEditingState(Timeline timeline, String str);

    private native void nativeLeaveEditingState(Timeline timeline, String str);

    private native boolean nativeUpdateLocation(Timeline timeline, String str, GeographicInfo geographicInfo);

    private native boolean nativeUpdateStyle(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateTimestamp(Timeline timeline, String str, long j16);

    public static Boolean v0(WhenWhereSegment whenWhereSegment, Timeline timeline) {
        return Boolean.valueOf(whenWhereSegment.nativeIsDisplayingDateTime(timeline, whenWhereSegment.f29972a.value()));
    }

    public static Object w0(WhenWhereSegment whenWhereSegment, Timeline timeline) {
        whenWhereSegment.nativeLeaveEditingState(timeline, whenWhereSegment.f29972a.value());
        return null;
    }

    public static Object x0(WhenWhereSegment whenWhereSegment, Timeline timeline) {
        whenWhereSegment.nativeEnterEditingState(timeline, whenWhereSegment.f29972a.value());
        return null;
    }

    public static Boolean y0(WhenWhereSegment whenWhereSegment, Timeline timeline) {
        return Boolean.valueOf(whenWhereSegment.nativeIsEditingState(timeline, whenWhereSegment.f29972a.value()));
    }

    public static Boolean z0(WhenWhereSegment whenWhereSegment, Timeline timeline) {
        return Boolean.valueOf(whenWhereSegment.nativeIsDisplayingLocation(timeline, whenWhereSegment.f29972a.value()));
    }

    public GeographicInfo H0() {
        return (GeographicInfo) u(null, new a() { // from class: bg.q$$d
            @Override // o0.a
            public final Object apply(Object obj) {
                return WhenWhereSegment.C0(this.f15197a, (Timeline) obj);
            }
        });
    }

    public long I0() {
        return ((Long) u(0L, new a() { // from class: bg.q$$c
            @Override // o0.a
            public final Object apply(Object obj) {
                return WhenWhereSegment.A0(this.f15196a, (Timeline) obj);
            }
        })).longValue();
    }

    public boolean J0() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.q$$a
            @Override // o0.a
            public final Object apply(Object obj) {
                return WhenWhereSegment.v0(this.f15194a, (Timeline) obj);
            }
        })).booleanValue();
    }

    @Override // bg.d
    public void a() {
        u(null, new a() { // from class: bg.q$$f
            @Override // o0.a
            public final Object apply(Object obj) {
                WhenWhereSegment.x0(this.f15199a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.d
    public void j() {
        u(null, new a() { // from class: bg.q$$e
            @Override // o0.a
            public final Object apply(Object obj) {
                WhenWhereSegment.w0(this.f15198a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.d
    public boolean l() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.q$$b
            @Override // o0.a
            public final Object apply(Object obj) {
                return WhenWhereSegment.y0(this.f15195a, (Timeline) obj);
            }
        })).booleanValue();
    }
}
