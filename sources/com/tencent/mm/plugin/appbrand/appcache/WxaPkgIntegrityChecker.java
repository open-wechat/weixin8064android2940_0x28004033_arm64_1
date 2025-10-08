package com.tencent.mm.plugin.appbrand.appcache;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mm.plugin.appbrand.appstorage.MD5JNI;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public enum WxaPkgIntegrityChecker {
    ;

    static {
        WxaPkgWrappingInfo.class.getClassLoader();
        eo.d0.n("appbrandcommon");
    }

    public static Pair a(boolean z16, boolean z17) {
        z9 z9VarGa;
        int iM;
        WxaPkgWrappingInfo wxaPkgWrappingInfo;
        if (z16 && (!z17 || f8.f71146b != e8.DEVELOP)) {
            h7 h7Var = h7.f71173a;
            boolean z18 = h7.f71175c;
            u8 u8Var = u8.APP_READY;
            if (z18) {
                iM = h7Var.f(true);
            } else {
                if (((j11.q0) bv4.n0.c(j11.q0.class)) == null || (z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga()) == null) {
                    int i16 = f8.f71145a;
                    WxaPkgWrappingInfo wxaPkgWrappingInfo2 = new WxaPkgWrappingInfo();
                    wxaPkgWrappingInfo2.pkgVersion = f8.f71145a;
                    wxaPkgWrappingInfo2.f71038f = true;
                    return Pair.create(u8Var, wxaPkgWrappingInfo2);
                }
                iM = z9VarGa.m("@LibraryAppId", 0);
            }
            if (iM < 0 || f8.f71145a >= iM) {
                int i17 = f8.f71145a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgIntegrityChecker", "use local library version = %d | query appId = %s, debugType = %d, pkgVersion = %d", Integer.valueOf(i17), "@LibraryAppId", 0, Integer.valueOf(iM));
                wxaPkgWrappingInfo = new WxaPkgWrappingInfo();
                wxaPkgWrappingInfo.pkgVersion = i17;
                wxaPkgWrappingInfo.f71038f = true;
            } else {
                wxaPkgWrappingInfo = null;
            }
            if (wxaPkgWrappingInfo != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgIntegrityChecker", "checkLibrary, dbMax %d, local %d, use local", Integer.valueOf(iM), Integer.valueOf(f8.f71145a));
                return Pair.create(u8Var, wxaPkgWrappingInfo);
            }
        }
        Pair pairB = b("@LibraryAppId", z16 ? 0 : 999, -1, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgIntegrityChecker", "checkLibrary, release %b, skipLocalDevPack %b, localPackMode %s, checkRecordResult %s", Boolean.valueOf(z16), Boolean.valueOf(z17), f8.f71146b, pairB.first);
        return pairB;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair b(java.lang.String r19, int r20, int r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.WxaPkgIntegrityChecker.b(java.lang.String, int, int, java.lang.String):android.util.Pair");
    }

    public static String c(String str) {
        String strCheckFileMD5JNI = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zOpenMD5JNICheck = openMD5JNICheck();
        boolean zOpenMD5JNINewImplCheck = openMD5JNINewImplCheck();
        try {
            if (!r6Var.m() || r6Var.w()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWxaPkgIntegrityChecker", "[getFileMD5] fileName[%s] invalid", r6Var.getName());
            } else if (zOpenMD5JNICheck) {
                try {
                    strCheckFileMD5JNI = checkFileMD5JNI(r6Var, zOpenMD5JNINewImplCheck);
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWxaPkgIntegrityChecker", "[getFileMD5] JNI exception = %s", e16);
                    zOpenMD5JNICheck = false;
                }
            } else {
                try {
                    InputStream inputStreamD = com.tencent.mm.vfs.w6.D(r6Var);
                    try {
                        String strC = rj.k.c(inputStreamD, 16384);
                        if (inputStreamD != null) {
                            inputStreamD.close();
                        }
                        strCheckFileMD5JNI = strC;
                    } catch (Throwable th6) {
                        if (inputStreamD != null) {
                            try {
                                inputStreamD.close();
                            } catch (Throwable th7) {
                                th6.addSuppressed(th7);
                            }
                        }
                        throw th6;
                    }
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWxaPkgIntegrityChecker", "checkFileMD5Legacy IOException = %s", e17);
                }
            }
            return strCheckFileMD5JNI;
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgIntegrityChecker", "[getFileMD5] fileName[%s] length[%.2fKB] cost[%dms] openJNI[%b] openJNINewImpl[%b]", r6Var.getName(), Float.valueOf(r6Var.z() / 1024.0f), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Boolean.valueOf(zOpenMD5JNICheck), Boolean.valueOf(zOpenMD5JNINewImplCheck));
        }
    }

    private static String checkFileMD5JNI(com.tencent.mm.vfs.r6 r6Var, boolean z16) throws IOException {
        MD5JNILoadGuard.ensureNativeLibrariesLoaded();
        String[] strArr = new String[1];
        int mD5String = z16 ? MD5JNI.getMD5String(com.tencent.mm.vfs.w6.i(r6Var.o(), false), strArr) : MD5JNI.getMD5StringLegacy(com.tencent.mm.vfs.w6.i(r6Var.o(), false), strArr);
        if (mD5String != 0) {
            throw new IOException("MD5JNI ret=" + mD5String);
        }
        String str = strArr[0];
        if (str != null) {
            return str;
        }
        throw new IOException("MD5JNI ret=null");
    }

    private static boolean openMD5JNICheck() {
        return true;
    }

    private static boolean openMD5JNINewImplCheck() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_wxapkg_md5_check_use_jni_new_impl, 1) == 1;
    }
}
