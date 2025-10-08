package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.storage.a20;
import wq4.bb2;

/* loaded from: classes9.dex */
public final class j9 {

    /* renamed from: a */
    public static final j9 f96800a = new j9();

    /* renamed from: b */
    public static final String f96801b;

    /* renamed from: c */
    public static final String f96802c;

    /* renamed from: d */
    public static final String f96803d;

    /* renamed from: e */
    public static final String f96804e;

    /* renamed from: f */
    public static final String f96805f;

    /* renamed from: g */
    public static final String f96806g;

    /* renamed from: h */
    public static final String f96807h;

    /* renamed from: i */
    public static final String f96808i;

    /* renamed from: j */
    public static final String f96809j;

    /* renamed from: k */
    public static final String f96810k;

    /* renamed from: l */
    public static final String f96811l;

    /* renamed from: m */
    public static final String f96812m;

    /* renamed from: n */
    public static final String f96813n;

    /* renamed from: o */
    public static final String f96814o;

    /* renamed from: p */
    public static final String f96815p;

    /* renamed from: q */
    public static final r2[] f96816q;

    static {
        String str = com.tencent.mm.vfs.q7.b("finder") + '/';
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_DATA_ROOT=" + str, null);
        f96801b = str;
        String str2 = com.tencent.mm.vfs.q7.b("finder_page") + '/';
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_DATA_PAGE_ROOT=" + str2, null);
        f96802c = str2;
        String str3 = com.tencent.mm.vfs.q7.b("live") + '/';
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_LIVE_ROOT=" + str3, null);
        f96803d = str3;
        String str4 = com.tencent.mm.vfs.q7.b("live_replay") + '/';
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_LIVE_REPLAY_ROOT=" + str4, null);
        f96804e = str4;
        String str5 = com.tencent.mm.vfs.q7.b("finderposting") + '/';
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_POSTING_ROOT=" + str5, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_LONG_VIDEO_ROOT=" + (com.tencent.mm.vfs.q7.b("LongVideo") + '/'), null);
        String str6 = str + "image/";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_IMG_DIR=" + str6, null);
        f96805f = str6;
        String str7 = str + "video/";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_VIDEO_DIR=" + str7, null);
        f96806g = str7;
        String str8 = str + "avatar/";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_AVATAR_DIR=" + str8, null);
        f96807h = str8;
        String str9 = str + "cover/";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_COVER_DIR=" + str9, null);
        f96808i = str9;
        String str10 = str + "tmp/";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_TMP_DIR=" + str10, null);
        f96809j = str10;
        String str11 = str + "capture/";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_CAPTURE_DIR=" + str11, null);
        f96810k = str11;
        String str12 = str + "constants/";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_CONSTANTS_DIR=" + str12, null);
        f96811l = str12;
        String str13 = str5 + "media_tmp/";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "POST_MEDIA_TMP_DIR=" + str13, null);
        f96812m = str13;
        String str14 = str5 + "posting/";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "POST_MEDIA_DIR=" + str14, null);
        f96813n = str14;
        String strB = com.tencent.mm.vfs.q7.b("async_aigc_posting");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_MASS_ASYNC_POST_ROOT=" + strB, null);
        f96814o = strB;
        String str15 = str + "comment_image/";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PathRouter", "FINDER_COMMENT_IMAGE_DIR=" + str15, null);
        f96815p = str15;
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.f119157o8).getValue()).p()).intValue() == 0;
        r2[] r2VarArr = {new r2(str, "\u89c6\u9891\u53f7\u6839\u76ee\u5f55", 0L, false, 21, false, 36, null), new r2(str2, "\u89c6\u9891\u53f7page\u6839\u76ee\u5f55", 0L, false, 0, false, 52, null), new r2(str3, "\u89c6\u9891\u53f7\u76f4\u64ad\u6839\u76ee\u5f55", 0L, false, 31, false, 36, null), new r2(str5, "\u89c6\u9891\u53f7\u53d1\u8868\u6839\u76ee\u5f55", 0L, false, 21, false, 36, null), new r2(str6, "feed\u56fe\u7247\u76ee\u5f55", a20Var.D0(), z16, 23, false, 32, null), new r2(str7, "feed\u89c6\u9891\u76ee\u5f55", a20Var.G0(), z16, 24, true), new r2(str8, "\u89c6\u9891\u53f7\u5934\u50cf\u76ee\u5f55", a20Var.A0(), z16, 25, false, 32, null), new r2(str9, "\u89c6\u9891\u53f7\u5c01\u9762\u76ee\u5f55", a20Var.C0(), z16, 25, false, 32, null), new r2(str10, "\u89c6\u9891\u53f7\u4e34\u65f6\u76ee\u5f55", a20Var.F0(), z16, 27, false, 32, null), new r2(str12, "\u89c6\u9891\u53f7\u7b80\u5355\u6570\u636e\u8bb0\u5f55\u76ee\u5f55", a20Var.A0(), z16, 0, false, 48, null), new r2(str11, "\u89c6\u9891\u53f7\u62cd\u6444\u76ee\u5f55", a20Var.B0(), z16, 28, false, 32, null), new r2(str14, "\u89c6\u9891\u53f7\u53d1\u8868\u76ee\u5f55", 0L, false, 29, false, 36, null), new r2(str13, "\u89c6\u9891\u53f7\u53d1\u8868\u4e34\u65f6\u76ee\u5f55", a20Var.E0(), false, 30, false, 40, null)};
        f96816q = r2VarArr;
        for (int i16 = 0; i16 < 13; i16++) {
            com.tencent.mm.vfs.w6.v(r2VarArr[i16].f97030a);
        }
    }

    public final void a() {
        r2[] r2VarArr = f96816q;
        for (r2 r2Var : r2VarArr) {
            com.tencent.mm.vfs.w6.f(r2Var.f97030a);
        }
        for (r2 r2Var2 : r2VarArr) {
            com.tencent.mm.vfs.w6.v(r2Var2.f97030a);
        }
    }

    public final String b() {
        eo.j jVar = new eo.j();
        jVar.b();
        StringBuilder sb6 = new StringBuilder("\n");
        long jLongValue = 0;
        for (r2 r2Var : f96816q) {
            oh5.l lVarA = r2Var.a(true);
            Object obj = lVarA.f319908e;
            jLongValue += ((Number) obj).longValue();
            sb6.append(r2Var.f97031b + '(' + ((Number) lVarA.f319907d).intValue() + " file), size=" + com.tencent.mm.sdk.platformtools.x8.e0(((Number) obj).longValue()) + ", cost=" + jVar.a() + "ms path=" + r2Var.f97030a + '\n');
        }
        sb6.append("TotalSize=" + com.tencent.mm.sdk.platformtools.x8.e0(jLongValue) + " Cost=" + jVar.a() + "ms");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String c(bb2 musicInfo) {
        kotlin.jvm.internal.o.g(musicInfo, "musicInfo");
        return f96809j + musicInfo.getString(0);
    }

    public final String d(String feedId) {
        kotlin.jvm.internal.o.g(feedId, "feedId");
        return f96809j + feedId;
    }

    public final String e(oe2.l1 image, String suffix) {
        kotlin.jvm.internal.o.g(image, "image");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        return f96813n + image.m() + '_' + suffix;
    }

    public final String f(String fileName) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        return f96813n + fileName;
    }

    public final String g(oe2.a4 image, String suffix) {
        kotlin.jvm.internal.o.g(image, "image");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        return f96813n + image.m() + '_' + suffix;
    }

    public final String h(String videoPath) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f96813n);
        sb6.append("video_");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b(videoPath.getBytes()));
        sb6.append('_');
        sb6.append(com.tencent.mm.vfs.w6.m(videoPath));
        sb6.append("_half_thumb");
        return sb6.toString();
    }

    public final String i(oe2.p4 video, String suffix) {
        kotlin.jvm.internal.o.g(video, "video");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        return f96813n + video.m() + '_' + suffix;
    }

    public final String j(String videoPath) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f96813n);
        sb6.append("video_");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b(videoPath.getBytes()));
        sb6.append('_');
        sb6.append(com.tencent.mm.vfs.w6.m(videoPath));
        sb6.append("_thumb");
        return sb6.toString();
    }

    public final String k(String imagePath) {
        kotlin.jvm.internal.o.g(imagePath, "imagePath");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f96815p);
        sb6.append("image_");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b(imagePath.getBytes()));
        sb6.append('_');
        sb6.append(com.tencent.mm.vfs.w6.m(imagePath));
        return sb6.toString();
    }

    public final String l(String str, String str2, String str3) {
        StringBuilder sb6 = new StringBuilder("finder_video_");
        sb6.append(str);
        sb6.append('_');
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            if (str3 == null) {
                str3 = "";
            }
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            str2 = com.tencent.mm.sdk.platformtools.z2.b(str3.getBytes());
        }
        sb6.append(str2);
        return sb6.toString();
    }
}
