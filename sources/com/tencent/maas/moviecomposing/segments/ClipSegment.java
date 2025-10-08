package com.tencent.maas.moviecomposing.segments;

import bg.p;
import com.tencent.maas.base.Rect2;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.model.MJLocation;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.AspectRatio;
import com.tencent.maas.moviecomposing.ComposingDefines$ClipSkimOptions;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.VideoClipWrapper;
import com.tencent.maas.moviecomposing.d;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import o0.a;
import zf.b;

/* loaded from: classes6.dex */
public class ClipSegment extends ElementSegment implements p {
    public static Float A0(ClipSegment clipSegment, Timeline timeline) {
        return Float.valueOf(clipSegment.nativeGetVolume(timeline, clipSegment.f29972a.value()));
    }

    public static Float B0(ClipSegment clipSegment, Timeline timeline) {
        return Float.valueOf(clipSegment.nativeGetFilterIntensity(timeline, clipSegment.f29972a.value()));
    }

    public static Integer C0(ClipSegment clipSegment, Timeline timeline) {
        return Integer.valueOf(clipSegment.nativeGetClipType(timeline, clipSegment.f29972a.value()));
    }

    public static Boolean D0(ClipSegment clipSegment, double d16, Timeline timeline) {
        return Boolean.valueOf(clipSegment.nativeUpdateSpeedRatio(timeline, clipSegment.f29972a.value(), d16));
    }

    public static String E0(ClipSegment clipSegment, Timeline timeline) {
        return clipSegment.nativeGetClipFilePath(timeline, clipSegment.f29972a.value());
    }

    public static Object F0(ClipSegment clipSegment, float f16, Timeline timeline) {
        clipSegment.nativeSetGain(timeline, clipSegment.f29972a.value(), f16);
        return null;
    }

    public static Object G0(ClipSegment clipSegment, float f16, Timeline timeline) {
        clipSegment.nativeSetFilterIntensity(timeline, clipSegment.f29972a.value(), f16);
        return null;
    }

    public static Rect2 H0(ClipSegment clipSegment, Rect2 rect2, Timeline timeline) {
        Rect2 rect2NativeGetContentCropRegion = clipSegment.nativeGetContentCropRegion(timeline, clipSegment.f29972a.value());
        return rect2NativeGetContentCropRegion != null ? rect2NativeGetContentCropRegion : rect2;
    }

    public static Object I0(ClipSegment clipSegment, boolean z16, Timeline timeline) {
        clipSegment.nativeSetIsAudioMuted(timeline, clipSegment.f29972a.value(), z16);
        return null;
    }

    public static Float J0(ClipSegment clipSegment, Timeline timeline) {
        return Float.valueOf(clipSegment.nativeGetSharpness(timeline, clipSegment.f29972a.value()));
    }

    public static Boolean K0(ClipSegment clipSegment, Timeline timeline) {
        return Boolean.valueOf(clipSegment.nativeHasAudio(timeline, clipSegment.f29972a.value()));
    }

    public static Object L0(ClipSegment clipSegment, Timeline timeline) {
        clipSegment.nativeBeginSpeedAdjustmentSession(timeline, clipSegment.f29972a.value());
        return null;
    }

    public static MJTime M0(ClipSegment clipSegment, Timeline timeline) {
        MJTime mJTimeNativeGetModificationTime = clipSegment.nativeGetModificationTime(timeline, clipSegment.f29972a.value());
        return mJTimeNativeGetModificationTime == null ? MJTime.InvalidTime : mJTimeNativeGetModificationTime;
    }

    public static Object N0(ClipSegment clipSegment, float f16, Timeline timeline) {
        clipSegment.nativeSetSharpness(timeline, clipSegment.f29972a.value(), f16);
        return null;
    }

    public static Object O0(ClipSegment clipSegment, float f16, Timeline timeline) {
        clipSegment.nativeSetBrightness(timeline, clipSegment.f29972a.value(), f16);
        return null;
    }

    public static Object P0(ClipSegment clipSegment, b bVar, Timeline timeline) {
        clipSegment.nativeSetContentRotationMode(timeline, clipSegment.f29972a.value(), bVar.f444479d);
        return null;
    }

    public static MJTimeRange Q0(ClipSegment clipSegment, Timeline timeline) {
        MJTimeRange mJTimeRangeNativeGetTimeRangeInMedia = clipSegment.nativeGetTimeRangeInMedia(timeline, clipSegment.f29972a.value());
        return mJTimeRangeNativeGetTimeRangeInMedia == null ? MJTimeRange.InvalidTimeRange : mJTimeRangeNativeGetTimeRangeInMedia;
    }

    public static Object R0(ClipSegment clipSegment, float f16, Timeline timeline) {
        clipSegment.nativeSetContrast(timeline, clipSegment.f29972a.value(), f16);
        return null;
    }

    public static Object S0(ClipSegment clipSegment, float f16, Timeline timeline) {
        clipSegment.nativeSetSaturation(timeline, clipSegment.f29972a.value(), f16);
        return null;
    }

    public static MJTimeRange T0(ClipSegment clipSegment, Timeline timeline) {
        MJTimeRange mJTimeRangeNativeGetBoundingTimeRangeInMedia = clipSegment.nativeGetBoundingTimeRangeInMedia(timeline, clipSegment.f29972a.value());
        return mJTimeRangeNativeGetBoundingTimeRangeInMedia == null ? MJTimeRange.InvalidTimeRange : mJTimeRangeNativeGetBoundingTimeRangeInMedia;
    }

    public static MJLocation U0(ClipSegment clipSegment, Timeline timeline) {
        Vec2 vec2NativeGetLocation = clipSegment.nativeGetLocation(timeline, clipSegment.f29972a.value());
        if (vec2NativeGetLocation == null) {
            return null;
        }
        return new MJLocation(vec2NativeGetLocation.f29312x, vec2NativeGetLocation.f29313y);
    }

    public static Boolean V0(ClipSegment clipSegment, Timeline timeline) {
        return Boolean.valueOf(clipSegment.nativeHasVideo(timeline, clipSegment.f29972a.value()));
    }

    public static Float W0(ClipSegment clipSegment, Timeline timeline) {
        return Float.valueOf(clipSegment.nativeGetSaturation(timeline, clipSegment.f29972a.value()));
    }

    public static VideoClipWrapper X0(ClipSegment clipSegment, ComposingDefines$ClipSkimOptions composingDefines$ClipSkimOptions, Timeline timeline) {
        return clipSegment.nativeGetVideoClipWrapperForSkimming(timeline, clipSegment.f29972a.value(), composingDefines$ClipSkimOptions);
    }

    public static Boolean Y0(ClipSegment clipSegment, Rect2 rect2, Timeline timeline) {
        clipSegment.nativeSetContentCropRegion(timeline, clipSegment.f29972a.value(), rect2);
        return Boolean.TRUE;
    }

    public static Float Z0(ClipSegment clipSegment, Timeline timeline) {
        return Float.valueOf(clipSegment.nativeGetVignette(timeline, clipSegment.f29972a.value()));
    }

    public static b a1(ClipSegment clipSegment, Timeline timeline) {
        int iNativeGetContentRotationMode = clipSegment.nativeGetContentRotationMode(timeline, clipSegment.f29972a.value());
        for (b bVar : b.values()) {
            if (bVar.f444479d == iNativeGetContentRotationMode) {
                return bVar;
            }
        }
        return b.None;
    }

    public static AspectRatio b1(ClipSegment clipSegment, Timeline timeline) {
        return clipSegment.nativeGetAspectRatio(timeline, clipSegment.f29972a.value());
    }

    public static Float c1(ClipSegment clipSegment, Timeline timeline) {
        return Float.valueOf(clipSegment.nativeGetTemperature(timeline, clipSegment.f29972a.value()));
    }

    public static Boolean d1(ClipSegment clipSegment, Timeline timeline) {
        return Boolean.valueOf(clipSegment.nativeGetIsAudioMuted(timeline, clipSegment.f29972a.value()));
    }

    public static MJTime e1(ClipSegment clipSegment, MJTime mJTime, Timeline timeline) {
        return clipSegment.nativeMapToClipTimeFromMediaTime(timeline, clipSegment.f29972a.value(), mJTime);
    }

    public static Float f1(ClipSegment clipSegment, Timeline timeline) {
        return Float.valueOf(clipSegment.nativeGetContrast(timeline, clipSegment.f29972a.value()));
    }

    public static MJTime g1(ClipSegment clipSegment, Timeline timeline) {
        MJTime mJTimeNativeGetCreationTime = clipSegment.nativeGetCreationTime(timeline, clipSegment.f29972a.value());
        return mJTimeNativeGetCreationTime == null ? MJTime.InvalidTime : mJTimeNativeGetCreationTime;
    }

    public static Object h1(ClipSegment clipSegment, d dVar, Timeline timeline) {
        clipSegment.nativeSetContentScaleMode(timeline, clipSegment.f29972a.value(), dVar.f29930d);
        return null;
    }

    public static String i1(ClipSegment clipSegment, Timeline timeline) {
        return clipSegment.nativeGetMediaFilePath(timeline, clipSegment.f29972a.value());
    }

    public static Object j1(ClipSegment clipSegment, float f16, Timeline timeline) {
        clipSegment.nativeSetTemperature(timeline, clipSegment.f29972a.value(), f16);
        return null;
    }

    public static Object k1(ClipSegment clipSegment, String str, Timeline timeline) {
        clipSegment.nativeSetFilterID(timeline, clipSegment.f29972a.value(), str);
        return null;
    }

    public static Object l1(ClipSegment clipSegment, float f16, Timeline timeline) {
        clipSegment.nativeSetVignette(timeline, clipSegment.f29972a.value(), f16);
        return null;
    }

    public static Object m1(ClipSegment clipSegment, float f16, Timeline timeline) {
        clipSegment.nativeSetVolume(timeline, clipSegment.f29972a.value(), f16);
        return null;
    }

    public static Object n1(ClipSegment clipSegment, Timeline timeline) {
        clipSegment.nativeEndSpeedAdjustmentSession(timeline, clipSegment.f29972a.value());
        return null;
    }

    private native void nativeBeginSpeedAdjustmentSession(Timeline timeline, String str);

    private native void nativeClearSpeedAdjustment(Timeline timeline, String str);

    private native void nativeEndSpeedAdjustmentSession(Timeline timeline, String str);

    private native MJTimeRange nativeGetAbsoluteTimeRange(Timeline timeline, String str);

    private native AspectRatio nativeGetAspectRatio(Timeline timeline, String str);

    private native float nativeGetBlur(Timeline timeline, String str);

    private native MJTimeRange nativeGetBoundingTimeRangeInMedia(Timeline timeline, String str);

    private native float nativeGetBrightness(Timeline timeline, String str);

    private native boolean nativeGetCanAdjustVolume(Timeline timeline, String str);

    private native String nativeGetClipFilePath(Timeline timeline, String str);

    private native int nativeGetClipType(Timeline timeline, String str);

    private native Rect2 nativeGetContentCropRegion(Timeline timeline, String str);

    private native int nativeGetContentFlipMode(Timeline timeline, String str);

    private native int nativeGetContentRotationMode(Timeline timeline, String str);

    private native int nativeGetContentScaleMode(Timeline timeline, String str);

    private native float nativeGetContrast(Timeline timeline, String str);

    private native MJTime nativeGetCreationTime(Timeline timeline, String str);

    private native float nativeGetExposure(Timeline timeline, String str);

    private native String nativeGetFilterID(Timeline timeline, String str);

    private native float nativeGetFilterIntensity(Timeline timeline, String str);

    private native String nativeGetFilterOptions(Timeline timeline, String str);

    private native float nativeGetGain(Timeline timeline, String str);

    private native float nativeGetHue(Timeline timeline, String str);

    private native boolean nativeGetIsAudioMuted(Timeline timeline, String str);

    private native boolean nativeGetIsDigiZoomEnabled(Timeline timeline, String str);

    private native boolean nativeGetIsEnabled(Timeline timeline, String str);

    private native int nativeGetLayerBlendingMode(Timeline timeline, String str);

    private native String nativeGetLayerBlendingModeName(Timeline timeline, String str);

    private native float nativeGetLayerOpacity(Timeline timeline, String str);

    private native Vec2 nativeGetLocation(Timeline timeline, String str);

    private native String nativeGetMediaFilePath(Timeline timeline, String str);

    private native String nativeGetMediaFileURL(Timeline timeline, String str);

    private native MJTime nativeGetModificationTime(Timeline timeline, String str);

    private native double nativeGetPhaseSecondInDuration(Timeline timeline, String str);

    private native double nativeGetPhaseSecondOutDuration(Timeline timeline, String str);

    private native float nativeGetSaturation(Timeline timeline, String str);

    private native float nativeGetSharpness(Timeline timeline, String str);

    private native double nativeGetSpeedRatio(Timeline timeline, String str);

    private native float nativeGetTemperature(Timeline timeline, String str);

    private native MJTimeRange nativeGetTimeRangeInMedia(Timeline timeline, String str);

    private native float nativeGetTint(Timeline timeline, String str);

    private native float nativeGetVibrance(Timeline timeline, String str);

    private native VideoClipWrapper nativeGetVideoClipWrapperForSkimming(Timeline timeline, String str, ComposingDefines$ClipSkimOptions composingDefines$ClipSkimOptions);

    private native float nativeGetVignette(Timeline timeline, String str);

    private native float nativeGetVolume(Timeline timeline, String str);

    private native boolean nativeHasAudio(Timeline timeline, String str);

    private native boolean nativeHasAudioWaveform(Timeline timeline, String str);

    private native boolean nativeHasVideo(Timeline timeline, String str);

    private native boolean nativeIsFilterEnabled(Timeline timeline, String str);

    private native boolean nativeIsSynthType(Timeline timeline, String str);

    private native MJTime nativeMapToClipTimeFromMediaTime(Timeline timeline, String str, MJTime mJTime);

    private native MJTime nativeMapToMediaTimeFromClipTime(Timeline timeline, String str, MJTime mJTime);

    private native void nativeSetBlur(Timeline timeline, String str, float f16);

    private native void nativeSetBrightness(Timeline timeline, String str, float f16);

    private native void nativeSetContentCropRegion(Timeline timeline, String str, Rect2 rect2);

    private native void nativeSetContentFlipMode(Timeline timeline, String str, int i16);

    private native void nativeSetContentRotationMode(Timeline timeline, String str, int i16);

    private native void nativeSetContentScaleMode(Timeline timeline, String str, int i16);

    private native void nativeSetContrast(Timeline timeline, String str, float f16);

    private native void nativeSetExposure(Timeline timeline, String str, float f16);

    private native void nativeSetFilterID(Timeline timeline, String str, String str2);

    private native void nativeSetFilterIntensity(Timeline timeline, String str, float f16);

    private native void nativeSetFilterOptions(Timeline timeline, String str, String str2);

    private native void nativeSetGain(Timeline timeline, String str, float f16);

    private native void nativeSetHue(Timeline timeline, String str, float f16);

    private native void nativeSetIsAudioMuted(Timeline timeline, String str, boolean z16);

    private native void nativeSetIsDigiZoomEnabled(Timeline timeline, String str, boolean z16);

    private native void nativeSetIsEnabled(Timeline timeline, String str, boolean z16);

    private native void nativeSetIsFilterEnabled(Timeline timeline, String str, boolean z16);

    private native void nativeSetLayerBlendingMode(Timeline timeline, String str, int i16);

    private native void nativeSetLayerOpacity(Timeline timeline, String str, float f16);

    private native void nativeSetPhaseSecondInDuration(Timeline timeline, String str, double d16);

    private native void nativeSetPhaseSecondOutDuration(Timeline timeline, String str, double d16);

    private native void nativeSetSaturation(Timeline timeline, String str, float f16);

    private native void nativeSetSharpness(Timeline timeline, String str, float f16);

    private native void nativeSetTemperature(Timeline timeline, String str, float f16);

    private native void nativeSetTint(Timeline timeline, String str, float f16);

    private native void nativeSetVibrance(Timeline timeline, String str, float f16);

    private native void nativeSetVignette(Timeline timeline, String str, float f16);

    private native void nativeSetVolume(Timeline timeline, String str, float f16);

    private native boolean nativeUpdateSpeedRatio(Timeline timeline, String str, double d16);

    public static String v0(ClipSegment clipSegment, Timeline timeline) {
        String strNativeGetFilterID = clipSegment.nativeGetFilterID(timeline, clipSegment.f29972a.value());
        return strNativeGetFilterID == null ? "" : strNativeGetFilterID;
    }

    public static MJTimeRange w0(ClipSegment clipSegment, Timeline timeline) {
        MJTimeRange mJTimeRangeNativeGetAbsoluteTimeRange = clipSegment.nativeGetAbsoluteTimeRange(timeline, clipSegment.f29972a.value());
        return mJTimeRangeNativeGetAbsoluteTimeRange == null ? MJTimeRange.ZeroTimeRange : mJTimeRangeNativeGetAbsoluteTimeRange;
    }

    public static Float x0(ClipSegment clipSegment, Timeline timeline) {
        return Float.valueOf(clipSegment.nativeGetBrightness(timeline, clipSegment.f29972a.value()));
    }

    public static Object y0(ClipSegment clipSegment, boolean z16, Timeline timeline) {
        clipSegment.nativeSetIsDigiZoomEnabled(timeline, clipSegment.f29972a.value(), z16);
        return null;
    }

    public static Double z0(ClipSegment clipSegment, Timeline timeline) {
        return Double.valueOf(clipSegment.nativeGetSpeedRatio(timeline, clipSegment.f29972a.value()));
    }

    public AspectRatio o1() {
        return (AspectRatio) u(null, new a() { // from class: bg.b$$g
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.b1(this.f15088a, (Timeline) obj);
            }
        });
    }

    public float p1() {
        return ((Float) u(Float.valueOf(0.0f), new a() { // from class: bg.b$$h
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.x0(this.f15089a, (Timeline) obj);
            }
        })).floatValue();
    }

    public Rect2 q1() {
        final Rect2 rect2 = new Rect2(new Vec2(0.0f, 0.0f), new Vec2(0.0f, 0.0f));
        return (Rect2) u(rect2, new a() { // from class: bg.b$$a
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.H0(this.f15081a, rect2, (Timeline) obj);
            }
        });
    }

    public float r1() {
        return ((Float) u(Float.valueOf(0.0f), new a() { // from class: bg.b$$i
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.f1(this.f15090a, (Timeline) obj);
            }
        })).floatValue();
    }

    public String s1() {
        return (String) u(null, new a() { // from class: bg.b$$j
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.i1(this.f15091a, (Timeline) obj);
            }
        });
    }

    public float t1() {
        return ((Float) u(Float.valueOf(0.0f), new a() { // from class: bg.b$$l
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.W0(this.f15093a, (Timeline) obj);
            }
        })).floatValue();
    }

    public float u1() {
        return ((Float) u(Float.valueOf(0.0f), new a() { // from class: bg.b$$e
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.J0(this.f15086a, (Timeline) obj);
            }
        })).floatValue();
    }

    @Override // com.tencent.maas.moviecomposing.segments.Segment
    public MJTimeRange v() {
        return (MJTimeRange) u(MJTimeRange.ZeroTimeRange, new a() { // from class: bg.b$$k
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.w0(this.f15092a, (Timeline) obj);
            }
        });
    }

    public double v1() {
        return ((Double) u(Double.valueOf(1.0d), new a() { // from class: bg.b$$d
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.z0(this.f15085a, (Timeline) obj);
            }
        })).doubleValue();
    }

    public float w1() {
        return ((Float) u(Float.valueOf(0.0f), new a() { // from class: bg.b$$c
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.c1(this.f15084a, (Timeline) obj);
            }
        })).floatValue();
    }

    public MJTimeRange x1() {
        return (MJTimeRange) u(MJTimeRange.InvalidTimeRange, new a() { // from class: bg.b$$b
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.Q0(this.f15083a, (Timeline) obj);
            }
        });
    }

    public float y1() {
        return ((Float) u(Float.valueOf(0.0f), new a() { // from class: bg.b$$f
            @Override // o0.a
            public final Object apply(Object obj) {
                return ClipSegment.Z0(this.f15087a, (Timeline) obj);
            }
        })).floatValue();
    }
}
