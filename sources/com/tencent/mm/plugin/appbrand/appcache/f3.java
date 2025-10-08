package com.tencent.mm.plugin.appbrand.appcache;

import android.database.Cursor;
import com.tencent.mm.autogen.mmdata.rpt.WeAppExpireCleanReportStruct;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import nt0.kc;

/* loaded from: classes8.dex */
public final class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f71137d = new AtomicBoolean();

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, InvocationTargetException {
        int i16;
        String str;
        LinkedList linkedList;
        long j16;
        Iterator it;
        long j17;
        long j18;
        Long lValueOf;
        HashMap map;
        HashMap map2;
        Cursor cursorA;
        long jSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_expired_cleanup_time, 0) * 86400;
        long j19 = AppBrandGlobalSystemConfig.b().N.f72830e;
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_expired_cleanup_enable, 0) == 1;
        long j26 = z2.f71686a;
        if (j26 > 0) {
            z16 = true;
            jSa = j26;
            j19 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExpiredAppBrandCleanupLogic", "expiredTime: " + jSa + " seconds, expiredCleanupEnable: " + z16, null);
        if (jSa <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder();
        sb6.append("launchAppTime > 0 and launchAppTime < " + (kc.e() - jSa));
        String str2 = String.format(Locale.US, "select %s from %s left join %s on %s where %s order by %s", Arrays.copyOf(new Object[]{"WxaAttributesTable.appId,WxaAttributesTable.nickname,case when WxaAttributesTable.lastLaunchAppTime > 0 then WxaAttributesTable.lastLaunchAppTime else AppBrandLauncherLayoutItem.updateTime end as launchAppTime,WxaAttributesTable.appInfo,AppBrandLauncherLayoutItem.versionType", "WxaAttributesTable", "AppBrandLauncherLayoutItem", "WxaAttributesTable.username = AppBrandLauncherLayoutItem.brandId", sb6.toString(), "launchAppTime"}, 6));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        yy0.k0 k0VarSa = com.tencent.mm.plugin.appbrand.app.h9.sa();
        if (k0VarSa != null && (cursorA = k0VarSa.a(str2, new String[0], 0)) != null) {
            try {
                if (cursorA.moveToFirst()) {
                    do {
                        String string = cursorA.getString(0);
                        cursorA.getString(1);
                        cursorA.getLong(2);
                        h21.p4 p4VarA = h21.p4.a(cursorA.getString(3));
                        boolean zC = p4VarA != null ? p4VarA.c() : false;
                        int i17 = p4VarA != null ? p4VarA.f258291d : 0;
                        int i18 = cursorA.getInt(4);
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(string) && !zC && !kotlin.jvm.internal.o.b("@LibraryAppId", string)) {
                            kotlin.jvm.internal.o.d(string);
                            arrayList.add(new a3(string, i18, i17));
                        }
                    } while (cursorA.moveToNext());
                }
                ai5.b.a(cursorA, null);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(cursorA, th6);
                    throw th7;
                }
            }
        }
        List listA = com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().a();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(listA, 10));
        Iterator it5 = ((ArrayList) listA).iterator();
        while (it5.hasNext()) {
            arrayList2.add(((com.tencent.luggage.sdk.processes.s) it5.next()).f29200a);
        }
        ph5.h0.A(arrayList, new b3(arrayList2));
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.appbrand.service.i5.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.predownload.export.WxaPkgStorageExportServiceImpl");
        List listAa = ((com.tencent.mm.plugin.appbrand.appcache.predownload.export.f1) mVarC).aa();
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(listAa, 10));
        Iterator it6 = listAa.iterator();
        while (it6.hasNext()) {
            arrayList3.add(((com.tencent.mm.plugin.appbrand.appcache.predownload.export.c1) it6.next()).f71383d);
        }
        ph5.h0.A(arrayList, new c3(arrayList3));
        StringBuilder sb7 = new StringBuilder("expiredAppIdLists: ");
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            arrayList4.add(((a3) it7.next()).f71050a);
        }
        sb7.append(arrayList4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExpiredAppBrandCleanupLogic", sb7.toString(), null);
        if (arrayList.isEmpty()) {
            return;
        }
        if (this.f71137d.get()) {
            throw new InterruptedException();
        }
        HashMap map3 = new HashMap();
        Iterator it8 = arrayList.iterator();
        while (it8.hasNext()) {
            a3 a3Var = (a3) it8.next();
            String str3 = a3Var.f71050a;
            if (!map3.containsKey(str3)) {
                z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
                if (z9VarGa != null) {
                    z9VarGa.h(str3);
                    lt4.d0 d0VarI = gl.j0.f250212r.i();
                    d0VarI.f300465d = gl.j0.f250213s.p("'" + str3 + "%'");
                    lt4.g0 g0VarA = d0VarI.a();
                    linkedList = new LinkedList();
                    Cursor cursorJ = z9VarGa.f71696d.j(g0VarA.f300524a, null);
                    if (cursorJ != null) {
                        try {
                            if (cursorJ.moveToFirst()) {
                                do {
                                    w8 w8Var = new w8();
                                    w8Var.convertFrom(cursorJ);
                                    linkedList.add(w8Var);
                                } while (cursorJ.moveToNext());
                            }
                        } finally {
                        }
                    }
                    if (cursorJ != null) {
                        cursorJ.close();
                    }
                } else {
                    linkedList = null;
                }
                if (linkedList == null || linkedList.isEmpty()) {
                    j16 = jSa;
                    map = map3;
                    j18 = j19;
                    it = it8;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExpiredAppBrandCleanupLogic", "delete app: " + str3, null);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Iterator it9 = linkedList.iterator();
                    Iterator it10 = it8;
                    long j27 = 0;
                    while (it9.hasNext()) {
                        Iterator it11 = it9;
                        w8 w8Var2 = (w8) it9.next();
                        String field_appId = w8Var2.field_appId;
                        Iterator it12 = it10;
                        kotlin.jvm.internal.o.f(field_appId, "field_appId");
                        long j28 = jSa;
                        if (!wk5.i0.l(field_appId, "$__PLUGINCODE__", false) && com.tencent.mm.vfs.w6.k(w8Var2.field_pkgPath)) {
                            if (!g0.b(w8Var2.field_debugType) || j19 <= 0) {
                                map2 = map3;
                            } else {
                                HashMap map4 = map3;
                                long millis = TimeUnit.SECONDS.toMillis(com.tencent.mm.sdk.platformtools.x8.i1() - j19);
                                long jM = com.tencent.mm.vfs.w6.m(w8Var2.field_pkgPath);
                                if (jM <= 0 || jM <= millis) {
                                    map2 = map4;
                                } else {
                                    map2 = map4;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExpiredAppBrandCleanupLogic", w8Var2.field_appId + " record not expired, lastModified: " + jM + " mills, minDateToKeep: " + millis + " mills, withoutContactClearSeconds: " + j19 + " seconds", null);
                                }
                            }
                            com.tencent.mm.vfs.x1 x1VarN = com.tencent.mm.vfs.w6.n(w8Var2.field_pkgPath);
                            j27 += x1VarN != null ? x1VarN.f199920d : 0L;
                            if (z16) {
                                com.tencent.mm.vfs.w6.h(w8Var2.field_pkgPath);
                                com.tencent.mm.plugin.appbrand.app.h9.ga().a(w8Var2);
                            }
                        } else {
                            map2 = map3;
                        }
                        it10 = it12;
                        it9 = it11;
                        jSa = j28;
                        map3 = map2;
                    }
                    j16 = jSa;
                    HashMap map5 = map3;
                    it = it10;
                    if (j27 > 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExpiredAppBrandCleanupLogic", "delete pkgSize: " + j27 + " bytes", null);
                        j17 = j27 + 0;
                    } else {
                        j17 = 0;
                    }
                    String strJ = rg0.j1.b().j();
                    com.tencent.mm.plugin.appbrand.g0 g0Var = com.tencent.mm.plugin.appbrand.j0.f74028d;
                    Boolean bool = Boolean.TRUE;
                    long jD = g0Var.d(str3, bool) + ((i11.a) ((h11.k) bv4.n0.c(h11.k.class))).fa(str3);
                    kotlin.jvm.internal.o.d(strJ);
                    Iterable iterableT = com.tencent.mm.vfs.w6.t(new ae.a(strJ, str3).f2570d, true);
                    if (iterableT != null) {
                        Iterator it13 = iterableT.iterator();
                        long j29 = 0;
                        while (it13.hasNext()) {
                            j29 += ((com.tencent.mm.vfs.x1) it13.next()).f199920d;
                            it13 = it13;
                            j19 = j19;
                        }
                        j18 = j19;
                        lValueOf = Long.valueOf(j29);
                    } else {
                        j18 = j19;
                        lValueOf = null;
                    }
                    long jLongValue = jD + (lValueOf != null ? lValueOf.longValue() : 0L);
                    if (jLongValue > 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExpiredAppBrandCleanupLogic", "delete fsSize: " + jLongValue + " bytes", null);
                        j17 += jLongValue;
                        if (z16) {
                            g0Var.e(strJ, str3, bool);
                        }
                    }
                    if (j17 > 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExpiredAppBrandCleanupLogic", "delete totalSize: " + j17 + " bytes, cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", null);
                        a3Var.f71053d = j17;
                        map = map5;
                        map.put(str3, a3Var);
                    } else {
                        map = map5;
                    }
                }
                map3 = map;
                it8 = it;
                jSa = j16;
                j19 = j18;
            }
        }
        long j36 = jSa;
        Collection collectionValues = map3.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        List listQ0 = ph5.n0.Q0(collectionValues);
        if (listQ0.isEmpty()) {
            return;
        }
        WeAppExpireCleanReportStruct weAppExpireCleanReportStruct = new WeAppExpireCleanReportStruct();
        weAppExpireCleanReportStruct.f59329f = listQ0.size();
        Iterator it14 = listQ0.iterator();
        long j37 = 0;
        while (it14.hasNext()) {
            j37 += ((a3) it14.next()).f71053d;
        }
        weAppExpireCleanReportStruct.f59328e = j37;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : listQ0) {
            if (!(((a3) obj).f71052c == 4)) {
                arrayList5.add(obj);
            }
        }
        List listD0 = ph5.n0.D0(arrayList5, new d3());
        weAppExpireCleanReportStruct.f59330g = listD0.size();
        Iterator it15 = listD0.iterator();
        long j38 = 0;
        while (it15.hasNext()) {
            j38 += ((a3) it15.next()).f71053d;
        }
        weAppExpireCleanReportStruct.f59331h = j38;
        int size = listD0.size();
        if (size > 10) {
            size = 10;
        }
        int i19 = 0;
        while (i19 < size) {
            int i26 = i19 + 1;
            switch (i26) {
                case 1:
                    weAppExpireCleanReportStruct.f59334k = weAppExpireCleanReportStruct.b("Top1WeappAppId", ((a3) listD0.get(i19)).f71050a, true);
                    weAppExpireCleanReportStruct.f59335l = ((a3) listD0.get(i19)).f71053d;
                    break;
                case 2:
                    weAppExpireCleanReportStruct.f59336m = weAppExpireCleanReportStruct.b("Top2WeappAppId", ((a3) listD0.get(i19)).f71050a, true);
                    weAppExpireCleanReportStruct.f59337n = ((a3) listD0.get(i19)).f71053d;
                    break;
                case 3:
                    weAppExpireCleanReportStruct.f59338o = weAppExpireCleanReportStruct.b("Top3WeappAppId", ((a3) listD0.get(i19)).f71050a, true);
                    weAppExpireCleanReportStruct.f59339p = ((a3) listD0.get(i19)).f71053d;
                    break;
                case 4:
                    weAppExpireCleanReportStruct.f59340q = weAppExpireCleanReportStruct.b("Top4WeappAppId", ((a3) listD0.get(i19)).f71050a, true);
                    weAppExpireCleanReportStruct.f59341r = ((a3) listD0.get(i19)).f71053d;
                    break;
                case 5:
                    weAppExpireCleanReportStruct.f59342s = weAppExpireCleanReportStruct.b("Top5WeappAppId", ((a3) listD0.get(i19)).f71050a, true);
                    weAppExpireCleanReportStruct.f59343t = ((a3) listD0.get(i19)).f71053d;
                    break;
                case 6:
                    weAppExpireCleanReportStruct.f59344u = weAppExpireCleanReportStruct.b("Top6WeappAppId", ((a3) listD0.get(i19)).f71050a, true);
                    weAppExpireCleanReportStruct.f59345v = ((a3) listD0.get(i19)).f71053d;
                    break;
                case 7:
                    weAppExpireCleanReportStruct.f59346w = weAppExpireCleanReportStruct.b("Top7WeappAppId", ((a3) listD0.get(i19)).f71050a, true);
                    weAppExpireCleanReportStruct.f59347x = ((a3) listD0.get(i19)).f71053d;
                    break;
                case 8:
                    weAppExpireCleanReportStruct.f59348y = weAppExpireCleanReportStruct.b("Top8WeappAppId", ((a3) listD0.get(i19)).f71050a, true);
                    weAppExpireCleanReportStruct.f59349z = ((a3) listD0.get(i19)).f71053d;
                    break;
                case 9:
                    weAppExpireCleanReportStruct.A = weAppExpireCleanReportStruct.b("Top9WeappAppId", ((a3) listD0.get(i19)).f71050a, true);
                    weAppExpireCleanReportStruct.B = ((a3) listD0.get(i19)).f71053d;
                    break;
                case 10:
                    weAppExpireCleanReportStruct.C = weAppExpireCleanReportStruct.b("Top10WeappAppId", ((a3) listD0.get(i19)).f71050a, true);
                    weAppExpireCleanReportStruct.D = ((a3) listD0.get(i19)).f71053d;
                    break;
            }
            i19 = i26;
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : listQ0) {
            if (((a3) obj2).f71052c == 4) {
                arrayList6.add(obj2);
            }
        }
        List listD02 = ph5.n0.D0(arrayList6, new e3());
        weAppExpireCleanReportStruct.f59332i = listD02.size();
        Iterator it16 = listD02.iterator();
        long j39 = 0;
        while (it16.hasNext()) {
            j39 += ((a3) it16.next()).f71053d;
        }
        weAppExpireCleanReportStruct.f59333j = j39;
        int size2 = listD02.size();
        if (size2 > 10) {
            i16 = 0;
            size2 = 10;
        } else {
            i16 = 0;
        }
        while (i16 < size2) {
            int i27 = i16 + 1;
            switch (i27) {
                case 1:
                    weAppExpireCleanReportStruct.E = weAppExpireCleanReportStruct.b("Top1GameAppId", ((a3) listD02.get(i16)).f71050a, true);
                    weAppExpireCleanReportStruct.F = ((a3) listD02.get(i16)).f71053d;
                    break;
                case 2:
                    weAppExpireCleanReportStruct.G = weAppExpireCleanReportStruct.b("Top2GameAppId", ((a3) listD02.get(i16)).f71050a, true);
                    weAppExpireCleanReportStruct.H = ((a3) listD02.get(i16)).f71053d;
                    break;
                case 3:
                    weAppExpireCleanReportStruct.I = weAppExpireCleanReportStruct.b("Top3GameAppId", ((a3) listD02.get(i16)).f71050a, true);
                    weAppExpireCleanReportStruct.f59326J = ((a3) listD02.get(i16)).f71053d;
                    break;
                case 4:
                    weAppExpireCleanReportStruct.K = weAppExpireCleanReportStruct.b("Top4GameAppId", ((a3) listD02.get(i16)).f71050a, true);
                    weAppExpireCleanReportStruct.L = ((a3) listD02.get(i16)).f71053d;
                    break;
                case 5:
                    weAppExpireCleanReportStruct.M = weAppExpireCleanReportStruct.b("Top5GameAppId", ((a3) listD02.get(i16)).f71050a, true);
                    weAppExpireCleanReportStruct.N = ((a3) listD02.get(i16)).f71053d;
                    break;
                case 6:
                    weAppExpireCleanReportStruct.O = weAppExpireCleanReportStruct.b("Top6GameAppId", ((a3) listD02.get(i16)).f71050a, true);
                    weAppExpireCleanReportStruct.P = ((a3) listD02.get(i16)).f71053d;
                    break;
                case 7:
                    weAppExpireCleanReportStruct.Q = weAppExpireCleanReportStruct.b("Top7GameAppId", ((a3) listD02.get(i16)).f71050a, true);
                    weAppExpireCleanReportStruct.R = ((a3) listD02.get(i16)).f71053d;
                    break;
                case 8:
                    weAppExpireCleanReportStruct.S = weAppExpireCleanReportStruct.b("Top8GameAppId", ((a3) listD02.get(i16)).f71050a, true);
                    weAppExpireCleanReportStruct.T = ((a3) listD02.get(i16)).f71053d;
                    break;
                case 9:
                    weAppExpireCleanReportStruct.U = weAppExpireCleanReportStruct.b("Top9GameAppId", ((a3) listD02.get(i16)).f71050a, true);
                    weAppExpireCleanReportStruct.V = ((a3) listD02.get(i16)).f71053d;
                    break;
                case 10:
                    weAppExpireCleanReportStruct.W = weAppExpireCleanReportStruct.b("Top10GameAppId", ((a3) listD02.get(i16)).f71050a, true);
                    weAppExpireCleanReportStruct.X = ((a3) listD02.get(i16)).f71053d;
                    break;
            }
            i16 = i27;
        }
        weAppExpireCleanReportStruct.f59327d = j36 / 86400;
        if (z16) {
            weAppExpireCleanReportStruct.Y = 2L;
            str = "cleanup";
        } else {
            weAppExpireCleanReportStruct.Y = 1L;
            str = "scanned";
        }
        weAppExpireCleanReportStruct.k();
        StringBuilder sb8 = new StringBuilder();
        sb8.append(str);
        sb8.append(" deletedAppSize: ");
        sb8.append(weAppExpireCleanReportStruct.f59328e);
        sb8.append(" bytes, deletedCount: ");
        sb8.append(weAppExpireCleanReportStruct.f59329f);
        sb8.append(", deletedAppIds: ");
        ArrayList arrayList7 = new ArrayList(ph5.d0.q(listQ0, 10));
        Iterator it17 = listQ0.iterator();
        while (it17.hasNext()) {
            arrayList7.add(((a3) it17.next()).f71050a);
        }
        sb8.append(arrayList7);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExpiredAppBrandCleanupLogic", sb8.toString(), null);
    }
}
