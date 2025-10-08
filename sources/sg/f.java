package sg;

import com.tencent.matrix.battery.accumulate.AccPowerStats;
import com.tencent.matrix.battery.accumulate.AccProcessStats;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dh.n1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nh.u0;
import nh.w0;
import ph5.n0;
import yg.b3;
import yg.d3;
import yg.o2;
import yg.r1;
import yg.t1;
import yg.x2;

/* loaded from: classes11.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f355734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xg.b f355735e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AccPowerStats f355736f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w0 f355737g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n1 f355738h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o2 o2Var, xg.b bVar, AccPowerStats accPowerStats, w0 w0Var, n1 n1Var) {
        super(0);
        this.f355734d = o2Var;
        this.f355735e = bVar;
        this.f355736f = accPowerStats;
        this.f355737g = w0Var;
        this.f355738h = n1Var;
    }

    @Override // di5.a
    public Object invoke() {
        o2 o2Var = this.f355734d;
        bh.f fVar = ((bh.g) o2Var.f436474a).f15818d;
        boolean z16 = true;
        xg.b bVar = this.f355735e;
        AccPowerStats accPowerStats = this.f355736f;
        if (fVar != null) {
            long j16 = fVar.f15811a;
            double dP = bh.i.p((j16 * 1.0f) / bVar.f423250n, 2);
            m2.j("MicroMsg.PowerAccMonitor", "checkUseful: " + j16 + '/' + bVar.f423250n + '=' + dP, null);
            if (nl.o.d(LiteAppCenter.FRAMEWORK_TYPE_BASE, 50000)) {
                zn.a.a(1, "accPowerUseful", null, null, accPowerStats.getAccName(), String.valueOf(dP), String.valueOf(j16), String.valueOf(bVar.f423250n));
            }
        }
        boolean zJ = nl.k.j(nl.k.f312562m, null, 1, null);
        w0 w0Var = this.f355737g;
        if (!zJ || w0Var.O()) {
            accPowerStats.setAccCount(accPowerStats.getAccCount() + 1);
            accPowerStats.setAccDuringMs(accPowerStats.getAccDuringMs() + bVar.f423250n);
            accPowerStats.setAccAppBgMs(accPowerStats.getAccAppBgMs() + ((long) (bVar.f423250n * (bVar.f423238b / 100.0f))));
            accPowerStats.setAccDevChargeMs(accPowerStats.getAccDevChargeMs() + ((long) (bVar.f423250n * (bVar.f423241e / 100.0f))));
            o2 o2VarT = w0Var.t(JiffiesMonitorFeature$JiffiesSnapshot.class);
            if (o2VarT != null) {
                long accPidJiffies = accPowerStats.getAccPidJiffies();
                Number number = ((JiffiesMonitorFeature$JiffiesSnapshot) o2VarT.f436476c).f33974g.f436542a;
                kotlin.jvm.internal.o.f(number, "get(...)");
                accPowerStats.setAccPidJiffies(accPidJiffies + number.longValue());
            }
            o2 o2VarT2 = w0Var.t(JiffiesMonitorFeature$UidJiffiesSnapshot.class);
            if (o2VarT2 != null) {
                long accUidJiffies = accPowerStats.getAccUidJiffies();
                Number number2 = ((JiffiesMonitorFeature$UidJiffiesSnapshot) o2VarT2.f436476c).f33995d.f436542a;
                kotlin.jvm.internal.o.f(number2, "get(...)");
                accPowerStats.setAccUidJiffies(accUidJiffies + number2.longValue());
            }
            int i16 = 20;
            num = num.intValue() > 0 ? 20 : null;
            if (num != null) {
                int iIntValue = num.intValue();
                List listO = w0Var.o();
                if (listO != null && (!listO.isEmpty())) {
                    int size = listO.size();
                    int i17 = 0;
                    while (i17 < size) {
                        o2 o2Var2 = (o2) listO.get(i17);
                        List list = ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var2.f436476c).f33975h.f436550a;
                        kotlin.jvm.internal.o.f(list, "getList(...)");
                        if (list.isEmpty() ^ z16) {
                            JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot = (JiffiesMonitorFeature$JiffiesSnapshot) o2Var2.f436476c;
                            String strH = yh.i.h(jiffiesMonitorFeature$JiffiesSnapshot.f33973f);
                            Map mapAsMutable = accPowerStats.asMutable(accPowerStats.getAccJiffyStats());
                            kotlin.jvm.internal.o.d(strH);
                            Object obj = mapAsMutable.get(strH);
                            if (obj == null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                mapAsMutable.put(strH, linkedHashMap);
                                obj = linkedHashMap;
                            }
                            Map map = (Map) obj;
                            Map mapAsMutable2 = accPowerStats.asMutable(accPowerStats.getAccTidStats());
                            Object obj2 = mapAsMutable2.get(strH);
                            if (obj2 == null) {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                mapAsMutable2.put(strH, linkedHashMap2);
                                obj2 = linkedHashMap2;
                            }
                            Map map2 = (Map) obj2;
                            List list2 = jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a;
                            kotlin.jvm.internal.o.f(list2, "getList(...)");
                            for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot threadJiffiesSnapshot : n0.I0(list2, iIntValue)) {
                                String name = threadJiffiesSnapshot.f33979c;
                                kotlin.jvm.internal.o.f(name, "name");
                                Long l16 = (Long) threadJiffiesSnapshot.f436542a;
                                Map mapAsMutable3 = accPowerStats.asMutable(map);
                                Object obj3 = map.get(name);
                                if (obj3 == null) {
                                    obj3 = 0L;
                                }
                                long jLongValue = ((Number) obj3).longValue();
                                kotlin.jvm.internal.o.d(l16);
                                mapAsMutable3.put(name, Long.valueOf(jLongValue + l16.longValue()));
                                int i18 = threadJiffiesSnapshot.f33978b;
                                Map mapAsMutable4 = accPowerStats.asMutable(map2);
                                Object arrayList = mapAsMutable4.get(name);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    mapAsMutable4.put(name, arrayList);
                                }
                                accPowerStats.asMutable((List) arrayList).add(Integer.valueOf(i18));
                            }
                        }
                        i17++;
                        z16 = true;
                    }
                }
                i16 = 20;
            }
            Integer numValueOf = Integer.valueOf(i16);
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                w0Var.r(new e(accPowerStats, numValueOf.intValue()));
            }
            if (!bVar.g() && w0Var.B(r1.class) != null && w0Var.B(t1.class) != null) {
                b3 b3VarB = w0Var.B(r1.class);
                if (b3VarB != null) {
                    accPowerStats.asMutable(accPowerStats.getAccBattCurr()).add(Double.valueOf(b3VarB.f436306h));
                }
                b3 b3VarB2 = w0Var.B(t1.class);
                if (b3VarB2 != null) {
                    accPowerStats.asMutable(accPowerStats.getAccBattTemp()).add(Double.valueOf(b3VarB2.f436306h));
                }
            }
            num = num.intValue() > 0 ? 10 : null;
            d3 d3Var = o2Var.f436476c;
            if (num != null) {
                int iIntValue2 = num.intValue();
                bh.g gVar = (bh.g) d3Var;
                Map map3 = gVar.f15861y0;
                Map<String, Long> accWakeLockPartialStats = accPowerStats.getAccWakeLockPartialStats();
                for (Map.Entry entry : n0.I0(map3.entrySet(), iIntValue2)) {
                    String str = (String) entry.getKey();
                    Long l17 = (Long) ((x2) entry.getValue()).f436542a;
                    Map mapAsMutable5 = accPowerStats.asMutable(accWakeLockPartialStats);
                    kotlin.jvm.internal.o.d(str);
                    Long l18 = accWakeLockPartialStats.get(str);
                    if (l18 == null) {
                        l18 = 0L;
                    }
                    long jLongValue2 = l18.longValue();
                    kotlin.jvm.internal.o.d(l17);
                    mapAsMutable5.put(str, Long.valueOf(jLongValue2 + l17.longValue()));
                }
                Map map4 = gVar.f15863z0;
                Map<String, Long> accWakeLockFullStats = accPowerStats.getAccWakeLockFullStats();
                for (Map.Entry entry2 : n0.I0(map4.entrySet(), iIntValue2)) {
                    String str2 = (String) entry2.getKey();
                    Long l19 = (Long) ((x2) entry2.getValue()).f436542a;
                    Map mapAsMutable6 = accPowerStats.asMutable(accWakeLockFullStats);
                    kotlin.jvm.internal.o.d(str2);
                    Long l26 = accWakeLockFullStats.get(str2);
                    if (l26 == null) {
                        l26 = 0L;
                    }
                    long jLongValue3 = l26.longValue();
                    kotlin.jvm.internal.o.d(l19);
                    mapAsMutable6.put(str2, Long.valueOf(jLongValue3 + l19.longValue()));
                }
            }
            if (((bh.g) o2Var.f436474a).f15818d != null || w0Var.O()) {
                Map mapB = u0.b(this.f355738h, (bh.g) d3Var, w0Var, null);
                if (!mapB.isEmpty()) {
                    for (Map.Entry entry3 : mapB.entrySet()) {
                        String str3 = (String) entry3.getKey();
                        Object value = entry3.getValue();
                        if (wk5.i0.x(str3, "power-", false, 2, null) && (value instanceof Map)) {
                            Map mapAsMutable7 = accPowerStats.asMutable(accPowerStats.getAccPowerStats());
                            Object linkedHashMap3 = mapAsMutable7.get(str3);
                            if (linkedHashMap3 == null) {
                                linkedHashMap3 = new LinkedHashMap();
                                mapAsMutable7.put(str3, linkedHashMap3);
                            }
                            Map mapAsMutable8 = accPowerStats.asMutable((Map) linkedHashMap3);
                            for (Map.Entry entry4 : ((Map) value).entrySet()) {
                                if ((entry4.getKey() instanceof String) && (entry4.getValue() instanceof Number)) {
                                    Object key = entry4.getKey();
                                    kotlin.jvm.internal.o.e(key, "null cannot be cast to non-null type kotlin.String");
                                    String str4 = (String) key;
                                    Object value2 = entry4.getValue();
                                    kotlin.jvm.internal.o.e(value2, "null cannot be cast to non-null type kotlin.Number");
                                    Number number3 = (Number) value2;
                                    Object objValueOf = mapAsMutable8.get(str4);
                                    if (objValueOf == null) {
                                        objValueOf = Double.valueOf(0.0d);
                                    }
                                    mapAsMutable8.put(str4, Double.valueOf(((Number) objValueOf).doubleValue() + number3.doubleValue()));
                                } else {
                                    Map mapAsMutable9 = accPowerStats.asMutable(accPowerStats.getAccPowerExtra());
                                    Object linkedHashMap4 = mapAsMutable9.get(str3);
                                    if (linkedHashMap4 == null) {
                                        linkedHashMap4 = new LinkedHashMap();
                                        mapAsMutable9.put(str3, linkedHashMap4);
                                    }
                                    Map mapAsMutable10 = accPowerStats.asMutable((Map) linkedHashMap4);
                                    Object key2 = entry4.getKey();
                                    kotlin.jvm.internal.o.e(key2, "null cannot be cast to non-null type kotlin.String");
                                    String str5 = (String) key2;
                                    Object value3 = entry4.getValue();
                                    if (value3 == null) {
                                        value3 = "";
                                    }
                                    mapAsMutable10.put(str5, value3);
                                }
                            }
                        }
                    }
                }
            }
            c cVar = new c(accPowerStats);
            bh.g gVar2 = (bh.g) d3Var;
            Map procStatsCpuUsrTimeMs = gVar2.f15853u0;
            kotlin.jvm.internal.o.f(procStatsCpuUsrTimeMs, "procStatsCpuUsrTimeMs");
            if (!procStatsCpuUsrTimeMs.isEmpty()) {
                for (Map.Entry entry5 : gVar2.f15853u0.entrySet()) {
                    String str6 = (String) entry5.getKey();
                    String str7 = a3.f181961b;
                    kotlin.jvm.internal.o.f(str7, "getApplicationId(...)");
                    if (wk5.i0.x(str6, str7, false, 2, null)) {
                        AccProcessStats accProcessStats = (AccProcessStats) cVar.apply(str6);
                        long j17 = accProcessStats.f33963d;
                        Number number4 = ((x2) entry5.getValue()).f436542a;
                        kotlin.jvm.internal.o.d(number4);
                        accProcessStats.f33963d = j17 + number4.longValue();
                    }
                }
            }
            Map procStatsCpuSysTimeMs = gVar2.f15855v0;
            kotlin.jvm.internal.o.f(procStatsCpuSysTimeMs, "procStatsCpuSysTimeMs");
            if (!procStatsCpuSysTimeMs.isEmpty()) {
                for (Map.Entry entry6 : gVar2.f15855v0.entrySet()) {
                    String str8 = (String) entry6.getKey();
                    String str9 = a3.f181961b;
                    kotlin.jvm.internal.o.f(str9, "getApplicationId(...)");
                    if (wk5.i0.x(str8, str9, false, 2, null)) {
                        AccProcessStats accProcessStats2 = (AccProcessStats) cVar.apply(str8);
                        long j18 = accProcessStats2.f33964e;
                        Number number5 = ((x2) entry6.getValue()).f436542a;
                        kotlin.jvm.internal.o.d(number5);
                        accProcessStats2.f33964e = j18 + number5.longValue();
                    }
                }
            }
            Map procStatsStartCount = gVar2.f15859x0;
            kotlin.jvm.internal.o.f(procStatsStartCount, "procStatsStartCount");
            if (!procStatsStartCount.isEmpty()) {
                for (Map.Entry entry7 : gVar2.f15859x0.entrySet()) {
                    String str10 = (String) entry7.getKey();
                    String str11 = a3.f181961b;
                    kotlin.jvm.internal.o.f(str11, "getApplicationId(...)");
                    if (wk5.i0.x(str10, str11, false, 2, null)) {
                        AccProcessStats accProcessStats3 = (AccProcessStats) cVar.apply(str10);
                        long j19 = accProcessStats3.f33965f;
                        Number number6 = ((x2) entry7.getValue()).f436542a;
                        kotlin.jvm.internal.o.d(number6);
                        accProcessStats3.f33965f = j19 + number6.longValue();
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
