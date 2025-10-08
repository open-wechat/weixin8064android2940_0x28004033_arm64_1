package com.tencent.maas.moviecomposing.segments;

import bg.d;
import bg.n;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import o0.a;

/* loaded from: classes15.dex */
public class MovieTitleSegment extends ElementSegment implements d, n {
    public static Object A0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        movieTitleSegment.nativeLeaveEditingState(timeline, movieTitleSegment.f29972a.value());
        return null;
    }

    public static Boolean B0(MovieTitleSegment movieTitleSegment, String str, Timeline timeline) {
        return Boolean.valueOf(movieTitleSegment.nativeUpdateTitleFontName(timeline, movieTitleSegment.f29972a.value(), str));
    }

    public static Object C0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        movieTitleSegment.nativeResetRole(timeline, movieTitleSegment.f29972a.value());
        return null;
    }

    public static Boolean D0(MovieTitleSegment movieTitleSegment, String str, Timeline timeline) {
        return Boolean.valueOf(movieTitleSegment.nativeUpdateColorStyle(timeline, movieTitleSegment.f29972a.value(), str));
    }

    public static Boolean E0(MovieTitleSegment movieTitleSegment, String str, Timeline timeline) {
        return Boolean.valueOf(movieTitleSegment.nativeBuildSpeech(timeline, movieTitleSegment.f29972a.value(), str));
    }

    public static String F0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        String strNativeGetAudioFilePath = movieTitleSegment.nativeGetAudioFilePath(timeline, movieTitleSegment.f29972a.value());
        return strNativeGetAudioFilePath == null ? "" : strNativeGetAudioFilePath;
    }

    public static Boolean G0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        return Boolean.valueOf(movieTitleSegment.nativeIsEditingState(timeline, movieTitleSegment.f29972a.value()));
    }

    public static String H0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        String strNativeGetTitle = movieTitleSegment.nativeGetTitle(timeline, movieTitleSegment.f29972a.value());
        return strNativeGetTitle == null ? "" : strNativeGetTitle;
    }

    public static Boolean I0(MovieTitleSegment movieTitleSegment, String str, Timeline timeline) {
        return Boolean.valueOf(movieTitleSegment.nativeUpdateTitle(timeline, movieTitleSegment.f29972a.value(), str));
    }

    public static Boolean J0(MovieTitleSegment movieTitleSegment, String str, Timeline timeline) {
        return Boolean.valueOf(movieTitleSegment.nativeReplaceSpeech(timeline, movieTitleSegment.f29972a.value(), str));
    }

    public static String K0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        String strNativeGetMaterialID = movieTitleSegment.nativeGetMaterialID(timeline, movieTitleSegment.f29972a.value());
        return strNativeGetMaterialID == null ? "" : strNativeGetMaterialID;
    }

    public static String L0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        return movieTitleSegment.nativeGetRoleID(timeline, movieTitleSegment.f29972a.value());
    }

    public static String M0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        String strNativeGetTitleFontName = movieTitleSegment.nativeGetTitleFontName(timeline, movieTitleSegment.f29972a.value());
        return strNativeGetTitleFontName == null ? "" : strNativeGetTitleFontName;
    }

    public static Object N0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        movieTitleSegment.nativeClearSpeech(timeline, movieTitleSegment.f29972a.value());
        return null;
    }

    public static Boolean O0(MovieTitleSegment movieTitleSegment, String str, Timeline timeline) {
        return Boolean.valueOf(movieTitleSegment.nativeUpdateStyle(timeline, movieTitleSegment.f29972a.value(), str));
    }

    private native boolean nativeBuildSpeech(Timeline timeline, String str, String str2);

    private native void nativeClearSpeech(Timeline timeline, String str);

    private native void nativeEnterEditingState(Timeline timeline, String str);

    private native String nativeGetAudioFilePath(Timeline timeline, String str);

    private native String nativeGetColorStyleID(Timeline timeline, String str);

    private native String nativeGetDisplayingTitle(Timeline timeline, String str);

    private native String nativeGetMaterialID(Timeline timeline, String str);

    private native String nativeGetRoleID(Timeline timeline, String str);

    private native String nativeGetRoleName(Timeline timeline, String str);

    private native String nativeGetSpeechText(Timeline timeline, String str);

    private native String nativeGetTitle(Timeline timeline, String str);

    private native String nativeGetTitleFontName(Timeline timeline, String str);

    private native String nativeGetTitleFontNameInMaterial(Timeline timeline, String str);

    private native boolean nativeIsEditingState(Timeline timeline, String str);

    private native void nativeLeaveEditingState(Timeline timeline, String str);

    private native boolean nativeReplaceSpeech(Timeline timeline, String str, String str2);

    private native void nativeResetRole(Timeline timeline, String str);

    private native boolean nativeUpdateColorStyle(Timeline timeline, String str, String str2);

    private native void nativeUpdateRoleID(Timeline timeline, String str, String str2, String str3);

    private native boolean nativeUpdateStyle(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateTitle(Timeline timeline, String str, String str2);

    private native boolean nativeUpdateTitleFontName(Timeline timeline, String str, String str2);

    public static String v0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        String strNativeGetSpeechText = movieTitleSegment.nativeGetSpeechText(timeline, movieTitleSegment.f29972a.value());
        return strNativeGetSpeechText == null ? "" : strNativeGetSpeechText;
    }

    public static String w0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        String strNativeGetColorStyleID = movieTitleSegment.nativeGetColorStyleID(timeline, movieTitleSegment.f29972a.value());
        return strNativeGetColorStyleID == null ? "" : strNativeGetColorStyleID;
    }

    public static String x0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        return movieTitleSegment.nativeGetRoleName(timeline, movieTitleSegment.f29972a.value());
    }

    public static Object y0(MovieTitleSegment movieTitleSegment, Timeline timeline) {
        movieTitleSegment.nativeEnterEditingState(timeline, movieTitleSegment.f29972a.value());
        return null;
    }

    public static Object z0(MovieTitleSegment movieTitleSegment, String str, String str2, Timeline timeline) {
        movieTitleSegment.nativeUpdateRoleID(timeline, movieTitleSegment.f29972a.value(), str, str2);
        return null;
    }

    public String P0() {
        return (String) u("", new a() { // from class: bg.g$$c
            @Override // o0.a
            public final Object apply(Object obj) {
                return MovieTitleSegment.H0(this.f15153a, (Timeline) obj);
            }
        });
    }

    @Override // bg.d
    public void a() {
        u(null, new a() { // from class: bg.g$$j
            @Override // o0.a
            public final Object apply(Object obj) {
                MovieTitleSegment.y0(this.f15162a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public String b() {
        return (String) u("", new a() { // from class: bg.g$$f
            @Override // o0.a
            public final Object apply(Object obj) {
                return MovieTitleSegment.v0(this.f15158a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public String c() {
        return (String) u(null, new a() { // from class: bg.g$$b
            @Override // o0.a
            public final Object apply(Object obj) {
                return MovieTitleSegment.L0(this.f15152a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public void d() {
        u(null, new a() { // from class: bg.g$$a
            @Override // o0.a
            public final Object apply(Object obj) {
                MovieTitleSegment.N0(this.f15151a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public String e() {
        return (String) u("", new a() { // from class: bg.g$$e
            @Override // o0.a
            public final Object apply(Object obj) {
                return MovieTitleSegment.F0(this.f15157a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public void f() {
        u(null, new a() { // from class: bg.g$$g
            @Override // o0.a
            public final Object apply(Object obj) {
                MovieTitleSegment.C0(this.f15159a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public String g() {
        return (String) u(null, new a() { // from class: bg.g$$h
            @Override // o0.a
            public final Object apply(Object obj) {
                return MovieTitleSegment.x0(this.f15160a, (Timeline) obj);
            }
        });
    }

    @Override // bg.n
    public boolean h(final String str) {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.g$$m
            @Override // o0.a
            public final Object apply(Object obj) {
                return MovieTitleSegment.J0(this.f15166a, str, (Timeline) obj);
            }
        })).booleanValue();
    }

    @Override // bg.n
    public boolean i(final String str) {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.g$$l
            @Override // o0.a
            public final Object apply(Object obj) {
                return MovieTitleSegment.E0(this.f15164a, str, (Timeline) obj);
            }
        })).booleanValue();
    }

    @Override // bg.d
    public void j() {
        u(null, new a() { // from class: bg.g$$i
            @Override // o0.a
            public final Object apply(Object obj) {
                MovieTitleSegment.A0(this.f15161a, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.n
    public void k(final String str, final String str2) {
        u(null, new a() { // from class: bg.g$$d
            @Override // o0.a
            public final Object apply(Object obj) {
                MovieTitleSegment.z0(this.f15154a, str, str2, (Timeline) obj);
                return null;
            }
        });
    }

    @Override // bg.d
    public boolean l() {
        return ((Boolean) u(Boolean.FALSE, new a() { // from class: bg.g$$k
            @Override // o0.a
            public final Object apply(Object obj) {
                return MovieTitleSegment.G0(this.f15163a, (Timeline) obj);
            }
        })).booleanValue();
    }
}
