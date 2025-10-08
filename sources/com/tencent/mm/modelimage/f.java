package com.tencent.mm.modelimage;

import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.SystemClock;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public abstract class f {
    public static boolean a(String str) {
        long jL = w6.l(str);
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("C2CImgCompressFileSize", 102400);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CImageUtil", "bigImgCompressFileSize: %s", Integer.valueOf(iB));
        return jL <= ((long) iB);
    }

    public static e b(String str) {
        float f16;
        float f17;
        int i16;
        int i17;
        e eVar = new e();
        Point pointC = c();
        int i18 = pointC.x;
        int i19 = pointC.y;
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
        if (optionsJ0 == null || optionsJ0.outWidth == 0 || optionsJ0.outHeight == 0) {
            Object[] objArr = new Object[2];
            objArr[0] = str;
            objArr[1] = Boolean.valueOf(optionsJ0 == null);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.C2CImageUtil", "genBigImg getImageOptions error:%s, origOptions_null:%b", objArr);
            return eVar;
        }
        int orientationInDegree = Exif.fromFile(str).getOrientationInDegree();
        if (orientationInDegree == 90 || orientationInDegree == 270) {
            eVar.f66871a = optionsJ0.outHeight;
            eVar.f66872b = optionsJ0.outWidth;
        } else {
            eVar.f66871a = optionsJ0.outWidth;
            eVar.f66872b = optionsJ0.outHeight;
        }
        int i26 = eVar.f66871a;
        int i27 = eVar.f66872b;
        int iMax = Math.max(i26, i27);
        int iMin = Math.min(i26, i27);
        if (i19 > 0) {
            f16 = i19 * 1.0f;
            f17 = iMin;
        } else {
            f16 = i18 * 1.0f;
            f17 = iMax;
        }
        float f18 = f16 / f17;
        if (f18 < 1.0f) {
            i17 = (int) (i27 * f18);
            i16 = (int) (i26 * f18);
        } else {
            i16 = i26;
            i17 = i27;
        }
        if (i16 * i17 > 10240000) {
            float fSqrt = (float) Math.sqrt(1.024E7d / (i26 * i27));
            i17 = (int) (i27 * fSqrt);
            i16 = (int) (i26 * fSqrt);
        }
        eVar.f66873c = i16;
        eVar.f66874d = i17;
        return eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Point c() {
        /*
            android.graphics.Point r0 = new android.graphics.Point
            r1 = 0
            r2 = 1080(0x438, float:1.513E-42)
            r0.<init>(r1, r2)
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> L8b
            boolean r3 = com.tencent.mm.sdk.platformtools.w4.y(r3)     // Catch: java.lang.Exception -> L8b
            java.lang.Class<eo4.e> r4 = eo4.e.class
            if (r3 == 0) goto L25
            wg0.a r3 = rg0.j1.s(r4)     // Catch: java.lang.Exception -> L8b
            eo4.e r3 = (eo4.e) r3     // Catch: java.lang.Exception -> L8b
            com.tencent.mm.plugin.zero.a r3 = (com.tencent.mm.plugin.zero.a) r3     // Catch: java.lang.Exception -> L8b
            ho.j r3 = r3.b()     // Catch: java.lang.Exception -> L8b
            java.lang.String r4 = "CompressResolutionForWifi"
            java.lang.String r3 = r3.d(r4)     // Catch: java.lang.Exception -> L8b
            goto L6d
        L25:
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> L8b
            boolean r3 = com.tencent.mm.sdk.platformtools.w4.o(r3)     // Catch: java.lang.Exception -> L8b
            if (r3 == 0) goto L40
            wg0.a r3 = rg0.j1.s(r4)     // Catch: java.lang.Exception -> L8b
            eo4.e r3 = (eo4.e) r3     // Catch: java.lang.Exception -> L8b
            com.tencent.mm.plugin.zero.a r3 = (com.tencent.mm.plugin.zero.a) r3     // Catch: java.lang.Exception -> L8b
            ho.j r3 = r3.b()     // Catch: java.lang.Exception -> L8b
            java.lang.String r4 = "CompressResolutionFor2G"
            java.lang.String r3 = r3.d(r4)     // Catch: java.lang.Exception -> L8b
            goto L6d
        L40:
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> L8b
            boolean r3 = com.tencent.mm.sdk.platformtools.w4.p(r3)     // Catch: java.lang.Exception -> L8b
            if (r3 == 0) goto L5b
            wg0.a r3 = rg0.j1.s(r4)     // Catch: java.lang.Exception -> L8b
            eo4.e r3 = (eo4.e) r3     // Catch: java.lang.Exception -> L8b
            com.tencent.mm.plugin.zero.a r3 = (com.tencent.mm.plugin.zero.a) r3     // Catch: java.lang.Exception -> L8b
            ho.j r3 = r3.b()     // Catch: java.lang.Exception -> L8b
            java.lang.String r4 = "CompressResolutionFor3G"
            java.lang.String r3 = r3.d(r4)     // Catch: java.lang.Exception -> L8b
            goto L6d
        L5b:
            wg0.a r3 = rg0.j1.s(r4)     // Catch: java.lang.Exception -> L8b
            eo4.e r3 = (eo4.e) r3     // Catch: java.lang.Exception -> L8b
            com.tencent.mm.plugin.zero.a r3 = (com.tencent.mm.plugin.zero.a) r3     // Catch: java.lang.Exception -> L8b
            ho.j r3 = r3.b()     // Catch: java.lang.Exception -> L8b
            java.lang.String r4 = "CompressResolutionFor4G"
            java.lang.String r3 = r3.d(r4)     // Catch: java.lang.Exception -> L8b
        L6d:
            if (r3 == 0) goto L8b
            java.lang.String r4 = "*"
            int r4 = r3.indexOf(r4)     // Catch: java.lang.Exception -> L8b
            r5 = -1
            if (r5 == r4) goto L8b
            java.lang.String r5 = r3.substring(r1, r4)     // Catch: java.lang.Exception -> L8b
            int r5 = com.tencent.mm.sdk.platformtools.x8.O(r5, r1)     // Catch: java.lang.Exception -> L8b
            int r4 = r4 + 1
            java.lang.String r3 = r3.substring(r4)     // Catch: java.lang.Exception -> L8c
            int r3 = com.tencent.mm.sdk.platformtools.x8.O(r3, r2)     // Catch: java.lang.Exception -> L8c
            goto L8d
        L8b:
            r5 = r1
        L8c:
            r3 = r2
        L8d:
            if (r5 > 0) goto L92
            if (r3 > 0) goto L92
            goto La5
        L92:
            r4 = 2160(0x870, float:3.027E-42)
            if (r3 < r4) goto L97
            goto La5
        L97:
            if (r3 > 0) goto La3
            r2 = 3240(0xca8, float:4.54E-42)
            if (r5 <= r2) goto La3
            r2 = 1620(0x654, float:2.27E-42)
            r6 = r2
            r2 = r1
            r1 = r6
            goto La5
        La3:
            r2 = r3
            r1 = r5
        La5:
            r0.x = r1
            r0.y = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.f.c():android.graphics.Point");
    }

    public static int d() {
        int iO;
        try {
            iO = w4.y(a3.f181960a) ? x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("CompressPicLevelForWifi"), 60) : w4.o(a3.f181960a) ? x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("CompressPicLevelFor2G"), 40) : w4.p(a3.f181960a) ? x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("CompressPicLevelFor3G"), 40) : x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("CompressPicLevelFor4G"), 60);
        } catch (Exception unused) {
            iO = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CImageUtil", "genBigImg CompressPicLevel-level:%d", Integer.valueOf(iO));
        if (iO <= 10 || iO > 100) {
            return 70;
        }
        return iO;
    }

    public static int e(String str, String str2) {
        return ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).ya(str, str2, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean f(java.lang.String r14, java.lang.String r15, int r16, int r17, com.tencent.mm.pointers.PBool r18, int r19, int r20, boolean r21) {
        /*
            r0 = r18
            boolean r1 = r0.value
            android.graphics.Bitmap$CompressFormat r5 = android.graphics.Bitmap.CompressFormat.JPEG
            r8 = 0
            r2 = r14
            r3 = r17
            r4 = r16
            r6 = r19
            r7 = r15
            r9 = r20
            int r1 = com.tencent.mm.sdk.platformtools.x.y(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L1b
            r1 = r3
            goto L1c
        L1b:
            r1 = r2
        L1c:
            if (r1 != 0) goto L39
            boolean r4 = r0.value
            if (r4 == 0) goto L39
            r0.value = r2
            r5 = 0
            android.graphics.Bitmap$CompressFormat r9 = android.graphics.Bitmap.CompressFormat.JPEG
            r12 = 0
            r6 = r14
            r7 = r17
            r8 = r16
            r10 = r19
            r11 = r15
            r13 = r20
            int r0 = com.tencent.mm.sdk.platformtools.x.y(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r0 != r3) goto L39
            goto L3a
        L39:
            r3 = r1
        L3a:
            if (r3 == 0) goto L4d
            if (r21 == 0) goto L4d
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.x.T(r14)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 == 0) goto L49
            goto L4d
        L49:
            r1 = r15
            com.tencent.mm.sdk.platformtools.x.H0(r0, r15)
        L4d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.f.f(java.lang.String, java.lang.String, int, int, com.tencent.mm.pointers.PBool, int, int, boolean):boolean");
    }

    public static boolean g(String str, String str2, String str3, int i16, int i17, PBool pBool, int i18, int i19, boolean z16) {
        int iYa;
        boolean zF = f(str, str2, i16, i17, pBool, i18, i19, z16);
        if (zF) {
            if (z16) {
                String strT = com.tencent.mm.sdk.platformtools.x.T(str);
                if (!x8.K0(strT)) {
                    com.tencent.mm.sdk.platformtools.x.H0(strT, str2);
                }
            }
            iYa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).ya(str2, str3, 1);
        } else {
            iYa = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CImageUtil", "origToJpgToWxam: result:%s, hevc:%s", Boolean.valueOf(zF), Integer.valueOf(iYa));
        return zF;
    }

    public static boolean h(String str, String str2, String str3, int i16, int i17) {
        long jElapsedRealtime;
        int iCa;
        long jL = w6.l(str);
        boolean z16 = false;
        if (jL >= 2147483648L) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CImageUtil", "origToWxamToJpg: orig file is too large to convert wxam. size: %s", Long.valueOf(jL));
            return false;
        }
        boolean z17 = x8.f182599a;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        int iIa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Ia(str, str3, i16, i17, 1, false);
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        if (iIa == 0) {
            long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            iCa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Ca(str3, str2, 1);
            jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime4;
            if (iCa == 0) {
                z16 = true;
            }
        } else {
            jElapsedRealtime = 0;
            iCa = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CImageUtil", "origToWxamToJpg: result:%s hevc:%s, %s; jpg:%s, %s", Boolean.valueOf(z16), Integer.valueOf(iIa), Long.valueOf(jElapsedRealtime3), Integer.valueOf(iCa), Long.valueOf(jElapsedRealtime));
        return z16;
    }
}
