package com.tencent.mm.plugin.appbrand.appcache;

import android.database.Cursor;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.tencent.mm.autogen.mmdata.rpt.AppBrandFileCleanReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppPackageDeleteActionStruct;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaPluginCodeInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.rc;
import com.tencent.xwebsdk.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class q3 implements Runnable {

    /* renamed from: d */
    public final AtomicBoolean f71514d = new AtomicBoolean();

    /* renamed from: e */
    public final List f71515e = new CopyOnWriteArrayList();

    /* renamed from: f */
    public rc f71516f;

    public final void a() throws InterruptedException {
        b();
        com.tencent.mm.plugin.appbrand.appusage.d2 d2Var = (com.tencent.mm.plugin.appbrand.appusage.d2) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appusage.d2.class);
        if (d2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgCleanupNewLogic", "calculateStorageByLastUsageAndReport, get messInfo Storage is null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        List listDa = com.tencent.mm.plugin.appbrand.j0.da();
        Map mapG0 = d2Var.G0();
        com.tencent.mm.plugin.appbrand.g0 g0Var = com.tencent.mm.plugin.appbrand.j0.f74028d;
        long jI = g0Var.i();
        long j16 = g0Var.j();
        long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_remove_outdated_wxapkg_threshold, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PkgABTest", "getThresholdOfOutdatedPkgLaunchPkgGap threshold: %d", Integer.valueOf(iSa));
        if (iSa > 0) {
            iSa = Math.max(5, iSa);
        }
        long j17 = iSa * 86400;
        Iterator it = ((ArrayList) listDa).iterator();
        long j18 = 0;
        long j19 = 0;
        long j26 = 0;
        long j27 = 0;
        long j28 = 0;
        long j29 = 0;
        long j36 = 0;
        long j37 = 0;
        while (it.hasNext()) {
            com.tencent.mm.plugin.appbrand.appstorage.l0 l0Var = (com.tencent.mm.plugin.appbrand.appstorage.l0) it.next();
            String str = l0Var.f71854a;
            HashMap map = (HashMap) mapG0;
            boolean zContainsKey = map.containsKey(str);
            Iterator it5 = it;
            long j38 = l0Var.f71857d;
            if (!zContainsKey || map.get(str) == null) {
                j18 += j38;
            } else {
                long jLongValue = ((Long) map.get(str)).longValue();
                if (j17 > 0 && jI1 - jLongValue > j17) {
                    arrayList.add(str);
                }
                long j39 = jI1 - jLongValue;
                if (j39 > 2592000) {
                    j37 += j38;
                } else if (j39 > 2160000) {
                    j36 += j38;
                } else if (j39 > 1728000) {
                    j29 += j38;
                } else if (j39 > 1296000) {
                    j28 += j38;
                } else if (j39 > 864000) {
                    j27 += j38;
                } else if (j39 > 432000) {
                    j26 += j38;
                } else {
                    j19 += j38;
                }
            }
            it = it5;
        }
        long j46 = j18 + j19 + j26 + j27 + j28 + j29 + j36 + j37;
        AppBrandFileCleanReportStruct appBrandFileCleanReportStruct = new AppBrandFileCleanReportStruct();
        appBrandFileCleanReportStruct.f52471d = 2L;
        appBrandFileCleanReportStruct.f52473f = jI;
        appBrandFileCleanReportStruct.f52474g = j16;
        appBrandFileCleanReportStruct.f52475h = j46;
        if (j46 > 0) {
            long j47 = 100;
            appBrandFileCleanReportStruct.f52476i = (j19 * j47) / j46;
            appBrandFileCleanReportStruct.f52477j = (j26 * j47) / j46;
            appBrandFileCleanReportStruct.f52478k = (j27 * j47) / j46;
            appBrandFileCleanReportStruct.f52479l = (j28 * j47) / j46;
            appBrandFileCleanReportStruct.f52480m = (j29 * j47) / j46;
            appBrandFileCleanReportStruct.f52481n = (j36 * j47) / j46;
            appBrandFileCleanReportStruct.f52482o = (j37 * j47) / j46;
            appBrandFileCleanReportStruct.f52483p = (j47 * j18) / j46;
        }
        appBrandFileCleanReportStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "outdated pkg pending list size: %d", Integer.valueOf(arrayList.size()));
        rc rcVar = this.f71516f;
        if (rcVar != null) {
            rcVar.f82686a.set(true);
        }
        rc rcVar2 = com.tencent.mm.plugin.appbrand.i0.f73894a;
        this.f71516f = rcVar2;
        rcVar2.h(arrayList);
        this.f71516f = null;
    }

    public void b() throws InterruptedException {
        if (this.f71514d.get()) {
            throw new InterruptedException();
        }
    }

    public final void c(List list) throws InterruptedException {
        b();
        r3 r3VarA = k3.a();
        long j16 = r3VarA.f71535a;
        double d16 = r3VarA.f71536b;
        long j17 = r3VarA.f71537c;
        long j18 = r3VarA.f71538d;
        double d17 = AppBrandGlobalSystemConfig.b().N.f72832g / 100.0f;
        boolean z16 = d16 > d17 && j16 > AppBrandGlobalSystemConfig.b().N.f72831f * 1048576;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processByFilesystemUsage, usedPercent(%f), maxPercent(%f), usedBytes(%d), maxMB(%d), shouldCleanup=%B", Double.valueOf(d16), Double.valueOf(d17), Long.valueOf(j16), Long.valueOf(AppBrandGlobalSystemConfig.b().N.f72831f), Boolean.valueOf(z16));
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processByFilesystemUsage, cleanup by conditions usedPercent(%f) > maxPercent(%f)", Double.valueOf(d16), Double.valueOf(d17));
            long j19 = (long) ((d16 - d17) * j17 * j18);
            if (j19 < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgCleanupNewLogic", "processByFilesystemUsage, calculated bytesToTrim is minus", null);
                return;
            }
            b();
            if (j19 > 0) {
                StatFs statFs = new StatFs(m8.c());
                StatFs statFs2 = new StatFs(m8.d());
                long availableBlocks = (statFs.getAvailableBlocks() * statFs.getBlockSize()) + (statFs2.getAvailableBlocks() * statFs2.getBlockSize());
                if (availableBlocks >= 0 && availableBlocks <= j19) {
                    s5 s5Var = (s5) com.tencent.mm.plugin.appbrand.app.h9.Ma(s5.class);
                    if (s5Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgPruneLRULogic", "trimBy %d, lruStorage NULL", Long.valueOf(j19));
                    } else {
                        String str = String.format(Locale.US, " %s, %s ASC", "hit", "hitTimeMS");
                        LinkedList linkedList = new LinkedList();
                        synchronized (l5.f71251a) {
                            Cursor cursorK = s5Var.f71551d.k("PkgUsageLRURecord", new String[]{"appId", "type"}, null, null, null, null, str, 2);
                            if (cursorK != null) {
                                if (cursorK.moveToFirst()) {
                                    do {
                                        try {
                                            try {
                                                linkedList.add(Pair.create(cursorK.getString(0), Integer.valueOf(cursorK.getInt(1))));
                                            } catch (Exception e16) {
                                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgPruneLRULogic", "trimBy, read from cursor e = %s", e16);
                                            }
                                        } finally {
                                            cursorK.close();
                                        }
                                    } while (cursorK.moveToNext());
                                    z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
                                    if (z9VarGa == null) {
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgPruneLRULogic", "trimBy %d, pkgStorage NULL", Long.valueOf(j19));
                                    } else {
                                        if (this.f71514d.get()) {
                                            throw new InterruptedException();
                                        }
                                        Iterator it = linkedList.iterator();
                                        long jL = 0;
                                        int i16 = 0;
                                        loop1: while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            Pair pair = (Pair) it.next();
                                            j3 j3Var = new j3((String) pair.first, ((Integer) pair.second).intValue());
                                            if (!list.contains(j3Var)) {
                                                for (w8 w8Var : z9VarGa.z((String) pair.first, ((Integer) pair.second).intValue(), x9.ASC, "pkgPath")) {
                                                    jL += com.tencent.mm.vfs.w6.l(w8Var.field_pkgPath);
                                                    com.tencent.mm.vfs.w6.h(w8Var.field_pkgPath);
                                                    i16++;
                                                    s5Var.x0((String) pair.first, ((Integer) pair.second).intValue());
                                                    if (this.f71514d.get()) {
                                                        throw new InterruptedException();
                                                    }
                                                    if (jL >= j19) {
                                                        WeAppPackageDeleteActionStruct weAppPackageDeleteActionStruct = new WeAppPackageDeleteActionStruct();
                                                        weAppPackageDeleteActionStruct.f59423d = 3L;
                                                        weAppPackageDeleteActionStruct.f59426g = i16;
                                                        weAppPackageDeleteActionStruct.f59427h = 1L;
                                                        weAppPackageDeleteActionStruct.k();
                                                        break loop1;
                                                    }
                                                }
                                            } else {
                                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgPruneLRULogic", "trimOffSize appPkg: %s is in white list, skip", j3Var);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            long j26 = j19 / 5;
            p3 p3Var = new p3(this);
            if (j26 <= 0) {
                return;
            }
            StatFs statFs3 = new StatFs(m8.c());
            StatFs statFs4 = new StatFs(m8.d());
            long availableBlocks2 = (statFs3.getAvailableBlocks() * statFs3.getBlockSize()) + (statFs4.getAvailableBlocks() * statFs4.getBlockSize());
            if (availableBlocks2 < 0 || availableBlocks2 > j26) {
                return;
            }
            w5.c(j26, p3Var);
        }
    }

    public final void d(List list) throws InterruptedException {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
        z9VarGa.getClass();
        StringBuilder sb6 = new StringBuilder("debugType in (");
        int[] iArr = h0.f71169r0;
        for (int i16 = 0; i16 < 3; i16++) {
            sb6.append(iArr[i16]);
            sb6.append(',');
        }
        sb6.append("-1)");
        Cursor cursorK = z9VarGa.f71696d.k("AppBrandWxaPkgManifestRecord", null, sb6.toString(), null, null, null, null, 2);
        if (cursorK == null) {
            arrayList = null;
        } else if (cursorK.moveToFirst()) {
            arrayList = new ArrayList();
            do {
                w8 w8Var = new w8();
                w8Var.convertFrom(cursorK);
                arrayList.add(w8Var);
            } while (cursorK.moveToNext());
            cursorK.close();
        } else {
            cursorK.close();
            arrayList = null;
        }
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        h7 h7Var = h7.f71173a;
        if (h7.f71175c) {
            com.tencent.mm.sdk.platformtools.r4 r4VarG = h7Var.g();
            List listN = r4VarG != null ? h7Var.n(r4VarG, false) : null;
            if (listN != null) {
                Iterator it = ((ArrayList) listN).iterator();
                while (it.hasNext()) {
                    arrayList2.add(y6.f((WxaCommonLibRecord) it.next()));
                }
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.L0(arrayList2)) {
            return;
        }
        b();
        long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            w8 w8Var2 = (w8) it5.next();
            if (com.tencent.mm.plugin.appbrand.task.s0.B().z(w8Var2.field_appId)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processDebug appID(%s) is running, skip", w8Var2.field_appId);
            } else {
                j3 j3Var = new j3(w8Var2.field_appId, w8Var2.field_debugType);
                if (list.contains(j3Var)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processDebug appPkg: %s is in white list, skip", j3Var);
                } else {
                    b();
                    long j16 = w8Var2.field_endTime;
                    if (j16 <= 0 || j16 > jI1) {
                        if (w8Var2.field_debugType == 999) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processDebug, debug library not exceed time range[%d %d]", Long.valueOf(w8Var2.field_startTime), Long.valueOf(w8Var2.field_endTime));
                        }
                    } else if (w8Var2.field_debugType == 999) {
                        k3.b(w8Var2.field_pkgPath);
                        h7 h7Var2 = h7.f71173a;
                        if (h7.f71175c) {
                            h7Var2.c(w8Var2.field_debugType, w8Var2.field_version);
                        } else {
                            com.tencent.mm.plugin.appbrand.app.h9.ga().a(w8Var2);
                        }
                        String wxaPkgPath = w8Var2.field_pkgPath;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(wxaPkgPath)) {
                            kotlin.jvm.internal.o.g(wxaPkgPath, "wxaPkgPath");
                            com.tencent.mm.plugin.appbrand.v8_snapshot.e1 e1Var = (com.tencent.mm.plugin.appbrand.v8_snapshot.e1) bv4.n0.c(com.tencent.mm.plugin.appbrand.v8_snapshot.e1.class);
                            if (e1Var != null) {
                                e1Var.W8(wxaPkgPath);
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processDebug, (%s, %d) exceed time range[%d, %d]", w8Var2.field_appId, Integer.valueOf(w8Var2.field_debugType), Long.valueOf(w8Var2.field_startTime), Long.valueOf(w8Var2.field_endTime));
                    }
                }
            }
        }
    }

    public final void e() {
        HashSet hashSet;
        h7 h7Var = h7.f71173a;
        if (h7.f71175c) {
            HashSet hashSet2 = new HashSet();
            for (int i16 : com.tencent.mm.plugin.appbrand.task.s0.B().E()) {
                hashSet2.add(Integer.valueOf(i16));
            }
            da daVarFa = da.fa();
            if (daVarFa == null) {
                hashSet = null;
            } else {
                HashSet hashSet3 = new HashSet();
                for (k11.b bVar : ((ConcurrentHashMap) daVarFa.f71115d).values()) {
                    if (TextUtils.equals(bVar.f285563l, "@LibraryAppId")) {
                        hashSet3.add(Integer.valueOf(bVar.f285564m));
                        if (bVar instanceof y7) {
                            hashSet3.add(Integer.valueOf(((y7) bVar).f71676r));
                        }
                    }
                }
                hashSet = hashSet3;
            }
            long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
            h7 h7Var2 = h7.f71173a;
            m3 m3Var = new m3(this, h7Var2.f(true), jI1, 86400L, hashSet2, hashSet);
            h7Var2.a();
            synchronized (h7.f71174b) {
                com.tencent.mm.sdk.platformtools.r4 r4VarG = h7Var2.g();
                if (r4VarG == null) {
                    return;
                }
                List listM = h7Var2.m(r4VarG);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM) {
                    WxaCommonLibRecord wxaCommonLibRecord = (WxaCommonLibRecord) obj;
                    if (!((wxaCommonLibRecord.f71018e == h7.f71173a.k(true)) && ((Boolean) m3Var.invoke(wxaCommonLibRecord)).booleanValue())) {
                        arrayList.add(obj);
                    }
                }
                if (listM.size() - arrayList.size() > 0) {
                    h7.f71173a.r(r4VarG, arrayList);
                }
            }
        }
    }

    public final void f(List list) throws InterruptedException {
        com.tencent.mm.vfs.x1 x1VarM;
        b();
        long jI1 = com.tencent.mm.sdk.platformtools.x8.i1() - AppBrandGlobalSystemConfig.b().N.f72830e;
        Cursor all = ((z5) com.tencent.mm.plugin.appbrand.app.h9.Ma(z5.class)).getAll();
        if (all == null || all.isClosed()) {
            return;
        }
        LinkedList<y5> linkedList = new LinkedList();
        if (all.moveToFirst()) {
            do {
                y5 y5Var = new y5();
                y5Var.convertFrom(all);
                linkedList.add(y5Var);
            } while (all.moveToNext());
        }
        all.close();
        b();
        for (y5 y5Var2 : linkedList) {
            if (com.tencent.mm.vfs.w6.k(y5Var2.field_pkgPath)) {
                j3 j3Var = new j3(y5Var2.field_appId, 0);
                if (list.contains(j3Var)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processEncrypted appPkg: %s is in white list, skip", j3Var);
                } else {
                    b();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(y5Var2.field_pkgPath);
                    String str = z7VarA.f199965f;
                    if (str != null) {
                        String strK = com.tencent.mm.vfs.e8.k(str, false, false);
                        if (!str.equals(strK)) {
                            z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                    long j16 = 0;
                    if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                        j16 = x1VarM.f199921e;
                    }
                    if (timeUnit.toSeconds(j16) < jI1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processEncrypted, delete record(%s %d %d)", y5Var2.field_appId, Integer.valueOf(y5Var2.field_type), Integer.valueOf(y5Var2.field_version));
                        ((z5) com.tencent.mm.plugin.appbrand.app.h9.Ma(z5.class)).delete(y5Var2, new String[0]);
                        com.tencent.mm.vfs.w6.f(y5Var2.field_pkgPath);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.q3.g():void");
    }

    public final void h() {
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.plugin.appbrand.page.lb.f81744c.c());
        if (!r6Var.m() || !r6Var.w()) {
            r6Var.l();
            return;
        }
        com.tencent.mm.vfs.r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE == null || r6VarArrE.length == 0) {
            r6Var.l();
            return;
        }
        HashMap map = new HashMap();
        for (com.tencent.mm.vfs.r6 r6Var2 : r6VarArrE) {
            String[] strArrSplit = r6Var2.getName().split(Pattern.quote("-"));
            if (strArrSplit == null || strArrSplit.length < 2) {
                com.tencent.mm.vfs.w6.h(r6Var2.o());
                com.tencent.mm.vfs.w6.g(r6Var2.o(), true);
            } else {
                String str = strArrSplit[0];
                if (BuildConfig.INSTALL_TYPE.equals(str)) {
                    str = "@LibraryAppId";
                }
                int iO = com.tencent.mm.sdk.platformtools.x8.O(ym5.l.s(strArrSplit[1], 1), 0);
                int[] iArrO = (int[]) map.get(str);
                if (iArrO == null) {
                    iArrO = h7.f71175c ? h7.f71173a.o(true) : com.tencent.mm.plugin.appbrand.app.h9.ga().B(str);
                    if (iArrO == null) {
                        iArrO = new int[]{0};
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processExpiredWebViewCodeCache, select_versionArray(%s), get(%s)", str, ym5.a.c(iArrO, "-1"));
                    map.put(str, iArrO);
                }
                if (!ym5.a.a(iArrO, iO)) {
                    com.tencent.mm.vfs.w6.h(r6Var2.o());
                    com.tencent.mm.vfs.w6.g(r6Var2.o(), true);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processExpiredWebViewCodeCache, file(%s) deleted", r6Var2.o());
                }
            }
        }
    }

    public final void i() throws InterruptedException {
        b();
        com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        j65.b bVar = null;
        final com.tencent.mm.vfs.z2 z2VarO = b3Var.o(com.tencent.mm.vfs.z7.a("wcf://WxaCodePkgsCache"), null);
        if (z2VarO.a()) {
            Map mapC = b3Var.c();
            com.tencent.mm.vfs.q2 q2Var = z2VarO.f199952a;
            Iterable iterableB = new com.tencent.mm.vfs.h1(q2Var.x(), "${accountOtherList}", "account|accountSalt|accountSd").b(mapC);
            Iterable[] iterableArr = new Iterable[2];
            final boolean z16 = false;
            iterableArr[0] = Collections.singleton(q2Var);
            if (iterableB == null) {
                iterableB = Collections.emptyList();
            }
            iterableArr[1] = iterableB;
            j65.i iVar = new j65.i(iterableArr);
            final HashSet hashSet = new HashSet();
            bVar = new j65.b(iVar, new j65.a() { // from class: com.tencent.mm.vfs.x6$$a
                @Override // j65.a
                public final Iterable a(Object obj) {
                    q2 q2Var2 = (q2) obj;
                    if (!hashSet.add(q2Var2)) {
                        return null;
                    }
                    String str = z2VarO.f199953b;
                    return z16 ? e8.o(q2Var2, str, false, null) : q2Var2.list(str);
                }
            });
        }
        if (bVar != null) {
            Iterator it = bVar.iterator();
            while (it.hasNext()) {
                com.tencent.mm.vfs.x1 x1Var = (com.tencent.mm.vfs.x1) it.next();
                if ("pkg".equals(x1Var.f199917a)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "remove WxaCodePkgsCache path: %b", Boolean.valueOf(x1Var.b(true)));
                }
            }
        }
    }

    public final void j() {
        try {
            ((q11.s) com.tencent.mm.plugin.appbrand.app.h9.Ma(q11.s.class)).a(com.tencent.mm.plugin.appbrand.app.h9.ga());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgCleanupNewLogic", "processPersistentSyncCommands get exception %s", e16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.LinkedList, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.tencent.mm.plugin.appbrand.launching.z4, gl.i2, java.lang.Object] */
    public final void k() {
        String str;
        LinkedList<com.tencent.mm.plugin.appbrand.launching.z4> linkedList = new LinkedList();
        ?? all = ((com.tencent.mm.plugin.appbrand.launching.a5) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.launching.a5.class)).getAll();
        if (all == 0 || all.isClosed()) {
            return;
        }
        try {
            try {
                if (all.moveToFirst()) {
                    do {
                        ?? z4Var = new com.tencent.mm.plugin.appbrand.launching.z4();
                        z4Var.convertFrom(all);
                        linkedList.add(z4Var);
                    } while (all.moveToNext());
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.PkgCleanupNewLogic", e16, "getDevPkgLaunchExtInfoStorage", new Object[0]);
            }
            all.close();
            all = new LinkedList();
            for (com.tencent.mm.plugin.appbrand.launching.z4 z4Var2 : linkedList) {
                String str2 = z4Var2.field_extJson;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && str2.equals("{}"))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processPluginDebug appID(%s) extJson null", z4Var2.field_appId);
                } else {
                    WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoA = h21.d5.a(str2);
                    Objects.requireNonNull(wxaAttributes$WxaVersionInfoA);
                    List<WxaAttributes$WxaPluginCodeInfo> list = wxaAttributes$WxaVersionInfoA.f73029m;
                    if (list != null && list.size() > 0) {
                        for (WxaAttributes$WxaPluginCodeInfo wxaAttributes$WxaPluginCodeInfo : list) {
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(wxaAttributes$WxaPluginCodeInfo.f73019n)) {
                                all.add(wxaAttributes$WxaPluginCodeInfo);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processPluginDebug needKeep provider:%s,versionDesc:%s", wxaAttributes$WxaPluginCodeInfo.f73012d, wxaAttributes$WxaPluginCodeInfo.f73019n);
                            }
                        }
                    }
                }
            }
            LinkedList<x8> linkedList2 = new LinkedList();
            Cursor all2 = ((t8) com.tencent.mm.plugin.appbrand.app.h9.Ma(t8.class)).getAll();
            if (all2 == null || all2.isClosed()) {
                return;
            }
            try {
                try {
                    if (all2.moveToFirst()) {
                        do {
                            x8 x8Var = new x8();
                            x8Var.convertFrom(all2);
                            linkedList2.add(x8Var);
                        } while (all2.moveToNext());
                    }
                } catch (Throwable th6) {
                    all2.close();
                    throw th6;
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.PkgCleanupNewLogic", e17, "getWxaPkgDescIndexedStorage", new Object[0]);
            }
            all2.close();
            for (x8 x8Var2 : linkedList2) {
                String str3 = x8Var2.field_appId;
                Iterator it = all.iterator();
                boolean z16 = false;
                while (true) {
                    str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    WxaAttributes$WxaPluginCodeInfo wxaAttributes$WxaPluginCodeInfo2 = (WxaAttributes$WxaPluginCodeInfo) it.next();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(x8Var2.field_appId) && !com.tencent.mm.sdk.platformtools.x8.K0(wxaAttributes$WxaPluginCodeInfo2.f73012d) && !com.tencent.mm.sdk.platformtools.x8.K0(x8Var2.field_versionDesc) && !com.tencent.mm.sdk.platformtools.x8.K0(wxaAttributes$WxaPluginCodeInfo2.f73019n)) {
                        String str4 = x8Var2.field_appId;
                        String str5 = wxaAttributes$WxaPluginCodeInfo2.f73012d;
                        String string = null;
                        if (com.tencent.mm.sdk.platformtools.x8.K0(null)) {
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(str5);
                            sb6.append(com.tencent.mm.sdk.platformtools.x8.K0(ModulePkgInfo.PLUGIN_CODE) ? "" : "$__PLUGINCODE__");
                            string = sb6.toString();
                        }
                        if (str4.equals(string) && x8Var2.field_versionDesc.equals(wxaAttributes$WxaPluginCodeInfo2.f73019n)) {
                            z16 = true;
                        }
                    }
                }
                if (!z16) {
                    k3.b(x8Var2.field_pkgPath);
                    boolean zDelete = ((t8) com.tencent.mm.plugin.appbrand.app.h9.Ma(t8.class)).delete(x8Var2, new String[0]);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(x8Var2.field_appId) && x8Var2.field_appId.contains("$")) {
                        str = x8Var2.field_appId.split(Pattern.quote("$"))[0];
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "processPluginDebug no need keep dev plugin provider:%s,pkgPath:%s,deletePkgRecord:%b,deletePluginContactRecord:%b", str, x8Var2.field_pkgPath, Boolean.valueOf(zDelete), Boolean.valueOf(((com.tencent.mm.plugin.appbrand.launching.ua) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.launching.ua.class)).x0(str, x8Var2.field_versionDesc)));
                }
            }
        } catch (Throwable th7) {
            all.close();
            throw th7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:234:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x03e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(java.util.List r22) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1159
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.q3.l(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:209:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01a0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m() {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.q3.m():void");
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.tencent.mm.plugin.appbrand.app.h9.ga() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgCleanupNewLogic", "run() entered but storage not ready", null);
            return;
        }
        this.f71514d.set(false);
        try {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1007, 1);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.PkgCleanupNewLogic", th6, "cleanup start report", new Object[0]);
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((CopyOnWriteArrayList) this.f71515e).iterator();
            if (it.hasNext()) {
                s.e.a(it.next());
                throw null;
            }
            d(arrayList);
            k();
            e();
            g();
            i();
            l(arrayList);
            f(arrayList);
            m();
            h();
            j();
            c(arrayList);
            a();
            h7.f71173a.s();
        } catch (InterruptedException e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "interrupted %s", Log.getStackTraceString(e16));
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.PkgCleanupNewLogic", th7, "process occur exception", new Object[0]);
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupNewLogic", "run() cost %dms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }
}
