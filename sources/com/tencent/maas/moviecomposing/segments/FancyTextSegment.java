package com.tencent.maas.moviecomposing.segments;

import bg.d;
import bg.n;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.FancyTextSegment;
import o0.a;

/* loaded from: classes15.dex */
public class FancyTextSegment extends ElementSegment implements d, n {
    public static Object A0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        fancyTextSegment.nativeClearSpeech(timeline, fancyTextSegment.f29972a.value());
        return null;
    }

    public static Boolean B0(FancyTextSegment fancyTextSegment, String str, Timeline timeline) {
        return Boolean.valueOf(fancyTextSegment.nativeReplaceSpeech(timeline, fancyTextSegment.f29972a.value(), str));
    }

    public static String C0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        String strNativeGetAudioFilePath = fancyTextSegment.nativeGetAudioFilePath(timeline, fancyTextSegment.f29972a.value());
        return strNativeGetAudioFilePath == null ? "" : strNativeGetAudioFilePath;
    }

    public static Object D0(FancyTextSegment fancyTextSegment, String str, String str2, Timeline timeline) {
        fancyTextSegment.nativeUpdateRoleID(timeline, fancyTextSegment.f29972a.value(), str, str2);
        return null;
    }

    public static String E0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        return fancyTextSegment.nativeGetRoleName(timeline, fancyTextSegment.f29972a.value());
    }

    public static Object F0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        fancyTextSegment.nativeLeaveEditingState(timeline, fancyTextSegment.f29972a.value());
        return null;
    }

    public static Boolean G0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        return Boolean.valueOf(fancyTextSegment.nativeIsEditingState(timeline, fancyTextSegment.f29972a.value()));
    }

    public static Object H0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        fancyTextSegment.nativeResetRole(timeline, fancyTextSegment.f29972a.value());
        return null;
    }

    public static Object I0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        fancyTextSegment.nativeEnterEditingState(timeline, fancyTextSegment.f29972a.value());
        return null;
    }

    public static Boolean J0(FancyTextSegment fancyTextSegment, String str, Timeline timeline) {
        return Boolean.valueOf(fancyTextSegment.nativeUpdateStyle(timeline, fancyTextSegment.f29972a.value(), str));
    }

    public static String K0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        String strNativeGetSubtitle = fancyTextSegment.nativeGetSubtitle(timeline, fancyTextSegment.f29972a.value());
        return strNativeGetSubtitle == null ? "" : strNativeGetSubtitle;
    }

    public static String L0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        String strNativeGetTitle = fancyTextSegment.nativeGetTitle(timeline, fancyTextSegment.f29972a.value());
        return strNativeGetTitle == null ? "" : strNativeGetTitle;
    }

    public static String M0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        String strNativeGetPlaceholder = fancyTextSegment.nativeGetPlaceholder(timeline, fancyTextSegment.f29972a.value());
        return strNativeGetPlaceholder == null ? "" : strNativeGetPlaceholder;
    }

    private native boolean nativeBuildSpeech(Timeline timeline, String str, String str2);

    private native void nativeClearSpeech(Timeline timeline, String str);

    private native void nativeEnterEditingState(Timeline timeline, String str);

    private native String nativeGetAudioFilePath(Timeline timeline, String str);

    private native String nativeGetColorStyleID(Timeline timeline, String str);

    private native String nativeGetDisplayingSubtitle(Timeline timeline, String str);

    private native String nativeGetDisplayingTitle(Timeline timeline, String str);

    private native String nativeGetMaterialID(Timeline timeline, String str);

    private native String nativeGetPlaceholder(Timeline timeline, String str);

    private native String nativeGetRoleID(Timeline timeline, String str);

    private native String nativeGetRoleName(Timeline timeline, String str);

    private native String nativeGetSpeechText(Timeline timeline, String str);

    private native String nativeGetSubtitle(Timeline timeline, String str);

    private native String nativeGetSubtitleFontName(Timeline timeline, String str);

    private native String nativeGetSubtitleFontNameInMaterial(Timeline timeline, String str);

    private native String nativeGetTitle(Timeline timeline, String str);

    private native String nativeGetTitleFontName(Timeline timeline, String str);

    private native String nativeGetTitleFontNameInMaterial(Timeline timeline, String str);

    private native boolean nativeHasSubtitle(Timeline timeline, String str);

    private native boolean nativeHasTitle(Timeline timeline, String str);

    private native boolean nativeIsEditingState(Timeline timeline, String str);

    private native void nativeLeaveEditingState(Timeline timeline, String str);

    private native boolean nativeReplaceSpeech(Timeline timeline, String str, String str2);

    private native void nativeResetRole(Timeline timeline, String str);

    private native boolean nativeUpdateColorStyle(Timeline timeline, String str, String str2);

    private native void nativeUpdateRoleID(Timeline timeline, String str, String str2, String str3);

    private native boolean nativeUpdateStyle(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateSubtitle(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateSubtitleFontName(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateTitle(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateTitleFontName(Timeline timeline, String str, String str2);

    public static Boolean v0(FancyTextSegment fancyTextSegment, String str, Timeline timeline) {
        return Boolean.valueOf(fancyTextSegment.nativeBuildSpeech(timeline, fancyTextSegment.f29972a.value(), str));
    }

    public static String w0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        return fancyTextSegment.nativeGetRoleID(timeline, fancyTextSegment.f29972a.value());
    }

    public static Boolean x0(FancyTextSegment fancyTextSegment, String str, Timeline timeline) {
        return Boolean.valueOf(fancyTextSegment.nativeUpdateTitle(timeline, fancyTextSegment.f29972a.value(), str));
    }

    public static String y0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        String strNativeGetMaterialID = fancyTextSegment.nativeGetMaterialID(timeline, fancyTextSegment.f29972a.value());
        return strNativeGetMaterialID == null ? "" : strNativeGetMaterialID;
    }

    public static String z0(FancyTextSegment fancyTextSegment, Timeline timeline) {
        String strNativeGetSpeechText = fancyTextSegment.nativeGetSpeechText(timeline, fancyTextSegment.f29972a.value());
        return strNativeGetSpeechText == null ? "" : strNativeGetSpeechText;
    }

    public String N0() {
        return (String) u("", new a() { // from class: bg.f$$f
            @Override // o0.a
            public final Object apply(Object obj) {
                return FancyTextSegment.L0(this.f15139a, (Timeline) obj);
            }
        });
    }

    @Override // bg.d
    public void a() {
        u(null, new a() { // from class: bg.f$$c
            @Override // o0.a
            public final Object apply(Object obj) {
                FancyTextSegment.I0(this.f15136a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public String b() {
        return (String) u("", new a() { // from class: bg.f$$m
            @Override // o0.a
            public final Object apply(Object obj) {
                return FancyTextSegment.z0(this.f15150a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public String c() {
        return (String) u(null, new a() { // from class: bg.f$$a
            @Override // o0.a
            public final Object apply(Object obj) {
                return FancyTextSegment.w0(this.f15134a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public void d() {
        u(null, new a() { // from class: bg.f$$d
            @Override // o0.a
            public final Object apply(Object obj) {
                FancyTextSegment.A0(this.f15137a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public String e() {
        return (String) u("", new a() { // from class: bg.f$$l
            @Override // o0.a
            public final Object apply(Object obj) {
                return FancyTextSegment.C0(this.f15149a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public void f() {
        u(null, new a() { // from class: bg.f$$e
            @Override // o0.a
            public final Object apply(Object obj) {
                FancyTextSegment.H0(this.f15138a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public String g() {
        return (String) u(null, new a() { // from class: bg.f$$j
            @Override // o0.a
            public final Object apply(Object obj) {
                return FancyTextSegment.E0(this.f15147a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public boolean h(final String str) {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.f$$i
            @Override // o0.a
            public final Object apply(Object obj) {
                return FancyTextSegment.B0(this.f15145a, str, (Timeline) obj);
            }
        })).booleanValue();
    }

    @Override // bg.n
    public boolean i(final String str) {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.f$$h
            @Override // o0.a
            public final Object apply(Object obj) {
                return FancyTextSegment.v0(this.f15143a, str, (Timeline) obj);
            }
        })).booleanValue();
    }

    @Override // bg.d
    public void j() {
        u(null, new a() { // from class: bg.f$$b
            @Override // o0.a
            public final Object apply(Object obj) {
                FancyTextSegment.F0(this.f15135a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public void k(final String str, final String str2) {
        u(null, new a() { // from class: bg.f$$g
            @Override // o0.a
            public final Object apply(Object obj) {
                FancyTextSegment.D0(this.f15140a, str, str2, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.d
    public boolean l() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.f$$k
            @Override // o0.a
            public final Object apply(Object obj) {
                return FancyTextSegment.G0(this.f15148a, (Timeline) obj);
            }
        })).booleanValue();
    }
}
