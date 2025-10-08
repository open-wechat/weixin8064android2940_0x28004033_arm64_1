package com.tencent.maas.moviecomposing.segments;

import bg.d;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.CaptionSegment;
import java.util.List;
import o0.a;

/* loaded from: classes6.dex */
public class CaptionSegment extends ElementSegment implements d {
    public static String A0(CaptionSegment captionSegment, Timeline timeline) {
        return captionSegment.nativeGetSecondaryCaptionFontName(timeline, captionSegment.f29972a.value());
    }

    public static String B0(CaptionSegment captionSegment, Timeline timeline) {
        return captionSegment.nativeGetSecondaryCaptionLanguage(timeline, captionSegment.f29972a.value());
    }

    public static Boolean C0(CaptionSegment captionSegment, String str, Timeline timeline) {
        return Boolean.valueOf(captionSegment.nativeUpdateColorStyle(timeline, captionSegment.f29972a.value(), str));
    }

    public static CaptionItem[] D0(CaptionSegment captionSegment, String str, Timeline timeline) {
        Object[] objArrNativeGetCaptionItems = captionSegment.nativeGetCaptionItems(timeline, captionSegment.f29972a.value(), str);
        if (objArrNativeGetCaptionItems == null) {
            return new CaptionItem[0];
        }
        CaptionItem[] captionItemArr = new CaptionItem[objArrNativeGetCaptionItems.length];
        for (int i16 = 0; i16 < objArrNativeGetCaptionItems.length; i16++) {
            captionItemArr[i16] = (CaptionItem) objArrNativeGetCaptionItems[i16];
        }
        return captionItemArr;
    }

    public static Boolean E0(CaptionSegment captionSegment, Timeline timeline) {
        return Boolean.valueOf(captionSegment.nativeIsEditingState(timeline, captionSegment.f29972a.value()));
    }

    public static String F0(CaptionSegment captionSegment, Timeline timeline) {
        return captionSegment.nativeGetMainCaptionLanguage(timeline, captionSegment.f29972a.value());
    }

    public static Boolean G0(CaptionSegment captionSegment, List list, String str, Timeline timeline) {
        return Boolean.valueOf(captionSegment.nativeUpdateCaptionItems(timeline, captionSegment.f29972a.value(), list, str));
    }

    public static Object H0(CaptionSegment captionSegment, String str, Timeline timeline) {
        captionSegment.nativeSetSecondaryCaptionLanguage(timeline, captionSegment.f29972a.value(), str);
        return null;
    }

    public static Boolean I0(CaptionSegment captionSegment, String str, Timeline timeline) {
        return Boolean.valueOf(captionSegment.nativeUpdateAllCaptionsFontName(timeline, captionSegment.f29972a.value(), str));
    }

    public static Object J0(CaptionSegment captionSegment, Timeline timeline) {
        captionSegment.nativeEnterEditingState(timeline, captionSegment.f29972a.value());
        return null;
    }

    public static String K0(CaptionSegment captionSegment, Timeline timeline) {
        String strNativeGetMaterialID = captionSegment.nativeGetMaterialID(timeline, captionSegment.f29972a.value());
        return strNativeGetMaterialID == null ? "" : strNativeGetMaterialID;
    }

    public static String L0(CaptionSegment captionSegment, Timeline timeline) {
        String strNativeGetMainCaptionFontName = captionSegment.nativeGetMainCaptionFontName(timeline, captionSegment.f29972a.value());
        return strNativeGetMainCaptionFontName == null ? "" : strNativeGetMainCaptionFontName;
    }

    public static String M0(CaptionSegment captionSegment, Timeline timeline) {
        String strNativeGetColorStyleID = captionSegment.nativeGetColorStyleID(timeline, captionSegment.f29972a.value());
        return strNativeGetColorStyleID == null ? "" : strNativeGetColorStyleID;
    }

    private native void nativeEnterEditingState(Timeline timeline, String str);

    private native Object[] nativeGetCaptionItems(Timeline timeline, String str, String str2);

    private native String nativeGetColorStyleID(Timeline timeline, String str);

    private native String nativeGetMainCaptionFontName(Timeline timeline, String str);

    private native String nativeGetMainCaptionFontNameInMaterial(Timeline timeline, String str);

    private native String nativeGetMainCaptionLanguage(Timeline timeline, String str);

    private native String nativeGetMaterialID(Timeline timeline, String str);

    private native String nativeGetSecondaryCaptionFontName(Timeline timeline, String str);

    private native String nativeGetSecondaryCaptionFontNameInMaterial(Timeline timeline, String str);

    private native String nativeGetSecondaryCaptionLanguage(Timeline timeline, String str);

    private native boolean nativeIsEditingState(Timeline timeline, String str);

    private native void nativeLeaveEditingState(Timeline timeline, String str);

    private native void nativeSetMainCaptionLanguage(Timeline timeline, String str, String str2);

    private native void nativeSetSecondaryCaptionLanguage(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateAllCaptionsFontName(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateCaptionItems(Timeline timeline, String str, List<CaptionItem> list, String str2);

    private native boolean nativeUpdateColorStyle(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateMainCaptionFontName(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateSecondaryCaptionFontName(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateStyle(Timeline timeline, String str, String str2);

    public static Boolean v0(CaptionSegment captionSegment, String str, Timeline timeline) {
        return Boolean.valueOf(captionSegment.nativeUpdateMainCaptionFontName(timeline, captionSegment.f29972a.value(), str));
    }

    public static Boolean w0(CaptionSegment captionSegment, String str, Timeline timeline) {
        return Boolean.valueOf(captionSegment.nativeUpdateSecondaryCaptionFontName(timeline, captionSegment.f29972a.value(), str));
    }

    public static Object x0(CaptionSegment captionSegment, Timeline timeline) {
        captionSegment.nativeLeaveEditingState(timeline, captionSegment.f29972a.value());
        return null;
    }

    public static Object y0(CaptionSegment captionSegment, String str, Timeline timeline) {
        captionSegment.nativeSetMainCaptionLanguage(timeline, captionSegment.f29972a.value(), str);
        return null;
    }

    public static Boolean z0(CaptionSegment captionSegment, String str, Timeline timeline) {
        return Boolean.valueOf(captionSegment.nativeUpdateStyle(timeline, captionSegment.f29972a.value(), str));
    }

    @Override // bg.d
    public void a() {
        u(null, new a() { // from class: bg.a$$c
            @Override // o0.a
            public final Object apply(Object obj) {
                CaptionSegment.J0(this.f15080a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.d
    public void j() {
        u(null, new a() { // from class: bg.a$$a
            @Override // o0.a
            public final Object apply(Object obj) {
                CaptionSegment.x0(this.f15078a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.d
    public boolean l() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.a$$b
            @Override // o0.a
            public final Object apply(Object obj) {
                return CaptionSegment.E0(this.f15079a, (Timeline) obj);
            }
        })).booleanValue();
    }
}
