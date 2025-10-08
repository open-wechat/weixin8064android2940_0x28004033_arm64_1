package com.tencent.mm.plugin.appbrand.appcache;

import android.database.Cursor;
import android.os.StatFs;
import com.tencent.mm.autogen.mmdata.rpt.WeAppPackageCheckActionStruct;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public abstract class s3 {
    public static long a() {
        ArrayList arrayList;
        h7 h7Var = h7.f71173a;
        int i16 = 0;
        if (h7.f71175c) {
            com.tencent.mm.sdk.platformtools.r4 r4VarG = h7Var.g();
            if (r4VarG == null) {
                arrayList = null;
            } else {
                List listM = h7Var.m(r4VarG);
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(listM, 10));
                Iterator it = listM.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((WxaCommonLibRecord) it.next()).f71019f);
                }
                arrayList = arrayList2;
            }
            if (arrayList == null) {
                return 0L;
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                if (com.tencent.mm.vfs.w6.k((String) it5.next())) {
                    i16++;
                }
            }
            return i16;
        }
        Cursor cursorA = com.tencent.mm.plugin.appbrand.app.h9.sa().a(String.format(Locale.ENGLISH, "select %s from %s where %s=?", "pkgPath", "AppBrandWxaPkgManifestRecord", "appId"), new String[]{"@LibraryAppId"}, 2);
        try {
            if (!cursorA.moveToFirst()) {
                cursorA.close();
                return 0L;
            }
            int i17 = 0;
            do {
                if (com.tencent.mm.vfs.w6.k(cursorA.getString(0))) {
                    i17++;
                }
            } while (cursorA.moveToNext());
            cursorA.close();
            return i17;
        } catch (Throwable th6) {
            if (cursorA != null) {
                try {
                    cursorA.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static int b() {
        HashSet hashSet = new HashSet();
        Cursor cursorA = com.tencent.mm.plugin.appbrand.app.h9.sa().a("select distinct appId from AppBrandWxaPkgManifestRecord where pkgPath is not null  and pkgPath != ''  and appId !=?", new String[]{"@LibraryAppId"}, 2);
        if (cursorA != null && !cursorA.isClosed()) {
            if (cursorA.moveToFirst()) {
                do {
                    String string = cursorA.getString(0);
                    int iIndexOf = string.indexOf(36);
                    if (iIndexOf > 0) {
                        string = string.substring(0, iIndexOf);
                    }
                    hashSet.add(string);
                } while (cursorA.moveToNext());
            }
            cursorA.close();
        }
        Cursor cursorA2 = com.tencent.mm.plugin.appbrand.app.h9.sa().a("select distinct appId from PredownloadEncryptPkgInfo where pkgPath is not null  and pkgPath != '' ", null, 2);
        if (cursorA2 != null && !cursorA2.isClosed()) {
            if (cursorA2.moveToFirst()) {
                do {
                    hashSet.add(cursorA2.getString(0));
                } while (cursorA2.moveToNext());
            }
            cursorA2.close();
        }
        return hashSet.size();
    }

    public static void c(long j16) {
        long availableBlocks;
        if (com.tencent.mm.plugin.appbrand.app.h9.sa() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.IPkgCleanupLogic.Report", "reportStorageUsage, db not ready", null);
            return;
        }
        try {
            WeAppPackageCheckActionStruct weAppPackageCheckActionStruct = new WeAppPackageCheckActionStruct();
            r3 r3VarA = k3.a();
            weAppPackageCheckActionStruct.f59413d = r3VarA.f71535a;
            weAppPackageCheckActionStruct.f59414e = Math.round(r3VarA.f71536b * 100.0d);
            StatFs statFs = new StatFs(vj0.b.e());
            long blockCountLong = statFs.getBlockCountLong();
            try {
                availableBlocks = statFs.getAvailableBlocksLong();
            } catch (NoSuchMethodError unused) {
                availableBlocks = statFs.getAvailableBlocks();
            }
            weAppPackageCheckActionStruct.f59415f = Math.round((availableBlocks / blockCountLong) * 100.0d);
            long j17 = 1;
            weAppPackageCheckActionStruct.f59416g = 1L;
            weAppPackageCheckActionStruct.f59417h = b();
            weAppPackageCheckActionStruct.f59418i = TimeUnit.MILLISECONDS.toSeconds(j16);
            weAppPackageCheckActionStruct.f59422m = j16;
            if (!l3.f71249a.f71514d.get()) {
                j17 = 0;
            }
            weAppPackageCheckActionStruct.f59419j = j17;
            weAppPackageCheckActionStruct.f59420k = a();
            weAppPackageCheckActionStruct.f59421l = com.tencent.mm.plugin.appbrand.appstorage.k1.c(new com.tencent.mm.vfs.r6(com.tencent.mm.plugin.appbrand.jsruntime.u1.a())) + 0 + com.tencent.mm.plugin.appbrand.appstorage.k1.c(new com.tencent.mm.vfs.r6(com.tencent.mm.plugin.appbrand.jsruntime.u1.c()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.IPkgCleanupLogic.Report", "reportStorageUsage %s", weAppPackageCheckActionStruct.n());
            weAppPackageCheckActionStruct.k();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.IPkgCleanupLogic.Report", "reportStorageUsage get exception:%s", e16);
        }
    }
}
