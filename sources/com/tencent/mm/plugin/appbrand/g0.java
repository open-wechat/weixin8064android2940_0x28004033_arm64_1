package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.appcache.WxaCommonLibRecord;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class g0 {
    public g0(kotlin.jvm.internal.i iVar) {
    }

    public static void f(g0 g0Var, String str, String str2, Boolean bool, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            bool = Boolean.TRUE;
        }
        g0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "deep clean include temp file: " + bool, null);
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
            try {
                String str3 = com.tencent.mm.plugin.appbrand.jsapi.file.f2.e() + str2 + '/';
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(str3);
                com.tencent.mm.vfs.w6.g(str3, true);
                if (r6Var.m()) {
                    r6Var.l();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "clean Flatten appId=%s e=%s", str2, e16);
            }
        }
        g0Var.k(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RemoveUsageTask", "removeStorageSync with appId(%s)", str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RemoveUsageTask", "appId is null", null);
            return;
        }
        String strE = h21.q3.e(str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RemoveUsageTask", "username is null", null);
        } else {
            com.tencent.mm.plugin.appbrand.appusage.n6.b(strE, str2, 0);
        }
    }

    public final void a(List list) {
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "clean list is empty", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "start clean appbrand storage, size: " + list.size(), null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strJ = rg0.j1.b().j();
        if (strJ == null || strJ.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "uin value is invaild", null);
            return;
        }
        rc rcVar = i0.f73894a;
        rc rcVar2 = i0.f73894a;
        rcVar2.h(list);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                rcVar2.a();
                kotlin.jvm.internal.o.d(strJ);
                f(this, strJ, str, null, 4, null);
            }
        } catch (InterruptedException e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "batchCleanStorageByAppIdList interrupted %s", Log.getStackTraceString(e16));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "batchCleanStorageByAppIdList process occur exception %s", th6);
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "batchCleanStorageByAppIdList cost %dms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "clean appbrand storage usage time cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x00cb A[Catch: Exception -> 0x0112, TryCatch #8 {Exception -> 0x0112, blocks: (B:199:0x00bb, B:201:0x00cb, B:202:0x00d0, B:204:0x00d6, B:205:0x00e2, B:208:0x00ea, B:210:0x00f1), top: B:337:0x00bb }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x00ea A[Catch: Exception -> 0x0112, TryCatch #8 {Exception -> 0x0112, blocks: (B:199:0x00bb, B:201:0x00cb, B:202:0x00d0, B:204:0x00d6, B:205:0x00e2, B:208:0x00ea, B:210:0x00f1), top: B:337:0x00bb }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x013a A[Catch: Exception -> 0x0180, TryCatch #0 {Exception -> 0x0180, blocks: (B:214:0x012a, B:216:0x013a, B:217:0x0140, B:219:0x0146, B:220:0x0150, B:222:0x0156, B:224:0x0177), top: B:321:0x012a }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0177 A[Catch: Exception -> 0x0180, TRY_LEAVE, TryCatch #0 {Exception -> 0x0180, blocks: (B:214:0x012a, B:216:0x013a, B:217:0x0140, B:219:0x0146, B:220:0x0150, B:222:0x0156, B:224:0x0177), top: B:321:0x012a }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01a8 A[Catch: Exception -> 0x01ee, TryCatch #2 {Exception -> 0x01ee, blocks: (B:230:0x0198, B:232:0x01a8, B:233:0x01ae, B:235:0x01b4, B:236:0x01be, B:238:0x01c4, B:240:0x01e5), top: B:325:0x0198 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01e5 A[Catch: Exception -> 0x01ee, TRY_LEAVE, TryCatch #2 {Exception -> 0x01ee, blocks: (B:230:0x0198, B:232:0x01a8, B:233:0x01ae, B:235:0x01b4, B:236:0x01be, B:238:0x01c4, B:240:0x01e5), top: B:325:0x0198 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0216 A[Catch: Exception -> 0x025c, TryCatch #4 {Exception -> 0x025c, blocks: (B:246:0x0206, B:248:0x0216, B:249:0x021c, B:251:0x0222, B:252:0x022c, B:255:0x0234, B:257:0x023b), top: B:329:0x0206 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0234 A[Catch: Exception -> 0x025c, TryCatch #4 {Exception -> 0x025c, blocks: (B:246:0x0206, B:248:0x0216, B:249:0x021c, B:251:0x0222, B:252:0x022c, B:255:0x0234, B:257:0x023b), top: B:329:0x0206 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0284 A[Catch: Exception -> 0x02ca, TryCatch #6 {Exception -> 0x02ca, blocks: (B:261:0x0274, B:263:0x0284, B:264:0x028a, B:266:0x0290, B:267:0x029a, B:270:0x02a2, B:272:0x02a9), top: B:333:0x0274 }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x02a2 A[Catch: Exception -> 0x02ca, TryCatch #6 {Exception -> 0x02ca, blocks: (B:261:0x0274, B:263:0x0284, B:264:0x028a, B:266:0x0290, B:267:0x029a, B:270:0x02a2, B:272:0x02a9), top: B:333:0x0274 }] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0304 A[Catch: Exception -> 0x034a, TryCatch #5 {Exception -> 0x034a, blocks: (B:276:0x02e2, B:278:0x0304, B:279:0x030a, B:281:0x0310, B:282:0x031a, B:285:0x0322, B:287:0x0329), top: B:331:0x02e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0322 A[Catch: Exception -> 0x034a, TryCatch #5 {Exception -> 0x034a, blocks: (B:276:0x02e2, B:278:0x0304, B:279:0x030a, B:281:0x0310, B:282:0x031a, B:285:0x0322, B:287:0x0329), top: B:331:0x02e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x038a A[Catch: Exception -> 0x03d2, TryCatch #7 {Exception -> 0x03d2, blocks: (B:291:0x0362, B:293:0x038a, B:294:0x0390, B:296:0x0396, B:298:0x03a2, B:300:0x03a9), top: B:335:0x0362 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03a9 A[Catch: Exception -> 0x03d2, TRY_LEAVE, TryCatch #7 {Exception -> 0x03d2, blocks: (B:291:0x0362, B:293:0x038a, B:294:0x0390, B:296:0x0396, B:298:0x03a2, B:300:0x03a9), top: B:335:0x0362 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x045d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long b(java.lang.String r18, java.lang.String r19, java.lang.Boolean r20) {
        /*
            Method dump skipped, instructions count: 1275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.g0.b(java.lang.String, java.lang.String, java.lang.Boolean):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x02ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long c(java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.g0.c(java.lang.String, java.lang.String):long");
    }

    public final long d(String appId, Boolean bool) {
        kotlin.jvm.internal.o.g(appId, "appId");
        String strJ = rg0.j1.b().j();
        if (strJ == null || strJ.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "uin value is invaild", null);
            return 0L;
        }
        kotlin.jvm.internal.o.d(strJ);
        return b(strJ, appId, bool);
    }

    public final void e(String uin, String appId, Boolean bool) {
        kotlin.jvm.internal.o.g(uin, "uin");
        kotlin.jvm.internal.o.g(appId, "appId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "clean include temp file: " + bool, null);
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
            try {
                String str = com.tencent.mm.plugin.appbrand.jsapi.file.f2.e() + appId + '/';
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(str);
                com.tencent.mm.vfs.w6.g(str, true);
                if (r6Var.m()) {
                    r6Var.l();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "clean Flatten appId=%s e=%s", appId, e16);
            }
        }
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.h(uin, appId).cleanupDirectory();
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "clean NonFlatten appId=%s e=%s", appId, e17);
        }
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.i(uin, appId).cleanupDirectory();
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "clean open data NonFlatten appId=%s e=%s", appId, e18);
        }
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.j(uin, appId).cleanupDirectory();
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "clean private data NonFlatten appId=%s e=%s", appId, e19);
        }
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.c(uin, appId).cleanupDirectory();
        } catch (Exception e26) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "clean client data NonFlatten appId=%s e=%s", appId, e26);
        }
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.k(uin, appId).cleanupDirectory();
        } catch (Exception e27) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "clean SinglePageNotFlatten appId=%s e=%s", appId, e27);
        }
        try {
            String str2 = com.tencent.mm.plugin.appbrand.jsapi.file.f2.e() + appId + "/blobTmp/";
            com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(str2);
            com.tencent.mm.vfs.w6.g(str2, true);
            if (r6Var2.m()) {
                r6Var2.l();
            }
        } catch (Exception e28) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "clean flattenBlobPath appId=%s e=%s", appId, e28);
        }
        k(appId);
        Collection collection = AppBrandLocalMediaObjectManager.f71707a;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(appId)) {
            com.tencent.mm.vfs.w6.f(AppBrandLocalMediaObjectManager.f(appId));
        }
        ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).a(appId);
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA != null) {
            r4VarA.putBoolean("appbrand_enable_file_storage_space_statistics_for_".concat(appId), false);
        }
        com.tencent.mm.plugin.appbrand.jsapi.auth.k4.J(appId);
        ((i11.a) ((h11.k) bv4.n0.c(h11.k.class))).aa(appId);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxAudioCache", "[clear] result" + com.tencent.mm.vfs.w6.g(new ae.a(uin, appId).f2570d, true), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0086 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List g() {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.g0.g():java.util.List");
    }

    public final String h(String str) {
        int iH = str != null ? wk5.n0.H(str, '$', 0, false, 6, null) : 0;
        if (iH > 0) {
            kotlin.jvm.internal.o.d(str);
            str = str.substring(0, iH);
            kotlin.jvm.internal.o.f(str, "substring(...)");
        }
        return str == null ? "" : str;
    }

    public final long i() {
        long j16;
        int i16;
        String strJ = rg0.j1.b().j();
        com.tencent.mm.plugin.appbrand.appcache.z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
        com.tencent.mm.vfs.r6[] r6VarArrB = com.tencent.mm.plugin.appbrand.appcache.m8.b();
        if (r6VarArrB == null) {
            r6VarArrB = new com.tencent.mm.vfs.r6[0];
        }
        long j17 = 0;
        for (com.tencent.mm.vfs.r6 r6Var : r6VarArrB) {
            String strO = r6Var.o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            com.tencent.mm.plugin.appbrand.appcache.h7 h7Var = com.tencent.mm.plugin.appbrand.appcache.h7.f71173a;
            if (!com.tencent.mm.plugin.appbrand.appcache.h7.f71175c) {
                com.tencent.mm.plugin.appbrand.appcache.w8 w8VarO = z9VarGa.o(strO);
                if (w8VarO != null && wk5.n0.y("@LibraryAppId", j0.f74028d.h(w8VarO.field_appId), false)) {
                    com.tencent.mm.vfs.x1 x1VarN = com.tencent.mm.vfs.w6.n(strO);
                    if (x1VarN != null) {
                        j16 = x1VarN.f199920d;
                        i16 = (int) j16;
                    }
                    i16 = 0;
                }
            } else if (h7Var.i(strO) != null) {
                com.tencent.mm.vfs.x1 x1VarN2 = com.tencent.mm.vfs.w6.n(strO);
                if (x1VarN2 != null) {
                    j16 = x1VarN2.f199920d;
                    i16 = (int) j16;
                }
                i16 = 0;
            }
            j17 += i16;
        }
        kotlin.jvm.internal.o.d(strJ);
        return j17 + b(strJ, "@LibraryAppId", Boolean.TRUE) + c(strJ, "@LibraryAppId");
    }

    public final long j() {
        com.tencent.mm.plugin.appbrand.appcache.w8 w8VarO;
        String strJ = rg0.j1.b().j();
        com.tencent.mm.plugin.appbrand.appcache.z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
        com.tencent.mm.vfs.r6[] r6VarArrB = com.tencent.mm.plugin.appbrand.appcache.m8.b();
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.appbrand.service.i5.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.predownload.export.WxaPkgStorageExportServiceImpl");
        List listAa = ((com.tencent.mm.plugin.appbrand.appcache.predownload.export.f1) mVarC).aa();
        ArrayList<String> arrayList = new ArrayList(ph5.d0.q(listAa, 10));
        Iterator it = listAa.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.tencent.mm.plugin.appbrand.appcache.predownload.export.c1) it.next()).f71383d);
        }
        if (r6VarArrB == null) {
            r6VarArrB = new com.tencent.mm.vfs.r6[0];
        }
        long jB = 0;
        for (com.tencent.mm.vfs.r6 r6Var : r6VarArrB) {
            String strO = r6Var.o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            com.tencent.mm.plugin.appbrand.appcache.h7 h7Var = com.tencent.mm.plugin.appbrand.appcache.h7.f71173a;
            if (com.tencent.mm.plugin.appbrand.appcache.h7.f71175c) {
                w8VarO = z9VarGa.o(strO);
                if (w8VarO == null) {
                    WxaCommonLibRecord wxaCommonLibRecordI = h7Var.i(strO);
                    w8VarO = wxaCommonLibRecordI != null ? com.tencent.mm.plugin.appbrand.appcache.y6.f(wxaCommonLibRecordI) : null;
                }
            } else {
                w8VarO = z9VarGa.o(strO);
            }
            if (w8VarO != null && arrayList.contains(j0.f74028d.h(w8VarO.field_appId))) {
                jB += com.tencent.mm.vfs.w6.n(strO) != null ? (int) r9.f199920d : 0;
            }
        }
        for (String str : arrayList) {
            kotlin.jvm.internal.o.d(strJ);
            jB = jB + b(strJ, str, Boolean.TRUE) + c(strJ, str);
        }
        return jB;
    }

    public final void k(String appId) {
        try {
            kotlin.jvm.internal.o.g(appId, "appId");
            String str = com.tencent.mm.vfs.q7.b("wvaFileSystem") + '/' + appId + '/';
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(str);
            if (r6Var.m()) {
                com.tencent.mm.vfs.w6.g(str, true);
                if (!r6Var.m()) {
                    r6Var = null;
                }
                if (r6Var != null) {
                    r6Var.l();
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "Failed to clean wva files for appId=" + appId, e16);
        }
    }
}
