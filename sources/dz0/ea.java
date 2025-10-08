package dz0;

import android.text.TextUtils;
import b94.l3;
import b94.n3;
import bv4.n0;
import com.tencent.pigeon.data_report.FlutterDataReportFlutter;
import com.tencent.pigeon.data_report.FlutterDataReportHost;
import com.tencent.pigeon.data_report.ReportPageInfo;
import com.tencent.pigeon.data_report.ReportRouteRule;
import f74.k8;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import urgen.ur_0025.UR_5769;
import vj.i9;
import vj.m8;
import ym5.l;

/* loaded from: classes11.dex */
public final class ea implements FlutterPlugin, FlutterDataReportHost, rq1.f {

    /* renamed from: d, reason: collision with root package name */
    public FlutterDataReportFlutter f217157d;

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(str, "biz_in") || TextUtils.equals(str, "biz_out") || TextUtils.equals(str, "session_in") || TextUtils.equals(str, "session_out") || TextUtils.equals(str, "page_in") || TextUtils.equals(str, "page_out");
    }

    public void b(String action, Map params) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(params, "params");
        FlutterDataReportFlutter flutterDataReportFlutter = this.f217157d;
        if (flutterDataReportFlutter != null) {
            flutterDataReportFlutter.onNativeAction(action, params, da.f217132d);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FlutterDataReportHost.Companion companion = FlutterDataReportHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterDataReportHost.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f217157d = new FlutterDataReportFlutter(binaryMessenger2, null, 2, null);
        com.tencent.mm.plugin.datareport.flutter.e eVar = (com.tencent.mm.plugin.datareport.flutter.e) ((rq1.e) bv4.n0.c(rq1.e.class));
        eVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Amoeba.FlutterDataReportService", "[attachedFlutterEngine] listener : " + this, null);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) eVar.f91332e;
        if (!copyOnWriteArrayList.contains(this)) {
            copyOnWriteArrayList.add(this);
        }
        lr1.g.f299316i.k(eVar);
        tr1.a.b().a(eVar);
        nr1.d dVar = nr1.d.f313412d;
        CopyOnWriteArrayList copyOnWriteArrayList2 = nr1.d.f313413e;
        if (!copyOnWriteArrayList2.contains(eVar)) {
            copyOnWriteArrayList2.add(eVar);
        }
        eVar.f91333f.alive();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FlutterDataReportHost.Companion companion = FlutterDataReportHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterDataReportHost.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f217157d = null;
        com.tencent.mm.plugin.datareport.flutter.e eVar = (com.tencent.mm.plugin.datareport.flutter.e) ((rq1.e) bv4.n0.c(rq1.e.class));
        eVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Amoeba.FlutterDataReportService", "[detachedFlutterEngine] listener : " + this, null);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) eVar.f91332e;
        copyOnWriteArrayList.remove(this);
        if (copyOnWriteArrayList.isEmpty()) {
            ((ConcurrentHashMap) eVar.f91331d).clear();
            lr1.g gVar = lr1.g.f299316i;
            List list = lr1.g.f299320p;
            synchronized (list) {
                ((ArrayList) list).remove(eVar);
            }
            tr1.a.b().getClass();
            ((CopyOnWriteArrayList) tr1.a.f366726d).remove(eVar);
            nr1.d.f313413e.remove(eVar);
            eVar.f91333f.dead();
        }
    }

    @Override // com.tencent.pigeon.data_report.FlutterDataReportHost
    public void reportAllOutEvent(final long j16, final long j17, final String eventId, final String pageName, Map params, ReportPageInfo sourcePageInfo) {
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(pageName, "pageName");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(sourcePageInfo, "sourcePageInfo");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(ph5.c1.q(params));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, Object> pageParams = sourcePageInfo.getPageParams();
        if (pageParams != null) {
            for (Map.Entry<String, Object> entry : pageParams.entrySet()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap2.put("page_id", sourcePageInfo.getPageId());
        linkedHashMap2.put("page_name", sourcePageInfo.getPageName());
        linkedHashMap.put("source_page", linkedHashMap2);
        final com.tencent.mm.plugin.datareport.flutter.e eVar = (com.tencent.mm.plugin.datareport.flutter.e) ((rq1.e) bv4.n0.c(rq1.e.class));
        eVar.getClass();
        zr1.i.b(new Runnable() { // from class: com.tencent.mm.plugin.datareport.flutter.e$$b
            @Override // java.lang.Runnable
            public final void run() {
                e eVar2 = eVar;
                eVar2.getClass();
                HashMap map = new HashMap(eVar2.da(linkedHashMap));
                map.put("page_id", Long.valueOf(j17));
                map.put("page_name", pageName);
                ((x84.f) ((m8) n0.c(m8.class))).getClass();
                l3 l3VarIa = ((k8) ((i9) n0.c(i9.class))).Ia();
                map.put("exploresessions", l3VarIa != null ? x84.f.ma(UR_5769.UR_F05B(((n3) l3VarIa).getCppPointer())) : null);
                vr1.d.a().d(eventId, j16, map);
            }
        });
    }

    @Override // com.tencent.pigeon.data_report.FlutterDataReportHost
    public void reportCustomCgiEvent(long j16, String eventId, Map params, long j17, boolean z16, ReportPageInfo curPageInfo, ReportPageInfo sourcePageInfo) {
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(curPageInfo, "curPageInfo");
        kotlin.jvm.internal.o.g(sourcePageInfo, "sourcePageInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(params);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, Object> pageParams = curPageInfo.getPageParams();
        if (pageParams != null) {
            for (Map.Entry<String, Object> entry : pageParams.entrySet()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap2.put("page_id", curPageInfo.getPageId());
        linkedHashMap2.put("page_name", curPageInfo.getPageName());
        linkedHashMap.put("cur_page", linkedHashMap2);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Map<String, Object> pageParams2 = sourcePageInfo.getPageParams();
        if (pageParams2 != null) {
            for (Map.Entry<String, Object> entry2 : pageParams2.entrySet()) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        linkedHashMap3.put("page_id", sourcePageInfo.getPageId());
        linkedHashMap3.put("page_name", sourcePageInfo.getPageName());
        if (a(eventId)) {
            linkedHashMap.put("source_page", linkedHashMap3);
        } else {
            linkedHashMap2.put("source_page", linkedHashMap3);
        }
        ((com.tencent.mm.plugin.datareport.flutter.e) ((rq1.e) bv4.n0.c(rq1.e.class))).fa(j16, eventId, linkedHashMap, j17, Boolean.valueOf(z16));
    }

    @Override // com.tencent.pigeon.data_report.FlutterDataReportHost
    public void reportCustomEvent(long j16, String eventId, Map params, long j17, ReportPageInfo curPageInfo, ReportPageInfo sourcePageInfo) {
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(curPageInfo, "curPageInfo");
        kotlin.jvm.internal.o.g(sourcePageInfo, "sourcePageInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(params);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, Object> pageParams = curPageInfo.getPageParams();
        if (pageParams != null) {
            for (Map.Entry<String, Object> entry : pageParams.entrySet()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap2.put("page_id", curPageInfo.getPageId());
        linkedHashMap2.put("page_name", curPageInfo.getPageName());
        linkedHashMap.put("cur_page", linkedHashMap2);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Map<String, Object> pageParams2 = sourcePageInfo.getPageParams();
        if (pageParams2 != null) {
            for (Map.Entry<String, Object> entry2 : pageParams2.entrySet()) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        linkedHashMap3.put("page_id", sourcePageInfo.getPageId());
        linkedHashMap3.put("page_name", sourcePageInfo.getPageName());
        if (a(eventId)) {
            linkedHashMap.put("source_page", linkedHashMap3);
        } else {
            linkedHashMap2.put("source_page", linkedHashMap3);
        }
        com.tencent.mm.plugin.datareport.flutter.e eVar = (com.tencent.mm.plugin.datareport.flutter.e) ((rq1.e) bv4.n0.c(rq1.e.class));
        eVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Amoeba.FlutterDataReportService", "[reportCustomEvent] eventId : ".concat(eventId), null);
        kq1.a.ya().lc(eventId, eVar.da(linkedHashMap), (int) j17);
    }

    @Override // com.tencent.pigeon.data_report.FlutterDataReportHost
    public void reportStandardPageEvent(final long j16, final String eventId, long j17, long j18, final String pageName, Map params, List routeRules, ReportPageInfo sourcePageInfo) {
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(pageName, "pageName");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(routeRules, "routeRules");
        kotlin.jvm.internal.o.g(sourcePageInfo, "sourcePageInfo");
        final ArrayList arrayList = new ArrayList();
        Iterator it = routeRules.iterator();
        while (it.hasNext()) {
            ReportRouteRule reportRouteRule = (ReportRouteRule) it.next();
            sq1.d dVar = new sq1.d();
            Long routeType = reportRouteRule.getRouteType();
            boolean zBooleanValue = false;
            dVar.f357940a = routeType != null ? (int) routeType.longValue() : 0;
            Long routeRule = reportRouteRule.getRouteRule();
            dVar.f357941b = routeRule != null ? (int) routeRule.longValue() : 0;
            Boolean boolIsBatchReport = reportRouteRule.isBatchReport();
            if (boolIsBatchReport != null) {
                zBooleanValue = boolIsBatchReport.booleanValue();
            }
            dVar.f357943d = zBooleanValue;
            arrayList.add(dVar);
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(params);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, Object> pageParams = sourcePageInfo.getPageParams();
        if (pageParams != null) {
            for (Map.Entry<String, Object> entry : pageParams.entrySet()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap2.put("page_id", sourcePageInfo.getPageId());
        linkedHashMap2.put("page_name", sourcePageInfo.getPageName());
        linkedHashMap.put("source_page", linkedHashMap2);
        final int i16 = (int) j18;
        final com.tencent.mm.plugin.datareport.flutter.e eVar = (com.tencent.mm.plugin.datareport.flutter.e) ((rq1.e) bv4.n0.c(rq1.e.class));
        eVar.getClass();
        if (TextUtils.isEmpty(eventId)) {
            return;
        }
        if (!TextUtils.isEmpty(pageName) || i16 > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Amoeba.FlutterDataReportService", "[reportStandardPageEvent] pageName : " + pageName + ", pageId : " + i16 + ", eventId : " + eventId, null);
            zr1.i.f447207b.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.datareport.flutter.e$$c
                /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00be  */
                /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 333
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.datareport.flutter.e$$c.run():void");
                }
            }, 500L);
        }
    }

    @Override // com.tencent.pigeon.data_report.FlutterDataReportHost
    public void reportStandardViewEvent(final long j16, final String eventId, final String viewId, Map params, List routeRules, ReportPageInfo curPageInfo, ReportPageInfo sourcePageInfo) {
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(routeRules, "routeRules");
        kotlin.jvm.internal.o.g(curPageInfo, "curPageInfo");
        kotlin.jvm.internal.o.g(sourcePageInfo, "sourcePageInfo");
        final ArrayList arrayList = new ArrayList();
        Iterator it = routeRules.iterator();
        while (it.hasNext()) {
            ReportRouteRule reportRouteRule = (ReportRouteRule) it.next();
            sq1.d dVar = new sq1.d();
            Long routeType = reportRouteRule.getRouteType();
            boolean zBooleanValue = false;
            dVar.f357940a = routeType != null ? (int) routeType.longValue() : 0;
            Long routeRule = reportRouteRule.getRouteRule();
            dVar.f357941b = routeRule != null ? (int) routeRule.longValue() : 0;
            Boolean boolIsBatchReport = reportRouteRule.isBatchReport();
            if (boolIsBatchReport != null) {
                zBooleanValue = boolIsBatchReport.booleanValue();
            }
            dVar.f357943d = zBooleanValue;
            arrayList.add(dVar);
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(params);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, Object> pageParams = curPageInfo.getPageParams();
        if (pageParams != null) {
            for (Map.Entry<String, Object> entry : pageParams.entrySet()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap2.put("page_id", curPageInfo.getPageId());
        linkedHashMap2.put("page_name", curPageInfo.getPageName());
        linkedHashMap.put("cur_page", linkedHashMap2);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Map<String, Object> pageParams2 = sourcePageInfo.getPageParams();
        if (pageParams2 != null) {
            for (Map.Entry<String, Object> entry2 : pageParams2.entrySet()) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        linkedHashMap3.put("page_id", sourcePageInfo.getPageId());
        linkedHashMap3.put("page_name", sourcePageInfo.getPageName());
        linkedHashMap2.put("source_page", linkedHashMap3);
        final com.tencent.mm.plugin.datareport.flutter.e eVar = (com.tencent.mm.plugin.datareport.flutter.e) ((rq1.e) bv4.n0.c(rq1.e.class));
        eVar.getClass();
        if (TextUtils.isEmpty(eventId) || TextUtils.isEmpty(viewId)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Amoeba.FlutterDataReportService", "[reportStandardViewEvent] viewId : " + viewId + ", eventId : " + eventId, null);
        if (arrayList.size() <= 0) {
            return;
        }
        zr1.i.b(new Runnable() { // from class: com.tencent.mm.plugin.datareport.flutter.e$$e
            @Override // java.lang.Runnable
            public final void run() {
                zq1.f fVar;
                String str = eventId;
                long j17 = j16;
                List list = arrayList;
                e eVar2 = eVar;
                eVar2.getClass();
                boolean zC = l.c(str, "view_clk");
                String str2 = viewId;
                if (zC && (fVar = kq1.a.ya().f293567m) != null) {
                    fVar.f446984h = str2;
                    fVar.f446985i = j17;
                }
                HashMap map = new HashMap(eVar2.da(linkedHashMap));
                map.put("view_id", str2);
                kq1.a.ya().Vc(j17, str, map, list);
            }
        });
    }
}
