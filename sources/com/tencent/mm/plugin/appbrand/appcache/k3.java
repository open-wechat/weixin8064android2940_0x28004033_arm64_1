package com.tencent.mm.plugin.appbrand.appcache;

import android.os.StatFs;
import java.io.File;

/* loaded from: classes8.dex */
public abstract class k3 {
    public static r3 a() {
        String strC = m8.c();
        String strD = m8.d();
        String strB = com.tencent.mm.plugin.appbrand.appstorage.k1.b(strC, true);
        String strB2 = com.tencent.mm.plugin.appbrand.appstorage.k1.b(strD, true);
        String str = File.separator;
        String[] strArrQ = ym5.l.q(strB, str);
        String[] strArrQ2 = ym5.l.q(strB2, str);
        if (strArrQ == null || strArrQ.length <= 0 || strArrQ2 == null || strArrQ2.length <= 0) {
            nh5.a.h("invalid path " + strB + ", " + strB2);
            throw null;
        }
        int i16 = 0;
        for (int i17 = 0; i17 < Math.min(strArrQ.length, strArrQ2.length) && ym5.l.c(strArrQ[i17], strArrQ2[i17]); i17++) {
            i16++;
        }
        if (i16 <= 0) {
            nh5.a.h("not same parent dir " + strB + ", " + strB2);
            throw null;
        }
        StatFs statFs = new StatFs(m8.c());
        long blockCountLong = statFs.getBlockCountLong();
        long jC = com.tencent.mm.plugin.appbrand.appstorage.k1.c(new com.tencent.mm.vfs.r6(m8.c())) + com.tencent.mm.plugin.appbrand.appstorage.k1.c(new com.tencent.mm.vfs.r6(m8.d()));
        r3 r3Var = new r3();
        r3Var.f71535a = jC;
        r3Var.f71536b = (jC / statFs.getBlockSizeLong()) / blockCountLong;
        r3Var.f71537c = blockCountLong;
        r3Var.f71538d = statFs.getBlockSizeLong();
        return r3Var;
    }

    public static void b(String str) {
        com.tencent.mm.vfs.w6.h(str);
        try {
            Runtime.getRuntime().exec("rm -r " + str + "_xdir");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgCleanupLogic.CleanupUtil", "rm -r %s, e = %s", str + "_xdir", e16);
        }
    }
}
