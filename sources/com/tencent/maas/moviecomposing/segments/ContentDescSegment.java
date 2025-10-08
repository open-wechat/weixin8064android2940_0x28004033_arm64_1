package com.tencent.maas.moviecomposing.segments;

import bg.d;
import bg.n;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ContentDescSegment;
import o0.a;

/* loaded from: classes15.dex */
public class ContentDescSegment extends ElementSegment implements d, n {
    public static Boolean A0(ContentDescSegment contentDescSegment, String str, Timeline timeline) {
        return Boolean.valueOf(contentDescSegment.nativeReplaceSpeech(timeline, contentDescSegment.f29972a.value(), str));
    }

    public static Boolean B0(ContentDescSegment contentDescSegment, String str, Timeline timeline) {
        return Boolean.valueOf(contentDescSegment.nativeUpdateColorStyle(timeline, contentDescSegment.f29972a.value(), str));
    }

    public static Object C0(ContentDescSegment contentDescSegment, Timeline timeline) {
        contentDescSegment.nativeResetRole(timeline, contentDescSegment.f29972a.value());
        return null;
    }

    public static Object D0(ContentDescSegment contentDescSegment, Timeline timeline) {
        contentDescSegment.nativeEnterEditingState(timeline, contentDescSegment.f29972a.value());
        return null;
    }

    public static Boolean E0(ContentDescSegment contentDescSegment, Timeline timeline) {
        return Boolean.valueOf(contentDescSegment.nativeIsEditingState(timeline, contentDescSegment.f29972a.value()));
    }

    public static String F0(ContentDescSegment contentDescSegment, Timeline timeline) {
        String strNativeGetColorStyleID = contentDescSegment.nativeGetColorStyleID(timeline, contentDescSegment.f29972a.value());
        return strNativeGetColorStyleID == null ? "" : strNativeGetColorStyleID;
    }

    public static Boolean G0(ContentDescSegment contentDescSegment, String str, Timeline timeline) {
        return Boolean.valueOf(contentDescSegment.nativeBuildSpeech(timeline, contentDescSegment.f29972a.value(), str));
    }

    public static String H0(ContentDescSegment contentDescSegment, Timeline timeline) {
        return contentDescSegment.nativeGetRoleName(timeline, contentDescSegment.f29972a.value());
    }

    public static String I0(ContentDescSegment contentDescSegment, Timeline timeline) {
        String strNativeGetMaterialID = contentDescSegment.nativeGetMaterialID(timeline, contentDescSegment.f29972a.value());
        return strNativeGetMaterialID == null ? "" : strNativeGetMaterialID;
    }

    public static String J0(ContentDescSegment contentDescSegment, Timeline timeline) {
        return contentDescSegment.nativeGetRoleID(timeline, contentDescSegment.f29972a.value());
    }

    public static String K0(ContentDescSegment contentDescSegment, Timeline timeline) {
        String strNativeGetText = contentDescSegment.nativeGetText(timeline, contentDescSegment.f29972a.value());
        return strNativeGetText == null ? "" : strNativeGetText;
    }

    public static String L0(ContentDescSegment contentDescSegment, Timeline timeline) {
        String strNativeGetAudioFilePath = contentDescSegment.nativeGetAudioFilePath(timeline, contentDescSegment.f29972a.value());
        return strNativeGetAudioFilePath == null ? "" : strNativeGetAudioFilePath;
    }

    public static Boolean M0(ContentDescSegment contentDescSegment, String str, Timeline timeline) {
        return Boolean.valueOf(contentDescSegment.nativeUpdateText(timeline, contentDescSegment.f29972a.value(), str));
    }

    public static Boolean N0(ContentDescSegment contentDescSegment, String str, Timeline timeline) {
        return Boolean.valueOf(contentDescSegment.nativeUpdateStyle(timeline, contentDescSegment.f29972a.value(), str));
    }

    public static Boolean O0(ContentDescSegment contentDescSegment, String str, Timeline timeline) {
        return Boolean.valueOf(contentDescSegment.nativeUpdateTextFontName(timeline, contentDescSegment.f29972a.value(), str));
    }

    private native boolean nativeBuildSpeech(Timeline timeline, String str, String str2);

    private native void nativeClearSpeech(Timeline timeline, String str);

    private native void nativeEnterEditingState(Timeline timeline, String str);

    private native String nativeGetAudioFilePath(Timeline timeline, String str);

    private native String nativeGetBelongingSegmentID(Timeline timeline, String str);

    private native String nativeGetColorStyleID(Timeline timeline, String str);

    private native String nativeGetDisplayingText(Timeline timeline, String str);

    private native String nativeGetMaterialID(Timeline timeline, String str);

    private native String nativeGetRoleID(Timeline timeline, String str);

    private native String nativeGetRoleName(Timeline timeline, String str);

    private native String nativeGetSpeechText(Timeline timeline, String str);

    private native String nativeGetText(Timeline timeline, String str);

    private native String nativeGetTextFontName(Timeline timeline, String str);

    private native String nativeGetTextFontNameInMaterial(Timeline timeline, String str);

    private native boolean nativeIsEditingState(Timeline timeline, String str);

    private native void nativeLeaveEditingState(Timeline timeline, String str);

    private native boolean nativeReplaceSpeech(Timeline timeline, String str, String str2);

    private native void nativeResetRole(Timeline timeline, String str);

    private native boolean nativeUpdateColorStyle(Timeline timeline, String str, String str2);

    private native void nativeUpdateRoleID(Timeline timeline, String str, String str2, String str3);

    private native boolean nativeUpdateStyle(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateText(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateTextFontName(Timeline timeline, String str, String str2);

    public static String v0(ContentDescSegment contentDescSegment, Timeline timeline) {
        String strNativeGetSpeechText = contentDescSegment.nativeGetSpeechText(timeline, contentDescSegment.f29972a.value());
        return strNativeGetSpeechText == null ? "" : strNativeGetSpeechText;
    }

    public static Object w0(ContentDescSegment contentDescSegment, Timeline timeline) {
        contentDescSegment.nativeClearSpeech(timeline, contentDescSegment.f29972a.value());
        return null;
    }

    public static Object x0(ContentDescSegment contentDescSegment, String str, String str2, Timeline timeline) {
        contentDescSegment.nativeUpdateRoleID(timeline, contentDescSegment.f29972a.value(), str, str2);
        return null;
    }

    public static Object y0(ContentDescSegment contentDescSegment, Timeline timeline) {
        contentDescSegment.nativeLeaveEditingState(timeline, contentDescSegment.f29972a.value());
        return null;
    }

    public static String z0(ContentDescSegment contentDescSegment, Timeline timeline) {
        String strNativeGetTextFontName = contentDescSegment.nativeGetTextFontName(timeline, contentDescSegment.f29972a.value());
        return strNativeGetTextFontName == null ? "" : strNativeGetTextFontName;
    }

    public String P0() {
        return (String) u("", new a() { // from class: bg.c$$e
            @Override // o0.a
            public final Object apply(Object obj) {
                return ContentDescSegment.K0(this.f15100a, (Timeline) obj);
            }
        });
    }

    @Override // bg.d
    public void a() {
        u(null, new a() { // from class: bg.c$$d
            @Override // o0.a
            public final Object apply(Object obj) {
                ContentDescSegment.D0(this.f15099a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public String b() {
        return (String) u("", new a() { // from class: bg.c$$k
            @Override // o0.a
            public final Object apply(Object obj) {
                return ContentDescSegment.v0(this.f15108a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public String c() {
        return (String) u(null, new a() { // from class: bg.c$$i
            @Override // o0.a
            public final Object apply(Object obj) {
                return ContentDescSegment.J0(this.f15106a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public void d() {
        u(null, new a() { // from class: bg.c$$f
            @Override // o0.a
            public final Object apply(Object obj) {
                ContentDescSegment.w0(this.f15101a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public String e() {
        return (String) u("", new a() { // from class: bg.c$$j
            @Override // o0.a
            public final Object apply(Object obj) {
                return ContentDescSegment.L0(this.f15107a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public void f() {
        u(null, new a() { // from class: bg.c$$m
            @Override // o0.a
            public final Object apply(Object obj) {
                ContentDescSegment.C0(this.f15110a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public String g() {
        return (String) u(null, new a() { // from class: bg.c$$l
            @Override // o0.a
            public final Object apply(Object obj) {
                return ContentDescSegment.H0(this.f15109a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public boolean h(final String str) {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.c$$g
            @Override // o0.a
            public final Object apply(Object obj) {
                return ContentDescSegment.A0(this.f15102a, str, (Timeline) obj);
            }
        })).booleanValue();
    }

    @Override // bg.n
    public boolean i(final String str) {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.c$$h
            @Override // o0.a
            public final Object apply(Object obj) {
                return ContentDescSegment.G0(this.f15104a, str, (Timeline) obj);
            }
        })).booleanValue();
    }

    @Override // bg.d
    public void j() {
        u(null, new a() { // from class: bg.c$$a
            @Override // o0.a
            public final Object apply(Object obj) {
                ContentDescSegment.y0(this.f15094a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public void k(final String str, final String str2) {
        u(null, new a() { // from class: bg.c$$b
            @Override // o0.a
            public final Object apply(Object obj) {
                ContentDescSegment.x0(this.f15095a, str, str2, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.d
    public boolean l() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.c$$c
            @Override // o0.a
            public final Object apply(Object obj) {
                return ContentDescSegment.E0(this.f15098a, (Timeline) obj);
            }
        })).booleanValue();
    }
}
