package com.tencent.mm.feature.performance;

import android.os.Handler;
import android.util.SparseArray;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.mm.matrix.battery.ProcessTracker$ProcessCallStats;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@cv4.b
/* loaded from: classes11.dex */
public final class q extends bv4.w implements c70.o2, c70.c3, c70.q2, c70.n2, c70.y2, c70.t2, c70.i3, c70.r2 {

    /* renamed from: d */
    public static final d f63685d = new d(null);

    /* renamed from: e */
    public static final oh5.g f63686e;

    /* renamed from: f */
    public static final oh5.g f63687f;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f63686e = oh5.h.b(iVar, c.f63588d);
        f63687f = oh5.h.b(iVar, b.f63579d);
    }

    public static final void aa(q qVar, long j16, String str, List list, Map extra) {
        qVar.getClass();
        if (!list.isEmpty()) {
            kotlin.jvm.internal.o.g(extra, "extra");
            Object linkedHashMap = extra.get("tasks");
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                extra.put("tasks", linkedHashMap);
            }
            Map mapC = kotlin.jvm.internal.m0.c(linkedHashMap);
            List listD0 = ph5.n0.D0(list, new o());
            Iterator it = listD0.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                Number number = ((yg.f) ((yg.o2) it.next()).f436476c).f436367g.f436542a;
                kotlin.jvm.internal.o.f(number, "get(...)");
                jLongValue += ((Long) number).longValue();
            }
            float f16 = j16 / 10;
            mapC.put(str + "-load", Long.valueOf(fi5.d.c((jLongValue * 100.0f) / f16)));
            int i16 = 0;
            for (Object obj : listD0) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                yg.o2 o2Var = (yg.o2) obj;
                if (i16 < 5) {
                    long jC = fi5.d.c((((yg.f) o2Var.f436476c).f436367g.f436542a.floatValue() * 100.0f) / f16);
                    yg.f fVar = (yg.f) o2Var.f436476c;
                    String name = fVar.f436365e;
                    kotlin.jvm.internal.o.f(name, "name");
                    mapC.put(str + "-top-" + i17, name);
                    mapC.put(str + "-top-" + i17 + "-load", Long.valueOf(jC));
                    mapC.put(str + '-' + fVar.f436365e + "-load", Long.valueOf(jC));
                }
                i16 = i17;
            }
        }
    }

    public void Ba(String scope, nh.w0 monitors, Map extra) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(monitors, "monitors");
        kotlin.jvm.internal.o.g(extra, "extra");
        xg.b bVar = monitors.f436320l;
        if (bVar != null) {
            if (!bVar.f423249m) {
                bVar = null;
            }
            if (bVar != null) {
                long j16 = bVar.f423250n;
                gl0.m mVar = (gl0.m) ((sg.l) bv4.n0.c(sg.l.class));
                mVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j17 = jCurrentTimeMillis - (CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL + j16);
                if (j17 > jCurrentTimeMillis) {
                    throw new IllegalArgumentException("begin(" + j17 + ") > end(" + jCurrentTimeMillis + ')');
                }
                long jSa = mVar.sa();
                if (j17 <= jSa && jSa <= jCurrentTimeMillis) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BatteryMonitorService", "reportExtended skip, battery reset!", null);
                    return;
                }
                yg.o2 o2VarT = monitors.t(JiffiesMonitorFeature$JiffiesSnapshot.class);
                if (o2VarT != null) {
                    c70.r2.r5(this, j16, o2VarT, extra, null, 8, null);
                }
                Map map = monitors.f436315g;
                List list = (List) ((HashMap) map).get(nh.y1.class);
                if (list != null) {
                    aa(this, j16, "pool", list, extra);
                }
                List list2 = (List) ((HashMap) map).get(nh.g1.class);
                if (list2 != null) {
                    aa(this, j16, "handler", list2, extra);
                }
                List list3 = (List) ((HashMap) map).get(nh.v0.class);
                if (list3 != null) {
                    aa(this, j16, "ipc", list3, extra);
                }
                yg.o2 o2VarT2 = monitors.t(nh.x1.class);
                if (o2VarT2 != null) {
                    c70.r2.r5(this, j16, o2VarT2, extra, null, 8, null);
                }
                yg.o2 o2VarT3 = monitors.t(rg.w0.class);
                if (o2VarT3 != null) {
                    c70.r2.r5(this, j16, o2VarT3, extra, null, 8, null);
                }
                yg.o2 o2VarT4 = monitors.t(rg.a0.class);
                if (o2VarT4 != null) {
                    c70.r2.r5(this, j16, o2VarT4, extra, null, 8, null);
                }
                yg.o2 o2VarT5 = monitors.t(rg.f.class);
                if (o2VarT5 != null) {
                    c70.r2.r5(this, j16, o2VarT5, extra, null, 8, null);
                }
                yg.o2 o2VarT6 = monitors.t(rg.s3.class);
                if (o2VarT6 != null) {
                    c70.r2.r5(this, j16, o2VarT6, extra, null, 8, null);
                }
                yg.o2 o2VarT7 = monitors.t(fl0.k0.class);
                if (o2VarT7 != null) {
                    c70.r2.r5(this, j16, o2VarT7, extra, null, 8, null);
                }
                yg.o2 o2VarT8 = monitors.t(fl0.j.class);
                if (o2VarT8 != null) {
                    c70.r2.r5(this, j16, o2VarT8, extra, null, 8, null);
                }
                yg.o2 o2VarT9 = monitors.t(fl0.n3.class);
                if (o2VarT9 != null) {
                    Long l16 = (Long) ((fl0.n3) o2VarT9.f436476c).f231065d.f436542a;
                    kotlin.jvm.internal.o.d(l16);
                    sa(l16.longValue(), o2VarT9, extra, new l(l16, j16));
                }
                yg.o2 o2VarT10 = monitors.t(fl0.p.class);
                if (o2VarT10 != null) {
                    Long l17 = (Long) ((fl0.p) o2VarT10.f436476c).f231065d.f436542a;
                    kotlin.jvm.internal.o.d(l17);
                    sa(l17.longValue(), o2VarT10, extra, new m(l17, j16));
                }
                yg.o2 o2VarT11 = monitors.t(fl0.d3.class);
                if (o2VarT11 != null) {
                    c70.r2.r5(this, j16, o2VarT11, extra, null, 8, null);
                }
            }
        }
    }

    public void Ca(int i16, wg.c state) {
        kotlin.jvm.internal.o.g(state, "state");
        if (nl.o.c()) {
            xg.b bVarB = xg.b.b(state.a());
            if (bVarB.f423249m) {
                long jMax = Math.max(1L, state.a() / 60000);
                int iC = bVarB.c();
                int iD = bVarB.d();
                String strG = yh.i.g();
                com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.BatteryReporter", "#statResUpdateInfo", null);
                SparseArray sparseArray = yh.s.f436821a;
                yh.s.b(0, 5, strG, "", iC, iD, "bgResUpdate", i16, "bg", state.e() ? 0L : 1L, "duringMin", jMax, bVarB.f423245i, "", bVarB.f423238b, bVarB.f423241e, bVarB.f423246j, "");
            }
        }
    }

    public final void Fa(String str, int i16, Map map) {
        if (map.containsKey("task-name")) {
            Object obj = map.get("task-ratio");
            if (obj == null) {
                obj = 0;
            }
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) obj).intValue() >= i16) {
                return;
            }
        }
        map.put("task-name", str);
        map.put("task-ratio", Integer.valueOf(i16));
    }

    public void da(String moduleName) {
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        int andIncrement = f.f63618g.getAndIncrement();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BatteryMonitorService", "beginTrace: " + moduleName + ", id=" + andIncrement, null);
        d dVar = f63685d;
        if (d.a(dVar) != null) {
            synchronized (d.b(dVar)) {
                Runnable runnable = (Runnable) d.b(dVar).remove(moduleName);
                if (runnable != null) {
                    ((f) runnable).f63621f = true;
                    Handler handlerA = d.a(dVar);
                    kotlin.jvm.internal.o.d(handlerA);
                    handlerA.removeCallbacks(runnable);
                }
                Map mapB = d.b(dVar);
                f fVar = new f(andIncrement, moduleName, false, 4, null);
                Handler handlerA2 = d.a(dVar);
                kotlin.jvm.internal.o.d(handlerA2);
                handlerA2.postDelayed(fVar, 5000L);
                mapB.put(moduleName, fVar);
            }
        }
    }

    public void fa(String moduleName) {
        nh.h1 h1Var;
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        d dVar = f63685d;
        int i16 = -1;
        if (d.a(dVar) != null) {
            synchronized (d.b(dVar)) {
                Runnable runnable = (Runnable) d.b(dVar).remove(moduleName);
                if (runnable != null) {
                    ((f) runnable).f63621f = true;
                    Handler handlerA = d.a(dVar);
                    kotlin.jvm.internal.o.d(handlerA);
                    handlerA.removeCallbacks(runnable);
                    i16 = ((f) runnable).f63619d;
                }
                wg.u uVarE = nh.d.e();
                if (uVarE != null && (h1Var = (nh.h1) uVarE.f391888h.i(nh.h1.class)) != null) {
                    Handler handlerA2 = d.a(dVar);
                    kotlin.jvm.internal.o.d(handlerA2);
                    handlerA2.post(new g(moduleName, h1Var));
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BatteryMonitorService", "endTrace: " + moduleName + ", id=" + i16, null);
    }

    public int ga() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        String str2 = com.tencent.matrix.lifecycle.owners.f0.f34153v;
        int i16 = -1;
        for (Map.Entry entry : ((HashMap) ((v00.u) ((y00.o0) bv4.n0.c(y00.o0.class))).aa()).entrySet()) {
            String str3 = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            while (true) {
                if (it.hasNext()) {
                    boolean z16 = false;
                    if (wk5.n0.A(str2, ((Class) it.next()).getName(), false, 2, null) && (kotlin.jvm.internal.o.b(str3, "Finder") || kotlin.jvm.internal.o.b(str3, "FinderShare"))) {
                        long j16 = ((v00.u) ((y00.o0) bv4.n0.c(y00.o0.class))).f377693d;
                        if ((1 <= j16 && j16 < jCurrentTimeMillis) && jCurrentTimeMillis - j16 <= 5000) {
                            i16 = 100;
                            break;
                        }
                        long j17 = ((v00.u) ((y00.o0) bv4.n0.c(y00.o0.class))).f377694e;
                        if (1 <= j17 && j17 < jCurrentTimeMillis) {
                            z16 = true;
                        }
                        if (z16 && jCurrentTimeMillis - j17 <= 5000) {
                            i16 = 101;
                            break;
                        }
                    }
                }
            }
        }
        if (i16 != -1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BatteryMonitorService", "#figureModuleStatus: " + i16, null);
        }
        return i16;
    }

    public void ma(String type, long j16, String fromProcess, String toProcess, String str) {
        String str2;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(fromProcess, "fromProcess");
        kotlin.jvm.internal.o.g(toProcess, "toProcess");
        fl0.k4 k4Var = fl0.k4.f231100a;
        if (com.tencent.mm.sdk.platformtools.r4.G().getBoolean("key_process_track_starting", false)) {
            String strH = yh.i.h(fromProcess);
            String strH2 = yh.i.h(toProcess);
            Throwable th6 = new Throwable();
            Throwable cause = th6;
            while (true) {
                if (cause == null) {
                    StringWriter stringWriter = new StringWriter();
                    PrintWriter printWriter = new PrintWriter(stringWriter);
                    th6.printStackTrace(printWriter);
                    printWriter.flush();
                    String string = stringWriter.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    str2 = string;
                    break;
                }
                if (cause instanceof UnknownHostException) {
                    str2 = "";
                    break;
                }
                cause = cause.getCause();
            }
            String strR = wk5.i0.r(wk5.i0.s(str2, '\n', ';', false, 4, null), "\t", "", false);
            int andIncrement = ((AtomicInteger) fl0.k4.f231102c.getValue()).getAndIncrement();
            kotlin.jvm.internal.o.d(strH);
            kotlin.jvm.internal.o.d(strH2);
            ProcessTracker$ProcessCallStats processTracker$ProcessCallStats = new ProcessTracker$ProcessCallStats(andIncrement, type, strH, strH2, strR, j16, str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProcessTracker", "#noteProcessCall: " + processTracker$ProcessCallStats, null);
            com.tencent.mm.sdk.platformtools.r4.H("process_call_stats_bin.bin").z(strH + '-' + j16, processTracker$ProcessCallStats);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02b6  */
    @Override // bv4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.performance.q.onCreate(android.content.Context):void");
    }

    public void sa(long j16, yg.o2 delta, Map extra, di5.l lVar) {
        kotlin.jvm.internal.o.g(delta, "delta");
        kotlin.jvm.internal.o.g(extra, "extra");
        yg.d3 d3Var = delta.f436476c;
        if (!(d3Var instanceof nh.x1)) {
            if (d3Var instanceof JiffiesMonitorFeature$JiffiesSnapshot) {
                int i16 = com.tencent.mm.feature.performance.api.a.f63578o0;
                return;
            } else {
                kotlin.jvm.internal.o.d(d3Var);
                ya(j16, d3Var, extra, lVar);
                return;
            }
        }
        nh.x1 x1Var = (nh.x1) d3Var;
        if (!x1Var.c().isEmpty()) {
            Object linkedHashMap = extra.get("tasks-pool");
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                extra.put("tasks-pool", linkedHashMap);
            }
            Map mapC = kotlin.jvm.internal.m0.c(linkedHashMap);
            if (lVar != null) {
                lVar.invoke(mapC);
            }
            Long l16 = (Long) x1Var.f345402h.f436542a;
            kotlin.jvm.internal.o.d(l16);
            mapC.put("pid-all-load", Integer.valueOf(fi5.d.b(x1Var.e(l16.longValue(), j16))));
            Number number = x1Var.f345400f.f436542a;
            kotlin.jvm.internal.o.f(number, "get(...)");
            mapC.put("pid-cap", number);
            yg.d3 d3Var2 = delta.f436475b;
            kotlin.jvm.internal.o.e(d3Var2, "null cannot be cast to non-null type com.tencent.matrix.manager.ThreadPoolJiffies.ThreadPoolTaskSnapshot");
            Number number2 = ((nh.x1) d3Var2).f345400f.f436542a;
            kotlin.jvm.internal.o.f(number2, "get(...)");
            mapC.put("pid-cap-end", number2);
            int i17 = 0;
            for (Object obj : x1Var.c()) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                rg.r1 r1Var = (rg.r1) obj;
                if (i17 < 5) {
                    Long l17 = (Long) r1Var.f345385f.f436542a;
                    kotlin.jvm.internal.o.d(l17);
                    int iB = fi5.d.b(x1Var.e(l17.longValue(), j16));
                    String str = r1Var.f345383d;
                    if (i17 == 0) {
                        Fa(str, iB, extra);
                    }
                    mapC.put("pid-top-" + i18, str);
                    mapC.put("pid-top-" + i18 + "-load", Integer.valueOf(iB));
                    mapC.put("pid-" + str + "-load", Integer.valueOf(iB));
                    Number number3 = r1Var.f345384e.f436542a;
                    kotlin.jvm.internal.o.f(number3, "get(...)");
                    mapC.put("pid-" + str + "-count", number3);
                }
                i17 = i18;
            }
        }
    }

    public void ya(long j16, yg.d3 snapshot, Map extra, di5.l lVar) {
        rg.s3 s3Var;
        String str;
        String str2;
        String str3;
        String str4;
        rg.f fVar;
        int i16;
        String str5;
        String str6;
        rg.a0 a0Var;
        String str7;
        String str8;
        Iterator it;
        String str9;
        String str10;
        String str11;
        String str12;
        int i17;
        Long l16;
        Object next;
        String str13;
        long jLongValue;
        String str14;
        Object next2;
        fl0.b0 b0Var;
        yg.x2 x2Var;
        yg.x2 x2Var2;
        fl0.n3 n3Var;
        String str15;
        Long l17;
        int i18;
        Object next3;
        Object next4;
        String str16;
        yg.x2 x2Var3;
        yg.x2 x2Var4;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        long j17 = j16;
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        kotlin.jvm.internal.o.g(extra, "extra");
        String str22 = "-count";
        String str23 = "-load";
        String str24 = "pid-";
        String str25 = "pid-top-";
        String str26 = "get(...)";
        if (snapshot instanceof fl0.k0) {
            fl0.k0 k0Var = (fl0.k0) snapshot;
            if (!k0Var.b().isEmpty()) {
                String str27 = com.tencent.mm.sdk.platformtools.a3.f181961b;
                List listB = k0Var.b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listB) {
                    String str28 = ((fl0.r) obj).f231156d;
                    kotlin.jvm.internal.o.d(str27);
                    String str29 = str22;
                    String str30 = str23;
                    String str31 = str24;
                    if (!wk5.i0.x(str28, str27, false, 2, null)) {
                        arrayList.add(obj);
                    }
                    str22 = str29;
                    str24 = str31;
                    str23 = str30;
                }
                String str32 = str22;
                String str33 = str23;
                String str34 = str24;
                List listD0 = ph5.n0.D0(arrayList, new j());
                if (!listD0.isEmpty()) {
                    Object linkedHashMap = extra.get("binders");
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                        extra.put("binders", linkedHashMap);
                    }
                    Map mapC = kotlin.jvm.internal.m0.c(linkedHashMap);
                    if (lVar != null) {
                        lVar.invoke(mapC);
                    }
                    float f16 = j17;
                    mapC.put("pid-all-load", Long.valueOf(fi5.d.c((k0Var.f231221g.f436542a.floatValue() * 100.0f) / f16)));
                    Iterator it5 = listD0.iterator();
                    long jLongValue2 = 0;
                    while (it5.hasNext()) {
                        Number number = ((fl0.r) it5.next()).f231158f.f436542a;
                        kotlin.jvm.internal.o.f(number, "get(...)");
                        jLongValue2 += ((Long) number).longValue();
                    }
                    mapC.put("pid-sys-load", Long.valueOf(fi5.d.c((jLongValue2 * 100.0f) / f16)));
                    int i19 = 0;
                    for (Object obj2 : listD0) {
                        int i26 = i19 + 1;
                        if (i19 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        fl0.r rVar = (fl0.r) obj2;
                        if (i19 >= 5) {
                            str21 = str32;
                            str20 = str34;
                            str19 = str33;
                        } else {
                            long jC = fi5.d.c((rVar.f231158f.f436542a.floatValue() * 100.0f) / f16);
                            String str35 = rVar.f231156d;
                            mapC.put("pid-top-" + i26, str35);
                            Long lValueOf = Long.valueOf(jC);
                            StringBuilder sb6 = new StringBuilder("pid-top-");
                            sb6.append(i26);
                            str19 = str33;
                            sb6.append(str19);
                            mapC.put(sb6.toString(), lValueOf);
                            str20 = str34;
                            mapC.put(str20 + str35 + str19, Long.valueOf(jC));
                            StringBuilder sb7 = new StringBuilder(str20);
                            sb7.append(str35);
                            str21 = str32;
                            sb7.append(str21);
                            String string = sb7.toString();
                            Number number2 = rVar.f231157e.f436542a;
                            kotlin.jvm.internal.o.f(number2, "get(...)");
                            mapC.put(string, number2);
                        }
                        str32 = str21;
                        str34 = str20;
                        str33 = str19;
                        i19 = i26;
                    }
                }
            }
        } else {
            String str36 = "-count";
            String str37 = "pid-";
            String str38 = "uid-ratio-";
            String str39 = "uid-";
            if (snapshot instanceof fl0.j) {
                fl0.j jVar = (fl0.j) snapshot;
                if (!jVar.b().isEmpty()) {
                    String str40 = com.tencent.mm.sdk.platformtools.a3.f181961b;
                    List listB2 = jVar.b();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it6 = listB2.iterator();
                    while (it6.hasNext()) {
                        Object next5 = it6.next();
                        Iterator it7 = it6;
                        String str41 = ((fl0.r) next5).f231156d;
                        kotlin.jvm.internal.o.d(str40);
                        String str42 = str36;
                        String str43 = str38;
                        String str44 = str39;
                        if (!wk5.i0.x(str41, str40, false, 2, null)) {
                            arrayList2.add(next5);
                        }
                        it6 = it7;
                        str39 = str44;
                        str38 = str43;
                        str36 = str42;
                    }
                    String str45 = str36;
                    String str46 = str38;
                    String str47 = str39;
                    int i27 = 0;
                    List listD02 = ph5.n0.D0(arrayList2, new k());
                    if (true ^ listD02.isEmpty()) {
                        Object linkedHashMap2 = extra.get("binders");
                        if (linkedHashMap2 == null) {
                            linkedHashMap2 = new LinkedHashMap();
                            extra.put("binders", linkedHashMap2);
                        }
                        Map mapC2 = kotlin.jvm.internal.m0.c(linkedHashMap2);
                        if (lVar != null) {
                            lVar.invoke(mapC2);
                        }
                        float f17 = j17;
                        mapC2.put("uid-all-load", Long.valueOf(fi5.d.c((jVar.f231221g.f436542a.floatValue() * 100.0f) / f17)));
                        Iterator it8 = listD02.iterator();
                        long jLongValue3 = 0;
                        while (it8.hasNext()) {
                            Number number3 = ((fl0.r) it8.next()).f231158f.f436542a;
                            kotlin.jvm.internal.o.f(number3, "get(...)");
                            jLongValue3 += ((Long) number3).longValue();
                        }
                        mapC2.put("uid-sys-load", Long.valueOf(fi5.d.c((jLongValue3 * 100.0f) / f17)));
                        for (Object obj3 : listD02) {
                            int i28 = i27 + 1;
                            if (i27 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            fl0.r rVar2 = (fl0.r) obj3;
                            if (i27 >= 5) {
                                str17 = str47;
                                str18 = str45;
                            } else {
                                long jC2 = fi5.d.c((rVar2.f231158f.f436542a.floatValue() * 100.0f) / f17);
                                String str48 = rVar2.f231156d;
                                mapC2.put("uid-top-" + i28, str48);
                                mapC2.put("uid-top-" + i28 + "-load", Long.valueOf(jC2));
                                str17 = str47;
                                mapC2.put(str17 + str48 + "-load", Long.valueOf(jC2));
                                StringBuilder sb8 = new StringBuilder(str17);
                                sb8.append(str48);
                                str18 = str45;
                                sb8.append(str18);
                                String string2 = sb8.toString();
                                Number number4 = rVar2.f231157e.f436542a;
                                kotlin.jvm.internal.o.f(number4, "get(...)");
                                mapC2.put(string2, number4);
                            }
                            i27 = i28;
                            str45 = str18;
                            str47 = str17;
                        }
                        for (Map.Entry entry : jVar.d().entrySet()) {
                            mapC2.put(str46 + ((String) entry.getKey()), entry.getValue());
                        }
                    }
                }
            } else {
                boolean z16 = snapshot instanceof fl0.n3;
                fl0.b0 b0Var2 = fl0.h0.f231064k;
                String str49 = str36;
                String str50 = "-rate-tx";
                String str51 = "-load";
                String str52 = "-rate-rx";
                String str53 = "uid-";
                if (z16) {
                    fl0.n3 n3Var2 = (fl0.n3) snapshot;
                    if (!n3Var2.f231070i.isEmpty()) {
                        Object linkedHashMap3 = extra.get("nets");
                        if (linkedHashMap3 == null) {
                            linkedHashMap3 = new LinkedHashMap();
                            extra.put("nets", linkedHashMap3);
                        }
                        Map mapC3 = kotlin.jvm.internal.m0.c(linkedHashMap3);
                        if (lVar != null) {
                            lVar.invoke(mapC3);
                        }
                        Long l18 = (Long) n3Var2.f231071j.f436542a;
                        kotlin.jvm.internal.o.d(l18);
                        mapC3.put("pid-sum-rate", Float.valueOf(b0Var2.c(l18.longValue(), j17)));
                        Number number5 = n3Var2.f231068g.f436542a;
                        kotlin.jvm.internal.o.f(number5, "get(...)");
                        mapC3.put("pid-sum-rate-rx", Float.valueOf(b0Var2.c(number5.longValue(), j17)));
                        Number number6 = n3Var2.f231069h.f436542a;
                        kotlin.jvm.internal.o.f(number6, "get(...)");
                        mapC3.put("pid-sum-rate-tx", Float.valueOf(b0Var2.c(number6.longValue(), j17)));
                        Iterator it9 = n3Var2.f231070i.iterator();
                        int i29 = 0;
                        while (it9.hasNext()) {
                            Object next6 = it9.next();
                            Iterator it10 = it9;
                            int i36 = i29 + 1;
                            if (i29 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            fl0.d0 d0Var = (fl0.d0) next6;
                            String str54 = str50;
                            if (i29 >= 5) {
                                n3Var = n3Var2;
                                l17 = l18;
                                i18 = i36;
                                str50 = str54;
                                str16 = str25;
                                str15 = str26;
                            } else {
                                String str55 = d0Var.f231035d;
                                mapC3.put(str25 + i36, str55);
                                yg.x2 x2Var5 = d0Var.f231036e;
                                n3Var = n3Var2;
                                Number number7 = x2Var5.f436542a;
                                kotlin.jvm.internal.o.f(number7, str26);
                                String str56 = str26;
                                mapC3.put(str25 + i36 + "-rate", Float.valueOf(b0Var2.c(number7.longValue(), j17)));
                                String str57 = str25;
                                mapC3.put(str25 + i36 + "-ratio", Long.valueOf(fi5.d.c((x2Var5.f436542a.floatValue() * 100.0f) / l18.longValue())));
                                Number number8 = x2Var5.f436542a;
                                str15 = str56;
                                kotlin.jvm.internal.o.f(number8, str15);
                                l17 = l18;
                                i18 = i36;
                                mapC3.put(str37 + str55 + "-rate", Float.valueOf(b0Var2.c(number8.longValue(), j17)));
                                String str58 = str37 + str55 + "-rate-rx";
                                Iterator it11 = n3Var.b().iterator();
                                while (true) {
                                    if (it11.hasNext()) {
                                        next3 = it11.next();
                                        if (kotlin.jvm.internal.o.b(((fl0.d0) next3).f231035d, str55)) {
                                            break;
                                        }
                                    } else {
                                        next3 = null;
                                        break;
                                    }
                                }
                                fl0.d0 d0Var2 = (fl0.d0) next3;
                                Long l19 = (d0Var2 == null || (x2Var4 = d0Var2.f231036e) == null) ? null : (Long) x2Var4.f436542a;
                                mapC3.put(str58, Float.valueOf(b0Var2.c(l19 == null ? 0L : l19.longValue(), j17)));
                                StringBuilder sb9 = new StringBuilder(str37);
                                sb9.append(str55);
                                str50 = str54;
                                sb9.append(str50);
                                String string3 = sb9.toString();
                                Iterator it12 = n3Var.c().iterator();
                                while (true) {
                                    if (it12.hasNext()) {
                                        next4 = it12.next();
                                        if (kotlin.jvm.internal.o.b(((fl0.d0) next4).f231035d, str55)) {
                                            break;
                                        }
                                    } else {
                                        next4 = null;
                                        break;
                                    }
                                }
                                fl0.d0 d0Var3 = (fl0.d0) next4;
                                float fLongValue = (((d0Var3 == null || (x2Var3 = d0Var3.f231036e) == null) ? null : (Long) x2Var3.f436542a) == null ? 0L : r4.longValue()) / 1048576.0f;
                                str16 = str57;
                                long j18 = j17 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
                                if (j18 < 1) {
                                    j18 = 1;
                                }
                                mapC3.put(string3, Float.valueOf(yh.b0.e(fLongValue / j18, 2)));
                            }
                            it9 = it10;
                            l18 = l17;
                            i29 = i18;
                            str26 = str15;
                            n3Var2 = n3Var;
                            str25 = str16;
                        }
                    }
                } else {
                    String str59 = "pid-top-";
                    String str60 = "get(...)";
                    if (snapshot instanceof fl0.p) {
                        fl0.p pVar = (fl0.p) snapshot;
                        if (!pVar.f231070i.isEmpty()) {
                            Object linkedHashMap4 = extra.get("nets");
                            if (linkedHashMap4 == null) {
                                linkedHashMap4 = new LinkedHashMap();
                                extra.put("nets", linkedHashMap4);
                            }
                            Map mapC4 = kotlin.jvm.internal.m0.c(linkedHashMap4);
                            if (lVar != null) {
                                lVar.invoke(mapC4);
                            }
                            Long l26 = (Long) pVar.f231071j.f436542a;
                            kotlin.jvm.internal.o.d(l26);
                            mapC4.put("uid-sum-rate", Float.valueOf(b0Var2.c(l26.longValue(), j17)));
                            Number number9 = pVar.f231068g.f436542a;
                            kotlin.jvm.internal.o.f(number9, str60);
                            mapC4.put("uid-sum-rate-rx", Float.valueOf(b0Var2.c(number9.longValue(), j17)));
                            Number number10 = pVar.f231069h.f436542a;
                            kotlin.jvm.internal.o.f(number10, str60);
                            mapC4.put("uid-sum-rate-tx", Float.valueOf(b0Var2.c(number10.longValue(), j17)));
                            Iterator it13 = pVar.f231070i.iterator();
                            int i37 = 0;
                            while (it13.hasNext()) {
                                Object next7 = it13.next();
                                int i38 = i37 + 1;
                                if (i37 < 0) {
                                    ph5.c0.p();
                                    throw null;
                                }
                                fl0.d0 d0Var4 = (fl0.d0) next7;
                                Iterator it14 = it13;
                                if (i37 >= 5) {
                                    l16 = l26;
                                    i17 = i38;
                                    str14 = str50;
                                    str13 = str52;
                                    str12 = str53;
                                    b0Var = b0Var2;
                                } else {
                                    String str61 = d0Var4.f231035d;
                                    mapC4.put("uid-top-" + i38, str61);
                                    yg.x2 x2Var6 = d0Var4.f231036e;
                                    String str62 = str50;
                                    Number number11 = x2Var6.f436542a;
                                    kotlin.jvm.internal.o.f(number11, str60);
                                    mapC4.put("uid-top-" + i38 + "-rate", Float.valueOf(b0Var2.c(number11.longValue(), j17)));
                                    String str63 = str52;
                                    mapC4.put("uid-top-" + i38 + "-ratio", Long.valueOf(fi5.d.c((x2Var6.f436542a.floatValue() * 100.0f) / l26.longValue())));
                                    str12 = str53;
                                    Number number12 = x2Var6.f436542a;
                                    str60 = str60;
                                    kotlin.jvm.internal.o.f(number12, str60);
                                    i17 = i38;
                                    mapC4.put(str12 + str61 + "-rate", Float.valueOf(b0Var2.c(number12.longValue(), j17)));
                                    String str64 = str12 + str61 + str63;
                                    Iterator it15 = pVar.b().iterator();
                                    while (true) {
                                        if (!it15.hasNext()) {
                                            l16 = l26;
                                            next = null;
                                            break;
                                        } else {
                                            next = it15.next();
                                            l16 = l26;
                                            if (kotlin.jvm.internal.o.b(((fl0.d0) next).f231035d, str61)) {
                                                break;
                                            } else {
                                                l26 = l16;
                                            }
                                        }
                                    }
                                    fl0.d0 d0Var5 = (fl0.d0) next;
                                    Long l27 = (d0Var5 == null || (x2Var2 = d0Var5.f231036e) == null) ? null : (Long) x2Var2.f436542a;
                                    if (l27 == null) {
                                        str13 = str63;
                                        jLongValue = 0;
                                    } else {
                                        str13 = str63;
                                        jLongValue = l27.longValue();
                                    }
                                    mapC4.put(str64, Float.valueOf(b0Var2.c(jLongValue, j17)));
                                    StringBuilder sb10 = new StringBuilder(str12);
                                    sb10.append(str61);
                                    str14 = str62;
                                    sb10.append(str14);
                                    String string4 = sb10.toString();
                                    Iterator it16 = pVar.c().iterator();
                                    while (true) {
                                        if (it16.hasNext()) {
                                            next2 = it16.next();
                                            if (kotlin.jvm.internal.o.b(((fl0.d0) next2).f231035d, str61)) {
                                                break;
                                            }
                                        } else {
                                            next2 = null;
                                            break;
                                        }
                                    }
                                    fl0.d0 d0Var6 = (fl0.d0) next2;
                                    float fLongValue2 = (((d0Var6 == null || (x2Var = d0Var6.f231036e) == null) ? null : (Long) x2Var.f436542a) == null ? 0L : r5.longValue()) / 1048576.0f;
                                    b0Var = b0Var2;
                                    long j19 = j17 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
                                    if (j19 < 1) {
                                        j19 = 1;
                                    }
                                    mapC4.put(string4, Float.valueOf(yh.b0.e(fLongValue2 / j19, 2)));
                                }
                                it13 = it14;
                                l26 = l16;
                                str53 = str12;
                                b0Var2 = b0Var;
                                str52 = str13;
                                str50 = str14;
                                i37 = i17;
                            }
                            for (Map.Entry entry2 : pVar.e().entrySet()) {
                                mapC4.put("uid-ratio-" + ((String) entry2.getKey()), entry2.getValue());
                            }
                        }
                    } else if (snapshot instanceof fl0.d3) {
                        fl0.d3 d3Var = (fl0.d3) snapshot;
                        if (!d3Var.b().isEmpty()) {
                            Object linkedHashMap5 = extra.get("nets-cgi");
                            if (linkedHashMap5 == null) {
                                linkedHashMap5 = new LinkedHashMap();
                                extra.put("nets-cgi", linkedHashMap5);
                            }
                            Map mapC5 = kotlin.jvm.internal.m0.c(linkedHashMap5);
                            if (lVar != null) {
                                lVar.invoke(mapC5);
                            }
                            float f18 = j17;
                            mapC5.put("pid-all-load", Long.valueOf(fi5.d.c((d3Var.f231015f.f436542a.floatValue() * 100.0f) / f18)));
                            int i39 = 0;
                            for (Object obj4 : d3Var.b()) {
                                int i46 = i39 + 1;
                                if (i39 < 0) {
                                    ph5.c0.p();
                                    throw null;
                                }
                                fl0.w2 w2Var = (fl0.w2) obj4;
                                if (i39 >= 5) {
                                    str11 = str49;
                                    str10 = str51;
                                    str9 = str59;
                                } else {
                                    long jC3 = fi5.d.c((w2Var.f231230f.f436542a.floatValue() * 100.0f) / f18);
                                    str9 = str59;
                                    String str65 = w2Var.f231228d;
                                    mapC5.put(str9 + i46, str65);
                                    Long lValueOf2 = Long.valueOf(jC3);
                                    StringBuilder sb11 = new StringBuilder(str9);
                                    sb11.append(i46);
                                    str10 = str51;
                                    sb11.append(str10);
                                    mapC5.put(sb11.toString(), lValueOf2);
                                    mapC5.put(str37 + str65 + str10, Long.valueOf(jC3));
                                    StringBuilder sb12 = new StringBuilder(str37);
                                    sb12.append(str65);
                                    str11 = str49;
                                    sb12.append(str11);
                                    String string5 = sb12.toString();
                                    Number number13 = w2Var.f231229e.f436542a;
                                    kotlin.jvm.internal.o.f(number13, str60);
                                    mapC5.put(string5, number13);
                                }
                                i39 = i46;
                                str59 = str9;
                                str49 = str11;
                                str51 = str10;
                            }
                        }
                    } else {
                        String str66 = str49;
                        String str67 = str51;
                        if (snapshot instanceof rg.w0) {
                            rg.w0 w0Var = (rg.w0) snapshot;
                            if (!w0Var.c().isEmpty()) {
                                Object linkedHashMap6 = extra.get("tasks-looper");
                                if (linkedHashMap6 == null) {
                                    linkedHashMap6 = new LinkedHashMap();
                                    extra.put("tasks-looper", linkedHashMap6);
                                }
                                Map mapC6 = kotlin.jvm.internal.m0.c(linkedHashMap6);
                                if (lVar != null) {
                                    lVar.invoke(mapC6);
                                }
                                Long l28 = (Long) w0Var.f345402h.f436542a;
                                kotlin.jvm.internal.o.d(l28);
                                mapC6.put("pid-all-load", Integer.valueOf(fi5.d.b(w0Var.e(l28.longValue(), j17))));
                                Iterator it17 = w0Var.c().iterator();
                                int i47 = 0;
                                while (it17.hasNext()) {
                                    Object next8 = it17.next();
                                    int i48 = i47 + 1;
                                    if (i47 < 0) {
                                        ph5.c0.p();
                                        throw null;
                                    }
                                    rg.r1 r1Var = (rg.r1) next8;
                                    if (i47 >= 5) {
                                        it = it17;
                                    } else {
                                        Long l29 = (Long) r1Var.f345385f.f436542a;
                                        kotlin.jvm.internal.o.d(l29);
                                        it = it17;
                                        int iB = fi5.d.b(w0Var.e(l29.longValue(), j17));
                                        String str68 = r1Var.f345383d;
                                        if (i47 == 0) {
                                            Fa(str68, iB, extra);
                                        }
                                        mapC6.put(str59 + i48, str68);
                                        mapC6.put(str59 + i48 + str67, Integer.valueOf(iB));
                                        mapC6.put(str37 + str68 + str67, Integer.valueOf(iB));
                                        String str69 = str37 + str68 + str66;
                                        Number number14 = r1Var.f345384e.f436542a;
                                        kotlin.jvm.internal.o.f(number14, str60);
                                        mapC6.put(str69, number14);
                                    }
                                    it17 = it;
                                    i47 = i48;
                                }
                                Object linkedHashMap7 = extra.get("tasks-looperAvg");
                                if (linkedHashMap7 == null) {
                                    linkedHashMap7 = new LinkedHashMap();
                                    extra.put("tasks-looperAvg", linkedHashMap7);
                                }
                                Map mapC7 = kotlin.jvm.internal.m0.c(linkedHashMap7);
                                if (lVar != null) {
                                    lVar.invoke(mapC7);
                                }
                                int i49 = 0;
                                for (Object obj5 : ph5.n0.D0(w0Var.c(), new n())) {
                                    int i56 = i49 + 1;
                                    if (i49 < 0) {
                                        ph5.c0.p();
                                        throw null;
                                    }
                                    rg.r1 r1Var2 = (rg.r1) obj5;
                                    if (i49 < 5) {
                                        if (i49 == 0) {
                                            extra.put("task-name", r1Var2.f345383d);
                                        }
                                        long jLongValue4 = r1Var2.f345385f.f436542a.longValue();
                                        Number number15 = r1Var2.f345384e.f436542a;
                                        kotlin.jvm.internal.o.f(number15, str60);
                                        int iIntValue = number15.intValue();
                                        if (iIntValue < 1) {
                                            iIntValue = 1;
                                        }
                                        long seconds = TimeUnit.MILLISECONDS.toSeconds((jLongValue4 / iIntValue) * w0Var.b());
                                        mapC7.put(str59 + i56, r1Var2.f345383d);
                                        mapC7.put(str59 + i56 + "-sec", Long.valueOf(seconds));
                                    }
                                    i49 = i56;
                                }
                            }
                        } else {
                            String str70 = "-time";
                            if (!(snapshot instanceof rg.a0)) {
                                if (snapshot instanceof rg.f) {
                                    rg.f fVar2 = (rg.f) snapshot;
                                    if (!fVar2.c().isEmpty()) {
                                        Object linkedHashMap8 = extra.get("tasks-anime");
                                        if (linkedHashMap8 == null) {
                                            linkedHashMap8 = new LinkedHashMap();
                                            extra.put("tasks-anime", linkedHashMap8);
                                        }
                                        Map mapC8 = kotlin.jvm.internal.m0.c(linkedHashMap8);
                                        if (lVar != null) {
                                            lVar.invoke(mapC8);
                                        }
                                        Long l36 = (Long) fVar2.f345402h.f436542a;
                                        kotlin.jvm.internal.o.d(l36);
                                        String str71 = str66;
                                        mapC8.put("pid-all-load", Integer.valueOf(fi5.d.b(fVar2.e(l36.longValue(), j17))));
                                        int i57 = 0;
                                        for (Object obj6 : fVar2.c()) {
                                            int i58 = i57 + 1;
                                            if (i57 < 0) {
                                                ph5.c0.p();
                                                throw null;
                                            }
                                            rg.r1 r1Var3 = (rg.r1) obj6;
                                            if (i57 >= 5) {
                                                fVar = fVar2;
                                                i16 = i58;
                                                str4 = str70;
                                                str5 = str60;
                                                str6 = str71;
                                            } else {
                                                Long l37 = (Long) r1Var3.f345385f.f436542a;
                                                kotlin.jvm.internal.o.d(l37);
                                                String str72 = str70;
                                                String str73 = str60;
                                                int iB2 = fi5.d.b(fVar2.e(l37.longValue(), j17));
                                                String str74 = r1Var3.f345383d;
                                                if (i57 == 0) {
                                                    Fa(str74, iB2, extra);
                                                }
                                                mapC8.put(str59 + i58, str74);
                                                mapC8.put(str59 + i58 + str67, Integer.valueOf(iB2));
                                                StringBuilder sb13 = new StringBuilder(str59);
                                                sb13.append(i58);
                                                str4 = str72;
                                                sb13.append(str4);
                                                String string6 = sb13.toString();
                                                fVar = fVar2;
                                                Number number16 = r1Var3.f345385f.f436542a;
                                                i16 = i58;
                                                str5 = str73;
                                                kotlin.jvm.internal.o.f(number16, str5);
                                                mapC8.put(string6, number16);
                                                mapC8.put(str37 + str74 + str67, Integer.valueOf(iB2));
                                                StringBuilder sb14 = new StringBuilder(str37);
                                                sb14.append(str74);
                                                str6 = str71;
                                                sb14.append(str6);
                                                String string7 = sb14.toString();
                                                Number number17 = r1Var3.f345384e.f436542a;
                                                kotlin.jvm.internal.o.f(number17, str5);
                                                mapC8.put(string7, number17);
                                            }
                                            fVar2 = fVar;
                                            i57 = i16;
                                            str60 = str5;
                                            str71 = str6;
                                            str70 = str4;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                String str75 = "-time";
                                if (snapshot instanceof rg.s3) {
                                    rg.s3 s3Var2 = (rg.s3) snapshot;
                                    if (!s3Var2.c().isEmpty()) {
                                        Object linkedHashMap9 = extra.get("tasks-traversal");
                                        if (linkedHashMap9 == null) {
                                            linkedHashMap9 = new LinkedHashMap();
                                            extra.put("tasks-traversal", linkedHashMap9);
                                        }
                                        Map mapC9 = kotlin.jvm.internal.m0.c(linkedHashMap9);
                                        if (lVar != null) {
                                            lVar.invoke(mapC9);
                                        }
                                        Long l38 = (Long) s3Var2.f345402h.f436542a;
                                        kotlin.jvm.internal.o.d(l38);
                                        String str76 = str66;
                                        mapC9.put("pid-all-load", Integer.valueOf(fi5.d.b(s3Var2.e(l38.longValue(), j17))));
                                        int i59 = 0;
                                        for (Object obj7 : s3Var2.c()) {
                                            int i66 = i59 + 1;
                                            if (i59 < 0) {
                                                ph5.c0.p();
                                                throw null;
                                            }
                                            rg.r1 r1Var4 = (rg.r1) obj7;
                                            if (i59 >= 5) {
                                                s3Var = s3Var2;
                                                str = str67;
                                                str3 = str76;
                                                str2 = str75;
                                            } else {
                                                Long l39 = (Long) r1Var4.f345385f.f436542a;
                                                kotlin.jvm.internal.o.d(l39);
                                                String str77 = str75;
                                                String str78 = str67;
                                                int iB3 = fi5.d.b(s3Var2.e(l39.longValue(), j17));
                                                String str79 = r1Var4.f345383d;
                                                if (i59 == 0) {
                                                    Fa(str79, iB3, extra);
                                                }
                                                mapC9.put(str59 + i66, str79);
                                                Integer numValueOf = Integer.valueOf(iB3);
                                                StringBuilder sb15 = new StringBuilder(str59);
                                                sb15.append(i66);
                                                s3Var = s3Var2;
                                                str = str78;
                                                sb15.append(str);
                                                mapC9.put(sb15.toString(), numValueOf);
                                                StringBuilder sb16 = new StringBuilder(str59);
                                                sb16.append(i66);
                                                str2 = str77;
                                                sb16.append(str2);
                                                String string8 = sb16.toString();
                                                Number number18 = r1Var4.f345385f.f436542a;
                                                kotlin.jvm.internal.o.f(number18, str60);
                                                mapC9.put(string8, number18);
                                                mapC9.put(str37 + str79 + str, Integer.valueOf(iB3));
                                                StringBuilder sb17 = new StringBuilder(str37);
                                                sb17.append(str79);
                                                str3 = str76;
                                                sb17.append(str3);
                                                String string9 = sb17.toString();
                                                Number number19 = r1Var4.f345384e.f436542a;
                                                kotlin.jvm.internal.o.f(number19, str60);
                                                mapC9.put(string9, number19);
                                            }
                                            str76 = str3;
                                            i59 = i66;
                                            str75 = str2;
                                            j17 = j16;
                                            str67 = str;
                                            s3Var2 = s3Var;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            rg.a0 a0Var2 = (rg.a0) snapshot;
                            if (!a0Var2.c().isEmpty()) {
                                Object linkedHashMap10 = extra.get("tasks-chore");
                                if (linkedHashMap10 == null) {
                                    linkedHashMap10 = new LinkedHashMap();
                                    extra.put("tasks-chore", linkedHashMap10);
                                }
                                Map mapC10 = kotlin.jvm.internal.m0.c(linkedHashMap10);
                                if (lVar != null) {
                                    lVar.invoke(mapC10);
                                }
                                Long l46 = (Long) a0Var2.f345402h.f436542a;
                                kotlin.jvm.internal.o.d(l46);
                                mapC10.put("pid-all-load", Integer.valueOf(fi5.d.b(a0Var2.e(l46.longValue(), j17))));
                                int i67 = 0;
                                for (Object obj8 : a0Var2.c()) {
                                    int i68 = i67 + 1;
                                    if (i67 < 0) {
                                        ph5.c0.p();
                                        throw null;
                                    }
                                    rg.r1 r1Var5 = (rg.r1) obj8;
                                    if (i67 >= 5) {
                                        a0Var = a0Var2;
                                        str7 = str37;
                                        str8 = str66;
                                    } else {
                                        Long l47 = (Long) r1Var5.f345385f.f436542a;
                                        kotlin.jvm.internal.o.d(l47);
                                        String str80 = str37;
                                        String str81 = str66;
                                        int iB4 = fi5.d.b(a0Var2.e(l47.longValue(), j17));
                                        String str82 = r1Var5.f345383d;
                                        if (i67 == 0) {
                                            Fa(str82, iB4, extra);
                                        }
                                        mapC10.put(str59 + i68, str82);
                                        a0Var = a0Var2;
                                        mapC10.put(str59 + i68 + str67, Integer.valueOf(iB4));
                                        Number number20 = r1Var5.f345385f.f436542a;
                                        kotlin.jvm.internal.o.f(number20, str60);
                                        mapC10.put(str59 + i68 + "-time", number20);
                                        str7 = str80;
                                        mapC10.put(str7 + str82 + str67, Integer.valueOf(iB4));
                                        StringBuilder sb18 = new StringBuilder(str7);
                                        sb18.append(str82);
                                        str8 = str81;
                                        sb18.append(str8);
                                        String string10 = sb18.toString();
                                        Number number21 = r1Var5.f345384e.f436542a;
                                        kotlin.jvm.internal.o.f(number21, str60);
                                        mapC10.put(string10, number21);
                                    }
                                    a0Var2 = a0Var;
                                    str66 = str8;
                                    i67 = i68;
                                    str37 = str7;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
