package js0;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b
/* loaded from: classes6.dex */
public final class o7 extends bv4.w implements zj0.m0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f283665d = "MicroMsg.MJTimeCostReporterFeatureService";

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f283666e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f283667f = new ConcurrentHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final String f283668g = "|";

    public void aa(Map params, String eventName, String str) {
        Object objPutIfAbsent;
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        ConcurrentHashMap concurrentHashMap = this.f283667f;
        String strDa = da(eventName, str);
        Object linkedHashMap = concurrentHashMap.get(strDa);
        if (linkedHashMap == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(strDa, (linkedHashMap = new LinkedHashMap()))) != null) {
            linkedHashMap = objPutIfAbsent;
        }
        ((Map) linkedHashMap).putAll(params);
    }

    public final String da(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + this.f283668g + str2;
    }

    public void fa(String eventName, String str) {
        kotlin.jvm.internal.o.g(eventName, "eventName");
        this.f283666e.put(da(eventName, str), Long.valueOf(System.currentTimeMillis()));
    }

    public void ga(String eventName, String str, String str2, Map map) {
        Object objPutIfAbsent;
        kotlin.jvm.internal.o.g(eventName, "eventName");
        String strDa = da(eventName, str);
        ConcurrentHashMap concurrentHashMap = this.f283666e;
        Long l16 = (Long) concurrentHashMap.get(strDa);
        String str3 = this.f283665d;
        if (l16 == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str3, "Event " + strDa + " was not started", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l16.longValue();
        ConcurrentHashMap concurrentHashMap2 = this.f283667f;
        Object linkedHashMap = concurrentHashMap2.get(strDa);
        if (linkedHashMap == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(strDa, (linkedHashMap = new LinkedHashMap()))) != null) {
            linkedHashMap = objPutIfAbsent;
        }
        Map map2 = (Map) linkedHashMap;
        if (map != null) {
            map2.putAll(map);
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapC = kotlin.jvm.internal.m0.c(ph5.c1.k(new oh5.l("view_id", eventName), new oh5.l("time_cost", Long.valueOf(jCurrentTimeMillis))));
        if (str2 != null) {
            mapC.put("end_reason", str2);
        }
        mapC.putAll(map2);
        com.tencent.mm.sdk.platformtools.m2.j(str3, "reportTimeCostEvent: eventName=" + eventName + ", timeCost=" + jCurrentTimeMillis + ", reportingParams=" + mapC, null);
        ((kq1.a) vVar).Qb(eventName, null, mapC, 6, false);
        concurrentHashMap.remove(strDa);
        concurrentHashMap2.remove(strDa);
    }

    public void ma(String eventName, Map map) {
        kotlin.jvm.internal.o.g(eventName, "eventName");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapC = kotlin.jvm.internal.m0.c(ph5.c1.k(new oh5.l("view_id", eventName)));
        if (map != null) {
            mapC.putAll(map);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f283665d, "reportEvent: eventName=" + eventName + ", reportingParams=" + mapC, null);
        ((kq1.a) vVar).Qb(eventName, null, mapC, 6, false);
    }
}
