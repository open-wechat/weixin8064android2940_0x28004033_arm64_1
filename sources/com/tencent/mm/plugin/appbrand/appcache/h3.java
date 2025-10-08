package com.tencent.mm.plugin.appbrand.appcache;

import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f71170d = new AtomicBoolean();

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long j16;
        Iterator it;
        this.f71170d.set(false);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.tencent.mm.plugin.appbrand.appusage.d2 d2Var = (com.tencent.mm.plugin.appbrand.appusage.d2) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appusage.d2.class);
        if (d2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "prepare to run clean up logic, but storage is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "prepare to flush mess info column", null);
        d2Var.x0();
        HashMap map = new HashMap();
        int i16 = AppBrandGlobalSystemConfig.b().f72789o;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "signle wxa file storage clean mb threshold: " + i16, null);
        ArrayList arrayList = new ArrayList();
        String str = String.format(Locale.US, "select %s from %s where %s > %d", Arrays.copyOf(new Object[]{"appId", "AppBrandMessInfoRecord", "maxFileStorageSize", Integer.valueOf(i16)}, 4));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Cursor cursorRawQuery = d2Var.rawQuery(str, new String[0]);
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        arrayList.add(cursorRawQuery.getString(0));
                    } while (cursorRawQuery.moveToNext());
                }
                ai5.b.a(cursorRawQuery, null);
            } finally {
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "prepare to calculate total file size", null);
        Iterator it5 = arrayList.iterator();
        long jLongValue = 0;
        while (it5.hasNext()) {
            String str2 = (String) it5.next();
            long jD = com.tencent.mm.plugin.appbrand.j0.f74028d.d(str2, Boolean.FALSE);
            map.put(str2, Long.valueOf(jD));
            jLongValue += jD;
        }
        int i17 = AppBrandGlobalSystemConfig.b().f72790p;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "global wxa file storage clean mb threshold: " + i17, null);
        long j17 = (long) 1024;
        long j18 = ((long) i17) * j17 * j17;
        StringBuilder sb6 = new StringBuilder("current total byte file size: ");
        sb6.append(jLongValue);
        sb6.append(", global wxa file storage clean byte threshold: ");
        sb6.append(j18);
        sb6.append(", large than targetMaxStorageSize: ");
        sb6.append(jLongValue >= j18);
        sb6.append(", storage usage map size: ");
        sb6.append(map.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", sb6.toString(), null);
        if (jLongValue < j18 || !(!map.isEmpty())) {
            j16 = jElapsedRealtime;
        } else {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            j16 = jElapsedRealtime;
            long j19 = j18 / 2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "execute file clean", null);
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator it6 = map.entrySet().iterator();
            while (it6.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it6.next()).getKey());
            }
            String strJ = rg0.j1.b().j();
            if (strJ == null || strJ.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "uin value is invaild", null);
            } else {
                com.tencent.mm.plugin.appbrand.appusage.d2 d2Var2 = (com.tencent.mm.plugin.appbrand.appusage.d2) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appusage.d2.class);
                if (d2Var2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "prepare to execute file clean logic, but storage is null", null);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    StringBuilder sb7 = new StringBuilder();
                    Iterator it7 = arrayList2.iterator();
                    while (it7.hasNext()) {
                        String str3 = (String) it7.next();
                        sb7.append("'");
                        sb7.append(str3);
                        sb7.append("',");
                    }
                    if (sb7.length() > 0) {
                        sb7.setLength(sb7.length() - 1);
                    }
                    String str4 = String.format(Locale.US, "select attributes.appId from %s as duplicate left join %s as attributes on duplicate.username = attributes.username where attributes.appId in (%s) order by duplicate.%s ASC", Arrays.copyOf(new Object[]{"AppBrandAppLaunchUsernameDuplicateRecord2", "WxaAttributesTable", sb7.toString(), gl.d4.COL_UPDATETIME}, 4));
                    kotlin.jvm.internal.o.f(str4, "format(...)");
                    cursorRawQuery = d2Var2.rawQuery(str4, new String[0]);
                    if (cursorRawQuery != null) {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                do {
                                    arrayList3.add(cursorRawQuery.getString(0));
                                } while (cursorRawQuery.moveToNext());
                            }
                            ai5.b.a(cursorRawQuery, null);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "get app id list finished", null);
                    List listA = com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().a();
                    ArrayList arrayList4 = new ArrayList(ph5.d0.q(listA, 10));
                    Iterator it8 = ((ArrayList) listA).iterator();
                    while (it8.hasNext()) {
                        arrayList4.add(((com.tencent.luggage.sdk.processes.s) it8.next()).f29200a);
                    }
                    c cVar = ((e) ((com.tencent.mm.plugin.appbrand.service.f4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.f4.class))).f71121d;
                    kotlin.jvm.internal.o.f(cVar, "getAppBrandFileCleanManager(...)");
                    synchronized (cVar.f71083a) {
                        cVar.f71084b = new ArrayList(arrayList3);
                    }
                    Iterator it9 = arrayList3.iterator();
                    while (true) {
                        if (it9.hasNext()) {
                            String str5 = (String) it9.next();
                            if (map.containsKey(str5)) {
                                it = it9;
                                if (arrayList4.contains(str5)) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "kill mini program appId: " + str5, null);
                                    com.tencent.luggage.sdk.processes.r.u(com.tencent.mm.plugin.appbrand.task.s0.f83978h.a(), str5, 0, false, 6, null);
                                }
                                com.tencent.mm.plugin.appbrand.g0 g0Var = com.tencent.mm.plugin.appbrand.j0.f74028d;
                                kotlin.jvm.internal.o.d(strJ);
                                g0Var.e(strJ, str5, Boolean.TRUE);
                                cVar.a(str5);
                                Long l16 = (Long) map.get(str5);
                                jLongValue -= l16 != null ? l16.longValue() : 0L;
                                if (jLongValue <= j19) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "file cleanup finish, size after clean: " + jLongValue, null);
                                    cVar.b();
                                    break;
                                }
                            } else {
                                it = it9;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "pre delete appId: " + str5 + ", but not found in info map", null);
                            }
                            it9 = it;
                        } else if (jLongValue > j19) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "clean appbrand which not in duplicate", null);
                            Iterator it10 = arrayList2.iterator();
                            while (it10.hasNext()) {
                                String str6 = (String) it10.next();
                                if (!arrayList3.contains(str6)) {
                                    com.tencent.mm.plugin.appbrand.g0 g0Var2 = com.tencent.mm.plugin.appbrand.j0.f74028d;
                                    kotlin.jvm.internal.o.d(strJ);
                                    g0Var2.e(strJ, str6, Boolean.TRUE);
                                    cVar.a(str6);
                                    Long l17 = (Long) map.get(str6);
                                    jLongValue -= l17 != null ? l17.longValue() : 0L;
                                    if (jLongValue <= j19) {
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "appId not in duplicate cleanup finish, size after clean: " + jLongValue, null);
                                        cVar.b();
                                        break;
                                    }
                                }
                            }
                            cVar.b();
                        } else {
                            cVar.b();
                        }
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "clean finish, cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime2) + "ms", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandDataCleanupLogic", "run() cost " + (SystemClock.elapsedRealtime() - j16) + "ms", null);
    }
}
