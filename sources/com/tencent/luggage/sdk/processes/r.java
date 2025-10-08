package com.tencent.luggage.sdk.processes;

import android.content.Context;
import android.util.ArraySet;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandKillByClientMessage;
import com.tencent.mm.plugin.appbrand.task.j0;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;
import oh5.f0;
import ph5.d0;
import ph5.h0;
import ph5.n0;
import rd5.t0;
import zc1.e0;

/* loaded from: classes8.dex */
public abstract class r {

    /* renamed from: e */
    public static final byte[] f29197e = new byte[0];

    /* renamed from: f */
    public static r f29198f;

    /* renamed from: d */
    public final oh5.g f29199d = oh5.h.a(new j(this));

    public static boolean A(r rVar, String appId, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: taskAlive");
        }
        if ((i17 & 2) != 0) {
            i16 = -1;
        }
        rVar.getClass();
        kotlin.jvm.internal.o.g(appId, "appId");
        return rVar.c(appId, i16) != null;
    }

    public static /* synthetic */ void u(r rVar, String str, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: killByAppId");
        }
        if ((i17 & 2) != 0) {
            i16 = -1;
        }
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        rVar.t(str, i16, z16);
    }

    public static x y(r rVar, Context context, w wVar, e0 e0Var, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startApp");
        }
        if ((i16 & 1) != 0) {
            context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
        }
        if ((i16 & 4) != 0) {
            e0Var = null;
        }
        if ((i16 & 8) != 0) {
            lVar = null;
        }
        return rVar.x(context, wVar, e0Var, lVar);
    }

    public final List a() {
        List listK = k();
        ArrayList arrayList = new ArrayList();
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            h0.u(arrayList, ((h) it.next()).h());
        }
        return arrayList;
    }

    public final void b(String excludeInstanceId, String appId) {
        kotlin.jvm.internal.o.g(excludeInstanceId, "excludeInstanceId");
        kotlin.jvm.internal.o.g(appId, "appId");
        Iterator it = k().iterator();
        while (it.hasNext()) {
            ((h) it.next()).c(excludeInstanceId, appId, true);
        }
    }

    public final s c(String appId, int i16) {
        s sVarE;
        kotlin.jvm.internal.o.g(appId, "appId");
        if (appId.length() == 0) {
            return null;
        }
        List<h> listK = k();
        ArrayList arrayList = new ArrayList(d0.q(listK, 10));
        for (h hVar : listK) {
            if ((hVar != null && hVar.l()) && (sVarE = hVar.e(appId, i16)) != null) {
                return sVarE;
            }
            arrayList.add(f0.f319900a);
        }
        return null;
    }

    public final s d(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        List<h> listK = k();
        ArrayList arrayList = new ArrayList(d0.q(listK, 10));
        for (h hVar : listK) {
            if (hVar != null && hVar.l()) {
                for (s sVar : hVar.h()) {
                    if (kotlin.jvm.internal.o.b(sVar.f29207h, str)) {
                        return sVar;
                    }
                }
            }
            arrayList.add(f0.f319900a);
        }
        return null;
    }

    public final h e(int i16) {
        return (h) k().get(i16);
    }

    public final h f(s record) {
        Object next;
        kotlin.jvm.internal.o.g(record, "record");
        Iterator it = k().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ArrayList) ((h) next).h()).contains(record)) {
                break;
            }
        }
        h hVar = (h) next;
        if (hVar != null) {
            return hVar;
        }
        throw new y();
    }

    public final h g(String appId) {
        Object next;
        kotlin.jvm.internal.o.g(appId, "appId");
        Iterator it = k().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ArrayList) ((h) next).g()).contains(appId)) {
                break;
            }
        }
        return (h) next;
    }

    public final List h(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        List listK = k();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (((Boolean) predicate.invoke((h) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void i(String appId, int i16, di5.l command) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(command, "command");
        List listK = k();
        ArrayList<s> arrayList = new ArrayList();
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            s sVarF = h.f((h) it.next(), appId, 0, 2, null);
            if (sVarF != null) {
                arrayList.add(sVarF);
            }
        }
        if (arrayList.isEmpty()) {
            m2.s("Luggage.LuggageMiniProgramProcessManager", "findRecords: ([%s][%s]) not found", appId, Integer.valueOf(i16));
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (s sVar : arrayList) {
            if (sVar.f29204e) {
                linkedList.add(sVar);
            } else {
                linkedList2.add(sVar);
            }
        }
        if (arrayList.size() > 2 || linkedList.size() > 1 || linkedList2.size() > 1) {
            String str = String.format("records(%s %d) size[%d] persistent size[%d] !persistent size[%d]", Arrays.copyOf(new Object[]{appId, Integer.valueOf(i16), Integer.valueOf(arrayList.size()), Integer.valueOf(linkedList.size()), Integer.valueOf(linkedList2.size())}, 5));
            kotlin.jvm.internal.o.f(str, "format(...)");
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.e("Luggage.LuggageMiniProgramProcessManager", str, null);
        }
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            s sVar2 = (s) it5.next();
            if (i16 < 0 || sVar2.f29201b == i16) {
                kotlin.jvm.internal.o.d(sVar2);
                command.invoke(sVar2);
                return;
            }
        }
        Iterator it6 = linkedList.iterator();
        while (it6.hasNext()) {
            s sVar3 = (s) it6.next();
            if (i16 < 0 || sVar3.f29201b == i16) {
                kotlin.jvm.internal.o.d(sVar3);
                command.invoke(sVar3);
                return;
            }
        }
    }

    public final s[] j(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        ArrayList arrayList = new ArrayList();
        i(appId, i16, new l(arrayList));
        return (s[]) arrayList.toArray(new s[0]);
    }

    public final List k() {
        return (List) ((oh5.n) this.f29199d).getValue();
    }

    public final h l(List availableProcess, LuggageServiceType serviceType) {
        h hVar;
        Class cls;
        Object next;
        Object next2;
        Class cls2;
        kotlin.jvm.internal.o.g(availableProcess, "availableProcess");
        kotlin.jvm.internal.o.g(serviceType, "serviceType");
        if (!(serviceType != LuggageServiceType.f29144g)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : availableProcess) {
            h hVar2 = (h) obj;
            if (serviceType == hVar2.f29158c && hVar2.k()) {
                arrayList.add(obj);
            }
        }
        String simpleName = null;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                if (((h) next2).l()) {
                    break;
                }
            }
            hVar = (h) next2;
            if (hVar == null) {
                hVar = (h) n0.V(arrayList);
            }
            Object[] objArr = new Object[2];
            objArr[0] = (hVar == null || (cls2 = ((com.tencent.mm.plugin.appbrand.task.j) hVar).f83863h) == null) ? null : cls2.getSimpleName();
            objArr[1] = serviceType;
            m2.j("Luggage.LuggageMiniProgramProcessManager", "getAvailableTaskToPreload found empty task[%s], which can be used as [%s]", objArr);
        } else {
            hVar = null;
        }
        if (hVar == null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : availableProcess) {
                h hVar3 = (h) obj2;
                if (hVar3.f29158c == LuggageServiceType.f29144g && hVar3.u(serviceType)) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it5 = arrayList2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    if (((h) next).l()) {
                        break;
                    }
                }
                h hVar4 = (h) next;
                hVar = hVar4 == null ? (h) n0.V(arrayList2) : hVar4;
            }
            Object[] objArr2 = new Object[2];
            objArr2[0] = serviceType;
            if (hVar != null && (cls = ((com.tencent.mm.plugin.appbrand.task.j) hVar).f83863h) != null) {
                simpleName = cls.getSimpleName();
            }
            if (simpleName == null) {
                simpleName = "null";
            }
            objArr2[1] = simpleName;
            m2.j("Luggage.LuggageMiniProgramProcessManager", "getAvailableTaskToPreload serviceType = [%s] not reached max limit , got ui task = [%s]", objArr2);
        }
        return hVar;
    }

    public abstract h m(String str, w wVar, LuggageServiceType luggageServiceType);

    public final h n(List availableProcess, String appId, w params, LuggageServiceType type) {
        Object next;
        Object next2;
        Object next3;
        LuggageServiceType luggageServiceType;
        LuggageServiceType luggageServiceType2;
        kotlin.jvm.internal.o.g(availableProcess, "availableProcess");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(type, "type");
        h hVarG = g(appId);
        if (hVarG != null) {
            return hVarG;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : availableProcess) {
            h hVar = (h) obj;
            boolean zU = hVar.u(type);
            if (zU) {
                hVar.j();
            }
            if (zU) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it.next();
            h hVar2 = (h) next2;
            if (hVar2.k() && hVar2.l() && ((luggageServiceType2 = hVar2.f29158c) == LuggageServiceType.f29144g || luggageServiceType2 == type)) {
                break;
            }
        }
        h hVar3 = (h) next2;
        if (hVar3 == null) {
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it5.next();
                h hVar4 = (h) next3;
                if (hVar4.k() && ((luggageServiceType = hVar4.f29158c) == LuggageServiceType.f29144g || luggageServiceType == type)) {
                    break;
                }
            }
            hVar3 = (h) next3;
        }
        if (hVar3 != null) {
            return hVar3;
        }
        Iterator it6 = arrayList.iterator();
        if (it6.hasNext()) {
            next = it6.next();
            if (it6.hasNext()) {
                Collection collectionH = ((h) next).h();
                ArrayList arrayList2 = new ArrayList(d0.q(collectionH, 10));
                Iterator it7 = collectionH.iterator();
                while (it7.hasNext()) {
                    arrayList2.add(Long.valueOf(((s) it7.next()).f29206g));
                }
                Long l16 = (Long) n0.m0(arrayList2);
                long jLongValue = l16 != null ? l16.longValue() : 0L;
                do {
                    Object next4 = it6.next();
                    Collection collectionH2 = ((h) next4).h();
                    ArrayList arrayList3 = new ArrayList(d0.q(collectionH2, 10));
                    Iterator it8 = collectionH2.iterator();
                    while (it8.hasNext()) {
                        arrayList3.add(Long.valueOf(((s) it8.next()).f29206g));
                    }
                    Long l17 = (Long) n0.m0(arrayList3);
                    long jLongValue2 = l17 != null ? l17.longValue() : 0L;
                    if (jLongValue > jLongValue2) {
                        next = next4;
                        jLongValue = jLongValue2;
                    }
                } while (it6.hasNext());
            }
        }
        kotlin.jvm.internal.o.d(next);
        return (h) next;
    }

    public abstract h[] o();

    public final oh5.l p(List list) {
        Object obj;
        Object next;
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((s) next).f29204e) {
                break;
            }
        }
        s sVar = (s) next;
        if (sVar == null) {
            return new oh5.l(x.f29216e, f((s) n0.V(list)));
        }
        Iterator it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            if (((s) next2).f29204e) {
                obj = next2;
                break;
            }
        }
        kotlin.jvm.internal.o.d(obj);
        h hVarF = f((s) obj);
        sVar.f29204e = false;
        return new oh5.l(x.f29216e, hVarF);
    }

    public final void q(c killType) {
        int i16;
        Object next;
        kotlin.jvm.internal.o.g(killType, "killType");
        if (killType == c.f29148f) {
            s0 s0Var = (s0) this;
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (h hVar : s0Var.k()) {
                String strI = hVar.i();
                if (strI != null) {
                    if (hVar.k()) {
                        concurrentHashMap.putIfAbsent(strI, Boolean.TRUE);
                    } else {
                        concurrentHashMap.put(strI, Boolean.FALSE);
                    }
                }
            }
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                String str = (String) entry.getKey();
                if (((Boolean) entry.getValue()).booleanValue()) {
                    m2.j("Luggage.LuggageMiniProgramProcessManager", "killAll SILENT_IF_INACTIVE kill process(%s)", str);
                    Iterator it = s0Var.k().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (kotlin.jvm.internal.o.b(((h) next).i(), str)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    h hVar2 = (h) next;
                    if (hVar2 != null) {
                        hVar2.m();
                    }
                }
            }
            m2.j("Luggage.LuggageMiniProgramProcessManager", "killAll SILENT_IF_INACTIVE", null);
            LuggageServiceType luggageServiceType = LuggageServiceType.f29143f;
            r5 r5Var = r5.f83589m;
            s0Var.O(luggageServiceType, r5Var);
            s0Var.O(LuggageServiceType.f29142e, r5Var);
            return;
        }
        ArraySet arraySet = new ArraySet();
        Iterator it5 = k().iterator();
        while (true) {
            i16 = 0;
            if (!it5.hasNext()) {
                break;
            }
            h hVar3 = (h) it5.next();
            com.tencent.mm.plugin.appbrand.task.j jVar = (com.tencent.mm.plugin.appbrand.task.j) hVar3;
            jVar.getClass();
            jVar.j();
            if (jVar.l() && !((ArrayList) jVar.g()).isEmpty()) {
                m2.j("MicroMsg.AppBrandMiniProgramProcess", "killAllRuntime process:" + jVar.i() + ", type:" + killType, null);
                Iterator it6 = ((ArrayList) jVar.g()).iterator();
                while (it6.hasNext()) {
                    h.q(jVar, new AppBrandKillByClientMessage((String) it6.next(), killType.ordinal()), null, 2, null);
                }
                i16 = 1;
            }
            if (i16 == 0) {
                arraySet.add(hVar3);
            }
        }
        int iOrdinal = killType.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            ArrayList arrayList = new ArrayList();
            Iterator it7 = arraySet.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                Object next2 = it7.next();
                if (!kotlin.jvm.internal.o.b(((com.tencent.mm.plugin.appbrand.task.j) next2).i() != null ? r8 : "", a3.f181961b)) {
                    arrayList.add(next2);
                }
            }
            com.tencent.mm.plugin.appbrand.task.j[] jVarArr = (com.tencent.mm.plugin.appbrand.task.j[]) arrayList.toArray(new com.tencent.mm.plugin.appbrand.task.j[0]);
            StringBuilder sb6 = new StringBuilder("killEmptyProcesses for type:");
            sb6.append(killType);
            sb6.append(", processes:");
            String string = Arrays.toString(jVarArr);
            kotlin.jvm.internal.o.f(string, "toString(...)");
            sb6.append(string);
            m2.j("MicroMsg.AppBrandProcessesManager", sb6.toString(), null);
            HashSet hashSet = new HashSet();
            int length = jVarArr.length;
            while (i16 < length) {
                com.tencent.mm.plugin.appbrand.task.j jVar2 = jVarArr[i16];
                if (jVar2.l() && !n0.M(hashSet, jVar2.i())) {
                    m2.j("MicroMsg.AppBrandProcessesManager", "killEmptyProcesses for type:" + killType + ", processName:" + jVar2.i() + '}', null);
                    String strI2 = jVar2.i();
                    if (strI2 == null) {
                        strI2 = "";
                    }
                    hashSet.add(strI2);
                    kotlinx.coroutines.l.d(h2.f293122d, p1.f293214a, null, new j0(jVar2, null), 2, null);
                }
                i16++;
            }
        }
    }

    public final void r() {
        h hVarF;
        Iterator it = k().iterator();
        while (it.hasNext()) {
            Iterator it5 = ((ArrayList) ((h) it.next()).h()).iterator();
            while (it5.hasNext()) {
                s sVar = (s) it5.next();
                w(sVar);
                try {
                    hVarF = f(sVar);
                } catch (y unused) {
                    hVarF = null;
                }
                if (hVarF != null) {
                    hVarF.b(sVar);
                }
            }
        }
    }

    public final void s(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        u(this, appId, i16, false, 4, null);
    }

    public final void t(String appId, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        i(appId, i16, new o(z16, this, appId));
    }

    public final void v(Runnable runnable) {
        kotlin.jvm.internal.o.g(runnable, "runnable");
        if (s4.a()) {
            runnable.run();
        } else {
            ((t0) t0.f344539d).B(runnable);
        }
    }

    public abstract void w(s sVar);

    /* JADX WARN: Removed duplicated region for block: B:329:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x06a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.luggage.sdk.processes.x x(android.content.Context r37, com.tencent.luggage.sdk.processes.w r38, zc1.e0 r39, di5.l r40) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.luggage.sdk.processes.r.x(android.content.Context, com.tencent.luggage.sdk.processes.w, zc1.e0, di5.l):com.tencent.luggage.sdk.processes.x");
    }

    public final boolean z(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        return A(this, appId, 0, 2, null);
    }
}
