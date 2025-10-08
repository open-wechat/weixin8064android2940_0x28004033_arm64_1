package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.autogen.mmdata.rpt.WALifeCycleTimeAxisItemStruct;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.o2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class u1 implements y81.e {

    /* renamed from: a */
    public static final u1 f83278a;

    /* renamed from: b */
    public static final ConcurrentHashMap f83279b;

    /* renamed from: c */
    public static final ConcurrentHashMap f83280c;

    static {
        u1 u1Var = new u1();
        f83278a = u1Var;
        f83279b = new ConcurrentHashMap();
        f83280c = new ConcurrentHashMap();
        b();
        y81.m mVarC = com.tencent.mm.plugin.appbrand.keylogger.b0.c(KSProcessWeAppLaunch.class, "mp");
        kotlin.jvm.internal.o.d(mVarC);
        u1Var.h(mVarC);
    }

    public static final boolean a() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return DebuggerShell.f73159d || vs4.c.a();
    }

    public static final void b() {
        if (DebuggerShell.f73159d && a()) {
            try {
                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(true), a0.class, null);
                rl3.a.f346852a = true;
                m2.f182328a = 0;
                o2 o2Var = m2.f182329b;
                if (o2Var != null) {
                    o2Var.setConsoleLogOpen(0L, true);
                }
            } catch (Throwable th6) {
                rl3.a.f346852a = true;
                throw th6;
            }
        }
    }

    public static final void d(WALifeCycleTimeAxisItemStruct wALifeCycleTimeAxisItemStruct) {
        kotlin.jvm.internal.o.g(wALifeCycleTimeAxisItemStruct, "<this>");
        boolean z16 = DebuggerShell.f73159d;
        String strM = wALifeCycleTimeAxisItemStruct.m();
        com.tencent.mm.plugin.appbrand.report.d dVar = com.tencent.mm.plugin.appbrand.report.d.f82743a;
        kotlin.jvm.internal.o.d(strM);
        dVar.c(19175, z16 ? 1 : 0, z16, z16, z16, strM);
    }

    public static final WALifeCycleTimeAxisItemStruct f(String str, String str2, y81.a aVar) {
        WALifeCycleTimeAxisItemStruct wALifeCycleTimeAxisItemStruct = new WALifeCycleTimeAxisItemStruct();
        wALifeCycleTimeAxisItemStruct.f59031d = wALifeCycleTimeAxisItemStruct.b("InstanceId", str, true);
        wALifeCycleTimeAxisItemStruct.f59032e = wALifeCycleTimeAxisItemStruct.b("Appid", str2, true);
        y81.h hVar = (y81.h) aVar;
        wALifeCycleTimeAxisItemStruct.f59034g = wALifeCycleTimeAxisItemStruct.b("EventName", hVar.f432836b, true);
        y81.a aVar2 = (y81.a) f83280c.get(aVar);
        wALifeCycleTimeAxisItemStruct.f59036i = wALifeCycleTimeAxisItemStruct.b("Parent", aVar2 == null ? null : KSProcessWeAppLaunch.stepLaunch == aVar2 ? "StartUp" : ((y81.h) aVar2).f432836b, true);
        String str3 = hVar.f432839e;
        kotlin.jvm.internal.o.f(str3, "desc(...)");
        if (wk5.n0.y(str3, "(Global)", false)) {
            wALifeCycleTimeAxisItemStruct.f59037j = 0L;
        } else if (wk5.n0.y(str3, "(View)", false)) {
            wALifeCycleTimeAxisItemStruct.f59037j = 1L;
        } else if (wk5.n0.y(str3, "(Service)", false)) {
            wALifeCycleTimeAxisItemStruct.f59037j = 2L;
        } else {
            wALifeCycleTimeAxisItemStruct.f59037j = 3L;
        }
        return wALifeCycleTimeAxisItemStruct;
    }

    public final r4 c() {
        return r4.I("WAKeyStepKvLogger_RUNNING_PROCESS", 2, null);
    }

    public final void e(String str, y81.a aVar, long j16, s1 s1Var) {
        String str2;
        long j17;
        if (!a() || aVar == null || str == null) {
            return;
        }
        if (DebuggerShell.f73159d) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(true), a0.class, null);
        }
        if (c().getBoolean(str, false) && (str2 = (String) f83279b.get(str)) != null) {
            if (aVar instanceof y81.n) {
                WALifeCycleTimeAxisItemStruct wALifeCycleTimeAxisItemStructF = f(str2, str, aVar);
                wALifeCycleTimeAxisItemStructF.f59034g = wALifeCycleTimeAxisItemStructF.b("EventName", "StartUp", true);
                wALifeCycleTimeAxisItemStructF.f59035h = 0L;
                wALifeCycleTimeAxisItemStructF.f59033f = System.currentTimeMillis();
                d(wALifeCycleTimeAxisItemStructF);
                return;
            }
            if (aVar instanceof y81.i) {
                WALifeCycleTimeAxisItemStruct wALifeCycleTimeAxisItemStructF2 = f(str2, str, aVar);
                wALifeCycleTimeAxisItemStructF2.f59034g = wALifeCycleTimeAxisItemStructF2.b("EventName", "StartUp", true);
                wALifeCycleTimeAxisItemStructF2.f59035h = 1L;
                wALifeCycleTimeAxisItemStructF2.f59033f = System.currentTimeMillis();
                d(wALifeCycleTimeAxisItemStructF2);
                return;
            }
            if (t1.f83269a[s1Var.ordinal()] == 3) {
                r4 r4VarC = c();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append("__SPLITOR_PROCESS_REPORTED_STARTED__");
                String str3 = ((y81.h) aVar).f432836b;
                sb6.append(str3);
                if (r4VarC.f(sb6.toString())) {
                    return;
                }
                m2.j("MicroMsg.AppBrand.WAKeyStepKvLogger", "onStepStart id:" + str + " step:" + str3, null);
                WALifeCycleTimeAxisItemStruct wALifeCycleTimeAxisItemStructF3 = f(str2, str, aVar);
                wALifeCycleTimeAxisItemStructF3.f59035h = 0L;
                wALifeCycleTimeAxisItemStructF3.f59033f = System.currentTimeMillis();
                d(wALifeCycleTimeAxisItemStructF3);
                c().putLong(str + "__SPLITOR_PROCESS_REPORTED_STARTED__" + str3, System.currentTimeMillis());
                return;
            }
            r4 r4VarC2 = c();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str);
            sb7.append("__SPLITOR_PROCESS_REPORTED_STARTED__");
            String str4 = ((y81.h) aVar).f432836b;
            sb7.append(str4);
            if (r4VarC2.f(sb7.toString())) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                j17 = jCurrentTimeMillis - c().getLong(str + "__SPLITOR_PROCESS_REPORTED_STARTED__" + str4, jCurrentTimeMillis);
            } else {
                j17 = j16;
            }
            int iOrdinal = s1Var.ordinal();
            if (iOrdinal == 1) {
                m2.j("MicroMsg.AppBrand.WAKeyStepKvLogger", "onStepOK id:" + str + " step:" + str4 + " cost:" + j17, null);
            } else if (iOrdinal == 2) {
                m2.j("MicroMsg.AppBrand.WAKeyStepKvLogger", "onStepFail id:" + str + " step:" + str4 + " cost:" + j17, null);
            }
            if (j17 <= 0) {
                WALifeCycleTimeAxisItemStruct wALifeCycleTimeAxisItemStructF4 = f(str2, str, aVar);
                wALifeCycleTimeAxisItemStructF4.f59035h = 2L;
                wALifeCycleTimeAxisItemStructF4.f59033f = System.currentTimeMillis();
                d(wALifeCycleTimeAxisItemStructF4);
                return;
            }
            WALifeCycleTimeAxisItemStruct wALifeCycleTimeAxisItemStructF5 = f(str2, str, aVar);
            wALifeCycleTimeAxisItemStructF5.f59035h = s1.f83263e == s1Var ? 1L : 3L;
            wALifeCycleTimeAxisItemStructF5.f59033f = System.currentTimeMillis();
            d(wALifeCycleTimeAxisItemStructF5);
            if (c().f(str + "__SPLITOR_PROCESS_REPORTED_STARTED__" + str4)) {
                return;
            }
            WALifeCycleTimeAxisItemStruct wALifeCycleTimeAxisItemStructF6 = f(str2, str, aVar);
            wALifeCycleTimeAxisItemStructF6.f59035h = 0L;
            wALifeCycleTimeAxisItemStructF6.f59033f = System.currentTimeMillis() - j17;
            d(wALifeCycleTimeAxisItemStructF6);
        }
    }

    public final void g(String str, String instanceId) {
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        if (str == null || str.length() == 0) {
            return;
        }
        f83279b.put(str, instanceId);
    }

    public final void h(y81.m mVar) {
        Iterable<y81.m> iterable = mVar.f432849b;
        if (iterable == null) {
            iterable = ph5.p0.f327427d;
        }
        for (y81.m mVar2 : iterable) {
            List list = mVar2.f432849b;
            if (!(list == null || list.isEmpty())) {
                f83278a.h(mVar2);
            }
            if (mVar.b() != null) {
                y81.a aVarB = mVar2.b();
                kotlin.jvm.internal.o.d(aVarB);
                y81.a aVarB2 = mVar.b();
                kotlin.jvm.internal.o.d(aVarB2);
                f83280c.put(aVarB, aVarB2);
            }
        }
    }
}
