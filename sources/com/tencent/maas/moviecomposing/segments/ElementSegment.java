package com.tencent.maas.moviecomposing.segments;

import android.graphics.PointF;
import bg.e$$g;
import com.tencent.maas.base.MJID;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ContentDescSegment;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import o0.a;

/* loaded from: classes6.dex */
public class ElementSegment extends Segment {

    /* renamed from: c */
    public final MJTime f29964c;

    /* renamed from: d */
    public final MJTime f29965d;

    public ElementSegment(String str, Timeline timeline) {
        super(str, timeline);
        this.f29964c = timeline.f29857c;
        this.f29965d = timeline.f29856b;
    }

    public static PointF E(ElementSegment elementSegment, PointF pointF, Timeline timeline) {
        Vec2 vec2NativeGetLayerNormalizedPosition = elementSegment.nativeGetLayerNormalizedPosition(timeline, elementSegment.f29972a.value());
        return vec2NativeGetLayerNormalizedPosition == null ? pointF : new PointF(vec2NativeGetLayerNormalizedPosition.f29312x, vec2NativeGetLayerNormalizedPosition.f29313y);
    }

    public static PointF F(ElementSegment elementSegment, PointF pointF, Timeline timeline) {
        Vec2 vec2NativeGetLayerPosition = elementSegment.nativeGetLayerPosition(timeline, elementSegment.f29972a.value());
        return vec2NativeGetLayerPosition == null ? pointF : new PointF(vec2NativeGetLayerPosition.f29312x, vec2NativeGetLayerPosition.f29313y);
    }

    public static Boolean G(ElementSegment elementSegment, Timeline timeline) {
        return Boolean.valueOf(elementSegment.nativeGetIsTailExpandable(timeline, elementSegment.f29972a.value()));
    }

    public static Boolean H(ElementSegment elementSegment, MJTime mJTime, Timeline timeline) {
        return Boolean.valueOf(elementSegment.nativeSetStartTimeKeepingDuration(timeline, elementSegment.f29972a.value(), mJTime));
    }

    public static Boolean I(ElementSegment elementSegment, Timeline timeline) {
        return Boolean.valueOf(elementSegment.nativeIsLayerSpatialAdjustable(timeline, elementSegment.f29972a.value()));
    }

    public static Object J(ElementSegment elementSegment, float f16, Timeline timeline) {
        elementSegment.nativeSetLayerRotation(timeline, elementSegment.f29972a.value(), f16);
        return null;
    }

    public static MJTime K(ElementSegment elementSegment, Timeline timeline) {
        MJTime mJTimeNativeGetTotalDurationIncludingExpandable = elementSegment.nativeGetTotalDurationIncludingExpandable(timeline, elementSegment.f29972a.value());
        return mJTimeNativeGetTotalDurationIncludingExpandable == null ? MJTime.ZeroTime : mJTimeNativeGetTotalDurationIncludingExpandable;
    }

    public static PointF L(ElementSegment elementSegment, PointF pointF, Timeline timeline) {
        Vec2 vec2NativeGetLayerScale = elementSegment.nativeGetLayerScale(timeline, elementSegment.f29972a.value());
        return vec2NativeGetLayerScale == null ? pointF : new PointF(vec2NativeGetLayerScale.f29312x, vec2NativeGetLayerScale.f29313y);
    }

    public static Object M(ElementSegment elementSegment, Timeline timeline) {
        elementSegment.nativeEnableBuiltinAnim(timeline, elementSegment.f29972a.value());
        return null;
    }

    public static MJID N(ElementSegment elementSegment, Timeline timeline) {
        return MJID.of(elementSegment.nativeGetContentDescSegmentID(timeline, elementSegment.f29972a.value()));
    }

    public static Object O(ElementSegment elementSegment, PointF pointF, Timeline timeline) {
        elementSegment.nativeSetLayerScale(timeline, elementSegment.f29972a.value(), new Vec2(pointF.x, pointF.y));
        return null;
    }

    public static Object P(ElementSegment elementSegment, Timeline timeline) {
        elementSegment.nativeClearCompoAnim(timeline, elementSegment.f29972a.value());
        return null;
    }

    public static MJTime Q(ElementSegment elementSegment, Timeline timeline) {
        MJTime mJTimeNativeGetTransInDuration = elementSegment.nativeGetTransInDuration(timeline, elementSegment.f29972a.value());
        return mJTimeNativeGetTransInDuration == null ? MJTime.ZeroTime : mJTimeNativeGetTransInDuration;
    }

    public static String R(ElementSegment elementSegment, Timeline timeline) {
        return elementSegment.nativeGetAnimPresetID(timeline, elementSegment.f29972a.value());
    }

    public static Object S(ElementSegment elementSegment, Timeline timeline) {
        elementSegment.nativeDisableBuiltinAnim(timeline, elementSegment.f29972a.value());
        return null;
    }

    public static MJTime T(ElementSegment elementSegment, Timeline timeline) {
        MJTime mJTimeNativeGetMainPartDuration = elementSegment.nativeGetMainPartDuration(timeline, elementSegment.f29972a.value());
        return mJTimeNativeGetMainPartDuration == null ? MJTime.ZeroTime : mJTimeNativeGetMainPartDuration;
    }

    public static Object U(ElementSegment elementSegment, MJTime mJTime, Timeline timeline) {
        elementSegment.getClass();
        MJTime mJTimeMax = MJTime.max(mJTime, (MJTime) elementSegment.u(elementSegment.f29964c, new e$$g(elementSegment)));
        if (mJTimeMax.equalsTo(elementSegment.w())) {
            return null;
        }
        elementSegment.nativeSetDurationByChangingStartTime(timeline, elementSegment.f29972a.value(), mJTimeMax);
        return null;
    }

    public static MJTimeRange V(ElementSegment elementSegment, Timeline timeline) {
        MJTimeRange mJTimeRangeNativeGetMainPartTimeRange = elementSegment.nativeGetMainPartTimeRange(timeline, elementSegment.f29972a.value());
        return mJTimeRangeNativeGetMainPartTimeRange == null ? MJTimeRange.ZeroTimeRange : mJTimeRangeNativeGetMainPartTimeRange;
    }

    public static Object W(ElementSegment elementSegment, MJTime mJTime, Timeline timeline) {
        elementSegment.getClass();
        MJTime mJTimeMax = MJTime.max(mJTime, (MJTime) elementSegment.u(elementSegment.f29964c, new e$$g(elementSegment)));
        if (mJTimeMax.equalsTo(elementSegment.w())) {
            return null;
        }
        elementSegment.nativeSetDurationByChangingEndTime(timeline, elementSegment.f29972a.value(), mJTimeMax);
        return null;
    }

    public static MJTime X(ElementSegment elementSegment, Timeline timeline) {
        MJTime mJTimeNativeGetTailExpandableDuration = elementSegment.nativeGetTailExpandableDuration(timeline, elementSegment.f29972a.value());
        return mJTimeNativeGetTailExpandableDuration == null ? MJTime.ZeroTime : mJTimeNativeGetTailExpandableDuration;
    }

    public static Boolean Y(ElementSegment elementSegment, Timeline timeline) {
        return Boolean.valueOf(elementSegment.nativeHasContentDescSegment(timeline, elementSegment.f29972a.value()));
    }

    public static Object Z(ElementSegment elementSegment, PointF pointF, Timeline timeline) {
        elementSegment.nativeSetLayerPosition(timeline, elementSegment.f29972a.value(), new Vec2(pointF.x, pointF.y));
        return null;
    }

    public static Boolean a0(ElementSegment elementSegment, Timeline timeline) {
        return Boolean.valueOf(elementSegment.nativeIsBuiltinAnimEnabled(timeline, elementSegment.f29972a.value()));
    }

    public static MJTime b0(ElementSegment elementSegment, Timeline timeline) {
        MJTime mJTimeNativeGetTransOutDuration = elementSegment.nativeGetTransOutDuration(timeline, elementSegment.f29972a.value());
        return mJTimeNativeGetTransOutDuration == null ? MJTime.ZeroTime : mJTimeNativeGetTransOutDuration;
    }

    public static Object c0(ElementSegment elementSegment, String str, Timeline timeline) {
        elementSegment.nativeSetAnimPresetID(timeline, elementSegment.f29972a.value(), str);
        return null;
    }

    public static Float d0(ElementSegment elementSegment, Timeline timeline) {
        return Float.valueOf(elementSegment.nativeGetLayerRotation(timeline, elementSegment.f29972a.value()));
    }

    public static Boolean e0(ElementSegment elementSegment, Timeline timeline) {
        return Boolean.valueOf(elementSegment.nativeGetIsHeadExpandable(timeline, elementSegment.f29972a.value()));
    }

    public static MJTime f0(ElementSegment elementSegment, Timeline timeline) {
        MJTime mJTimeNativeGetHeadExpandableDuration = elementSegment.nativeGetHeadExpandableDuration(timeline, elementSegment.f29972a.value());
        return mJTimeNativeGetHeadExpandableDuration == null ? MJTime.ZeroTime : mJTimeNativeGetHeadExpandableDuration;
    }

    private native void nativeClearCompoAnim(Timeline timeline, String str);

    private native void nativeDisableBuiltinAnim(Timeline timeline, String str);

    private native void nativeEnableBuiltinAnim(Timeline timeline, String str);

    private native String nativeGetAnimPresetID(Timeline timeline, String str);

    private native String nativeGetContentDescSegmentID(Timeline timeline, String str);

    private native MJTime nativeGetHeadExpandableDuration(Timeline timeline, String str);

    private native boolean nativeGetIsHeadExpandable(Timeline timeline, String str);

    private native boolean nativeGetIsTailExpandable(Timeline timeline, String str);

    private native Vec2 nativeGetLayerAnchorPoint(Timeline timeline, String str);

    private native Vec2 nativeGetLayerNormalizedPosition(Timeline timeline, String str);

    private native Vec2 nativeGetLayerPosition(Timeline timeline, String str);

    private native float nativeGetLayerRotation(Timeline timeline, String str);

    private native Vec2 nativeGetLayerScale(Timeline timeline, String str);

    private native MJTime nativeGetMainPartDuration(Timeline timeline, String str);

    private native MJTime nativeGetMainPartStartTime(Timeline timeline, String str);

    private native MJTimeRange nativeGetMainPartTimeRange(Timeline timeline, String str);

    private native MJTime nativeGetTailExpandableDuration(Timeline timeline, String str);

    private native MJTime nativeGetTotalDurationIncludingExpandable(Timeline timeline, String str);

    private native MJTime nativeGetTransInDuration(Timeline timeline, String str);

    private native MJTime nativeGetTransOutDuration(Timeline timeline, String str);

    private native boolean nativeHasContentDescSegment(Timeline timeline, String str);

    private native boolean nativeIsBuiltinAnimEnabled(Timeline timeline, String str);

    private native boolean nativeIsLayerSpatialAdjustable(Timeline timeline, String str);

    private native void nativeSetAnimPresetID(Timeline timeline, String str, String str2);

    private native void nativeSetDurationByChangingEndTime(Timeline timeline, String str, MJTime mJTime);

    private native void nativeSetDurationByChangingStartTime(Timeline timeline, String str, MJTime mJTime);

    private native void nativeSetLayerAnchorPoint(Timeline timeline, String str, Vec2 vec2);

    private native void nativeSetLayerNormalizedPosition(Timeline timeline, String str, Vec2 vec2);

    private native void nativeSetLayerPosition(Timeline timeline, String str, Vec2 vec2);

    private native void nativeSetLayerRotation(Timeline timeline, String str, float f16);

    private native void nativeSetLayerScale(Timeline timeline, String str, Vec2 vec2);

    private native boolean nativeSetStartTimeKeepingDuration(Timeline timeline, String str, MJTime mJTime);

    public String g0() {
        return (String) u(null, new a() { // from class: bg.e$$p
            @Override // o0.a
            public final Object apply(Object obj) {
                return ElementSegment.R(this.f15133a, (Timeline) obj);
            }
        });
    }

    public ContentDescSegment h0() {
        return (ContentDescSegment) u(null, new a() { // from class: bg.e$$a
            @Override // o0.a
            public final Object apply(Object obj) {
                Timeline timeline = (Timeline) obj;
                ElementSegment elementSegment = this.f15111a;
                elementSegment.getClass();
                Timeline timelineD = elementSegment.D();
                return (ContentDescSegment) timeline.m(timelineD != null ? ElementSegment.N(elementSegment, timelineD) : null);
            }
        });
    }

    public MJTime i0() {
        return (MJTime) u(MJTime.ZeroTime, new a() { // from class: bg.e$$i
            @Override // o0.a
            public final Object apply(Object obj) {
                return ElementSegment.f0(this.f15123a, (Timeline) obj);
            }
        });
    }

    public boolean j0() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.e$$b
            @Override // o0.a
            public final Object apply(Object obj) {
                return ElementSegment.e0(this.f15112a, (Timeline) obj);
            }
        })).booleanValue();
    }

    public boolean k0() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.e$$n
            @Override // o0.a
            public final Object apply(Object obj) {
                return ElementSegment.G(this.f15130a, (Timeline) obj);
            }
        })).booleanValue();
    }

    public PointF l0() {
        final PointF pointF = new PointF(0.0f, 0.0f);
        return (PointF) u(pointF, new a() { // from class: bg.e$$e
            @Override // o0.a
            public final Object apply(Object obj) {
                return ElementSegment.E(this.f15117a, pointF, (Timeline) obj);
            }
        });
    }

    public PointF m0() {
        final PointF pointF = new PointF(0.0f, 0.0f);
        return (PointF) u(pointF, new a() { // from class: bg.e$$o
            @Override // o0.a
            public final Object apply(Object obj) {
                return ElementSegment.F(this.f15131a, pointF, (Timeline) obj);
            }
        });
    }

    public float n0() {
        return ((Float) u(Float.valueOf(0.0f), new a() { // from class: bg.e$$k
            @Override // o0.a
            public final Object apply(Object obj) {
                return ElementSegment.d0(this.f15126a, (Timeline) obj);
            }
        })).floatValue();
    }

    public PointF o0() {
        final PointF pointF = new PointF(0.0f, 0.0f);
        return (PointF) u(pointF, new a() { // from class: bg.e$$m
            @Override // o0.a
            public final Object apply(Object obj) {
                return ElementSegment.L(this.f15128a, pointF, (Timeline) obj);
            }
        });
    }

    public MJTime p0() {
        return (MJTime) u(MJTime.ZeroTime, new a() { // from class: bg.e$$l
            @Override // o0.a
            public final Object apply(Object obj) {
                return ElementSegment.K(this.f15127a, (Timeline) obj);
            }
        });
    }

    public boolean q0() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.e$$h
            @Override // o0.a
            public final Object apply(Object obj) {
                return ElementSegment.I(this.f15122a, (Timeline) obj);
            }
        })).booleanValue();
    }

    public void r0(final MJTime mJTime) {
        if (mJTime.isNumeric()) {
            u(null, new a() { // from class: bg.e$$c
                @Override // o0.a
                public final Object apply(Object obj) {
                    ElementSegment.W(this.f15113a, mJTime, (Timeline) obj);
                    return null;
                }
            });
        }
    }

    public void s0(final MJTime mJTime) {
        if (mJTime.isNumeric()) {
            u(null, new a() { // from class: bg.e$$f
                @Override // o0.a
                public final Object apply(Object obj) {
                    ElementSegment.U(this.f15119a, mJTime, (Timeline) obj);
                    return null;
                }
            });
        }
    }

    public void t0(final PointF pointF) {
        u(null, new a() { // from class: bg.e$$d
            @Override // o0.a
            public final Object apply(Object obj) {
                ElementSegment.O(this.f15115a, pointF, (Timeline) obj);
                return null;
            }
        });
    }

    public boolean u0(final MJTime mJTime) {
        if (mJTime.isNumeric()) {
            return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.e$$j
                @Override // o0.a
                public final Object apply(Object obj) {
                    return ElementSegment.H(this.f15124a, mJTime, (Timeline) obj);
                }
            })).booleanValue();
        }
        return false;
    }
}
