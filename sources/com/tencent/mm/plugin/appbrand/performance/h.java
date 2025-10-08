package com.tencent.mm.plugin.appbrand.performance;

import com.tencent.mm.plugin.appbrand.ui.ba;
import com.tencent.mm.plugin.appbrand.ui.fa;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.List;
import nt0.k2;
import zc1.k0;

/* loaded from: classes6.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f82254a = new HashMap();

    public static void a(String str) {
        AppBrandPerformanceManager$SetAppPerformanceModeTask appBrandPerformanceManager$SetAppPerformanceModeTask = new AppBrandPerformanceManager$SetAppPerformanceModeTask();
        appBrandPerformanceManager$SetAppPerformanceModeTask.f82225f = str;
        appBrandPerformanceManager$SetAppPerformanceModeTask.f82226g = false;
        appBrandPerformanceManager$SetAppPerformanceModeTask.d();
    }

    public static boolean b(ge.n nVar, a aVar) {
        if (!m.c().booleanValue()) {
            return false;
        }
        String str = nVar.f70470m;
        StringBuilder sb6 = new StringBuilder();
        List<l> list = m.f82268c;
        synchronized (list) {
            if (list.size() == 0) {
                return true;
            }
            list.size();
            for (l lVar : list) {
                String str2 = lVar.f82259a;
                if (str2 == null) {
                    m2.s("MicroMsg.AppBrandPerformanceTracer", "appid is null, event is %s", lVar.toString());
                } else if (!str2.equals(str)) {
                    m2.s("MicroMsg.AppBrandPerformanceTracer", "event appid is not equal to current appid, cur appId is %s, event is %s", str, lVar.toString());
                } else if (lVar.f82263e < m.f82266a) {
                    m2.s("MicroMsg.AppBrandPerformanceTracer", "event start is less than sAppStartTime, event is %s", str, lVar.toString());
                } else {
                    sb6.append(lVar.toString());
                    sb6.append("\n");
                }
            }
            m.f82268c.clear();
            return m.b(str, sb6.toString());
        }
    }

    public static void c(String str) {
        AppBrandPerformanceManager$SetAppPerformanceModeTask appBrandPerformanceManager$SetAppPerformanceModeTask = new AppBrandPerformanceManager$SetAppPerformanceModeTask();
        appBrandPerformanceManager$SetAppPerformanceModeTask.f82225f = str;
        appBrandPerformanceManager$SetAppPerformanceModeTask.f82226g = true;
        appBrandPerformanceManager$SetAppPerformanceModeTask.d();
    }

    public static void d(ge.n nVar, int i16, long j16) {
        e(nVar, i16, String.format("%d ms", Long.valueOf(j16)));
    }

    public static void e(ge.n nVar, int i16, String str) {
        String str2 = nVar.f70470m;
        fa faVar = nVar.M1;
        if (faVar != null) {
            k0.b(new ba(faVar, i16, str));
            return;
        }
        k2.d().c(str2 + "performance_data", true).i(String.valueOf(i16), str);
    }

    public static boolean f(ge.n nVar) {
        a aVar = (a) nVar.b(a.class);
        return aVar != null && aVar.f82227d;
    }
}
