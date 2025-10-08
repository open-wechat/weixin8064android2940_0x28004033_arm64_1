package com.tencent.mm.plugin.appbrand.task;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import c71.b2;
import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.app.l2;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.app.a2;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandFinishMessage;
import com.tencent.mm.plugin.appbrand.ui.s7;
import com.tencent.mm.plugin.appbrand.ui.v9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class s0 extends com.tencent.luggage.sdk.processes.r implements l2 {

    /* renamed from: h */
    public static final f0 f83978h;

    /* renamed from: i */
    public static s0 f83979i;

    /* renamed from: m */
    public static final int f83980m;

    /* renamed from: g */
    public boolean f83981g = true;

    static {
        f0 f0Var = new f0(null);
        f83978h = f0Var;
        je.a.a(f0Var);
        f83980m = 1;
    }

    public static final s0 B() {
        return f83978h.a();
    }

    public static final void C(s0 s0Var, AppBrandInitConfigWC appBrandInitConfigWC, j jVar, Intent intent) {
        s0Var.getClass();
        if (!appBrandInitConfigWC.Y1) {
            a2 a2Var = a2.f70660d;
            a2Var.getClass();
            kotlin.jvm.internal.o.g(intent, "intent");
            ComponentName component = intent.getComponent();
            a2Var.fa(appBrandInitConfigWC, component != null ? component.getClassName() : null);
        }
        v9.f85060b.removeCallbacksAndMessages(null);
    }

    public static final void D(s0 s0Var, Context context, Intent intent, com.tencent.luggage.sdk.processes.w params, com.tencent.luggage.sdk.processes.x strategy, com.tencent.luggage.sdk.processes.s appRecord) {
        s0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(strategy, "strategy");
        kotlin.jvm.internal.o.g(appRecord, "appRecord");
        m2.j("Luggage.LuggageMiniProgramProcessManager", "onStartWxaApp--START-- strategy:" + strategy + ", app:" + appRecord, null);
        s0Var.v(new com.tencent.luggage.sdk.processes.p(context, intent, strategy, appRecord));
    }

    public final int[] E() {
        ICommLibReader iCommLibReader;
        List<com.tencent.luggage.sdk.processes.s> listA = a();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listA, 10));
        for (com.tencent.luggage.sdk.processes.s sVar : listA) {
            n nVar = sVar instanceof n ? (n) sVar : null;
            arrayList.add(Integer.valueOf((nVar == null || (iCommLibReader = nVar.f83895o) == null) ? 0 : iCommLibReader.i()));
        }
        return ph5.n0.P0(arrayList);
    }

    public j F(LuggageServiceType serviceType) {
        kotlin.jvm.internal.o.g(serviceType, "serviceType");
        if (K(serviceType)) {
            m2.j("MicroMsg.AppBrandProcessesManager", "tryPreloadNextTaskProcess serviceType = [%s] reachedMaxLimit", serviceType);
            return null;
        }
        if (!s7.a()) {
            return (j) l(k(), serviceType);
        }
        List listK = k();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (!(((j) obj) instanceof m)) {
                arrayList.add(obj);
            }
        }
        return (j) l(arrayList, serviceType);
    }

    public void G(String appId, y0 params, di5.l ret) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(ret, "ret");
        StringBuilder sb6 = new StringBuilder("getAvailableTaskToPreRender appId:");
        sb6.append(appId);
        sb6.append(", mode:");
        AppBrandInitConfigWC appBrandInitConfigWC = params.f84004d;
        sb6.append(appBrandInitConfigWC.M1);
        sb6.append(", instanceId:");
        sb6.append(appBrandInitConfigWC.f28808w);
        Object obj = null;
        m2.j("MicroMsg.AppBrandProcessesManager", sb6.toString(), null);
        if (com.tencent.luggage.sdk.launching.p.HEADLESS == appBrandInitConfigWC.M1 || (this instanceof w0)) {
            ret.invoke(m(appId, params, LuggageServiceType.f29142e));
            return;
        }
        List listK = k();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listK) {
            if (!(((j) obj2) instanceof m)) {
                arrayList.add(obj2);
            }
        }
        if (!kotlin.jvm.internal.o.b("wxb1320569c2a2b6d2", appId) || 1190 != params.f84005e.f82713f) {
            ret.invoke(n(arrayList, appId, params, LuggageServiceType.f29142e));
            return;
        }
        Iterator it = k().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((j) next) instanceof m) {
                obj = next;
                break;
            }
        }
        j jVar = (j) obj;
        if (jVar == null) {
            jVar = (j) n(arrayList, appId, params, LuggageServiceType.f29142e);
        }
        ret.invoke(jVar);
    }

    public final AppBrandInitConfigWC H(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            com.tencent.luggage.sdk.processes.s sVarC = c(str, -1);
            kotlin.jvm.internal.o.d(sVarC);
            String strI = ((j) f(sVarC)).i();
            kotlin.jvm.internal.o.d(strI);
            AppBrandProcessesManager$AppInitConfigParcelWrapper appBrandProcessesManager$AppInitConfigParcelWrapper = (AppBrandProcessesManager$AppInitConfigParcelWrapper) com.tencent.mm.ipcinvoker.f.b(strI, new IPCString(str), g0.f83827a);
            if (appBrandProcessesManager$AppInitConfigParcelWrapper == null) {
                return null;
            }
            AppBrandInitConfigWC appBrandInitConfigWC = appBrandProcessesManager$AppInitConfigParcelWrapper.f83789d;
            appBrandInitConfigWC.R1 = appBrandProcessesManager$AppInitConfigParcelWrapper.f83790e;
            return appBrandInitConfigWC;
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandProcessesManager", "getInitConfigOfRunningApp findProcess get exception:" + e16, null);
            return null;
        }
    }

    public com.tencent.luggage.sdk.processes.h I(String appId, com.tencent.luggage.sdk.processes.w wVar) {
        y0 params = (y0) wVar;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(params, "params");
        b2.a(appId);
        return (j) m(appId, params, params.f29213b ? LuggageServiceType.f29143f : LuggageServiceType.f29142e);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean J(com.tencent.mm.plugin.appbrand.task.y0 r22) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.task.s0.J(com.tencent.mm.plugin.appbrand.task.y0):boolean");
    }

    public final boolean K(LuggageServiceType serviceType) {
        int i16;
        kotlin.jvm.internal.o.g(serviceType, "serviceType");
        List listK = k();
        if ((listK instanceof Collection) && listK.isEmpty()) {
            i16 = 0;
        } else {
            Iterator it = listK.iterator();
            i16 = 0;
            while (it.hasNext()) {
                if ((((j) it.next()).f29158c == serviceType) && (i16 = i16 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        if (i16 > t0.a(serviceType)) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                String strZ1 = x8.z1("TaskManager count the serviceType [%s] in TASK_LIST, count = [%d], but max limit = [%d]", serviceType.name(), Integer.valueOf(i16), Integer.valueOf(t0.a(serviceType)));
                kotlin.jvm.internal.o.f(strZ1, "safeFormatString(...)");
                throw new IllegalStateException(strZ1.toString());
            }
        }
        return i16 >= t0.a(serviceType);
    }

    public oh5.l L(com.tencent.luggage.sdk.processes.s record, com.tencent.luggage.sdk.processes.w wVar) {
        y0 params = (y0) wVar;
        kotlin.jvm.internal.o.g(record, "record");
        kotlin.jvm.internal.o.g(params, "params");
        if (params.f84004d.E1) {
            return new oh5.l(com.tencent.luggage.sdk.processes.x.f29216e, f(record));
        }
        com.tencent.luggage.sdk.processes.h hVarF = f(record);
        com.tencent.luggage.sdk.processes.x xVar = com.tencent.luggage.sdk.processes.x.f29216e;
        record.f29204e = true;
        return new oh5.l(xVar, hVarF);
    }

    public final void M(di5.l messageFactory) {
        kotlin.jvm.internal.o.g(messageFactory, "messageFactory");
        for (j jVar : k()) {
            Iterator it = jVar.h().iterator();
            while (it.hasNext()) {
                LuggageClientProcessMessage luggageClientProcessMessage = (LuggageClientProcessMessage) messageFactory.invoke((com.tencent.luggage.sdk.processes.s) it.next());
                if (luggageClientProcessMessage != null) {
                    com.tencent.luggage.sdk.processes.h.q(jVar, luggageClientProcessMessage, null, 2, null);
                }
            }
        }
    }

    public final void N(String appId, di5.l messageFactory) {
        LuggageClientProcessMessage luggageClientProcessMessage;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(messageFactory, "messageFactory");
        com.tencent.luggage.sdk.processes.s sVar = (com.tencent.luggage.sdk.processes.s) ph5.z.L(j(appId, -1));
        if (sVar == null || (luggageClientProcessMessage = (LuggageClientProcessMessage) messageFactory.invoke(sVar)) == null) {
            return;
        }
        com.tencent.luggage.sdk.processes.h.q(f(sVar), luggageClientProcessMessage, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0161 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v9, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O(com.tencent.luggage.sdk.processes.LuggageServiceType r25, com.tencent.mm.plugin.appbrand.service.r5 r26) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.task.s0.O(com.tencent.luggage.sdk.processes.LuggageServiceType, com.tencent.mm.plugin.appbrand.service.r5):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x00c0  */
    @Override // com.tencent.luggage.sdk.processes.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.luggage.sdk.processes.h m(java.lang.String r6, com.tencent.luggage.sdk.processes.w r7, com.tencent.luggage.sdk.processes.LuggageServiceType r8) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.task.s0.m(java.lang.String, com.tencent.luggage.sdk.processes.w, com.tencent.luggage.sdk.processes.LuggageServiceType):com.tencent.luggage.sdk.processes.h");
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        this.f83981g = false;
        m2.j("MicroMsg.AppBrandProcessesManager", "onAppBackground(" + str + ')', null);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        this.f83981g = true;
        m2.j("MicroMsg.AppBrandProcessesManager", "onAppForeground(" + str + ')', null);
    }

    @Override // com.tencent.luggage.sdk.processes.r
    public void w(com.tencent.luggage.sdk.processes.s record) {
        kotlin.jvm.internal.o.g(record, "record");
        m2.j("MicroMsg.AppBrandProcessesManager", "sendFinishMessage record:" + record + ", stack:" + Log.getStackTraceString(new Throwable()), null);
        com.tencent.luggage.sdk.processes.h.q(f(record), new AppBrandFinishMessage(record.f29200a, record.f29207h, false), null, 2, null);
    }
}
