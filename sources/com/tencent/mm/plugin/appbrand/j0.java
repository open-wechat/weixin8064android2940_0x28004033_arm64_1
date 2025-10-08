package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@cv4.b
/* loaded from: classes8.dex */
public final class j0 extends bv4.w implements yr.k3 {

    /* renamed from: d */
    public static final g0 f74028d = new g0(null);

    /* renamed from: e */
    public static final String f74029e = "_1123949441_";

    /* renamed from: f */
    public static final String f74030f = "snapshot";

    public static final List da() {
        LinkedHashMap linkedHashMap;
        g0 g0Var;
        g0 g0Var2 = f74028d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "start calculate appbrand storage usage", null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        df dfVar = new df(f0.f73616d);
        List listG = g0Var2.g();
        String strJ = rg0.j1.b().j();
        if (strJ == null || strJ.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "uin value is invaild", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "prepare to flush mess info column", null);
            com.tencent.mm.plugin.appbrand.appusage.d2 d2Var = (com.tencent.mm.plugin.appbrand.appusage.d2) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appusage.d2.class);
            if (d2Var != null) {
                d2Var.x0();
            }
            pc pcVar = h0.f73812a;
            pcVar.getClass();
            HashMap map = new HashMap();
            if (com.tencent.mm.plugin.appbrand.app.h9.ga() == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgCalculateLogic", "run() entered but storage not ready", null);
            } else {
                pcVar.f82223a.set(false);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                try {
                    List listD = pcVar.d();
                    pcVar.b(map, listD);
                    pcVar.a(map, listD);
                } catch (InterruptedException e16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCalculateLogic", "interrupted %s", Log.getStackTraceString(e16));
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgCalculateLogic", "calculate occur exception %s", th6);
                } finally {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCalculateLogic", "run() cost %dms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(ph5.b1.c(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap2.put(entry.getKey(), Integer.valueOf(((sc) entry.getValue()).f83367b));
            }
            List listA = com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().a();
            ArrayList arrayList = new ArrayList(ph5.d0.q(listA, 10));
            Iterator it = ((ArrayList) listA).iterator();
            while (it.hasNext()) {
                arrayList.add(((com.tencent.luggage.sdk.processes.s) it.next()).f29200a);
            }
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            try {
                Iterator it5 = ((ArrayList) listG).iterator();
                while (it5.hasNext()) {
                    h21.b5 b5Var = (h21.b5) it5.next();
                    pcVar.c();
                    String str = b5Var.field_appId;
                    kotlin.jvm.internal.o.d(strJ);
                    kotlin.jvm.internal.o.d(str);
                    long jB = g0Var2.b(strJ, str, Boolean.TRUE) + g0Var2.c(strJ, str);
                    if (linkedHashMap2.containsKey(str)) {
                        linkedHashMap = linkedHashMap2;
                        g0Var = g0Var2;
                        long jIntValue = jB + (((Integer) linkedHashMap2.get(str)) != null ? r10.intValue() : 0);
                        if (jIntValue != 0) {
                            String field_brandIconURL = b5Var.field_brandIconURL;
                            kotlin.jvm.internal.o.f(field_brandIconURL, "field_brandIconURL");
                            String field_nickname = b5Var.field_nickname;
                            kotlin.jvm.internal.o.f(field_nickname, "field_nickname");
                            dfVar.add(new com.tencent.mm.plugin.appbrand.appstorage.l0(str, field_brandIconURL, field_nickname, jIntValue, Boolean.valueOf(arrayList.contains(str))));
                        }
                    } else {
                        linkedHashMap = linkedHashMap2;
                        g0Var = g0Var2;
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandFileCleaner", "find wxapkg record, but no pkg file, appId: " + str, null);
                    }
                    g0Var2 = g0Var;
                    linkedHashMap2 = linkedHashMap;
                }
            } catch (InterruptedException e17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "getAllAppBrandStorageInfo interrupted %s", Log.getStackTraceString(e17));
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFileCleaner", "getAllAppBrandStorageInfo process occur exception %s", th7);
            } finally {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "getAllAppBrandStorageInfo cost %dms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "calculate appbrand storage usage time cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms, record: " + dfVar.size(), null);
        }
        return dfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa(java.lang.String r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.j0.aa(java.lang.String, boolean):void");
    }
}
