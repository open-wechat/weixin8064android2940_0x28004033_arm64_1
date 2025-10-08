package ph;

import com.tencent.matrix.lifecycle.IBackgroundStatefulOwner;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessStagedBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppStagedBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import qh.d;
import qh.e;
import qh.h;
import qh.n;
import qh.p;
import rh.c;
import rh.i;
import vi.j;
import vi.m;

/* loaded from: classes11.dex */
public final class b extends xh.b {

    /* renamed from: h, reason: collision with root package name */
    public final a f327121h;

    public b(a memoryCanaryConfig) {
        o.g(memoryCanaryConfig, "memoryCanaryConfig");
        this.f327121h = memoryCanaryConfig;
    }

    @Override // xh.b
    public String b() {
        return "Matrix.MemoryCanaryPlugin";
    }

    @Override // xh.b
    public void e() {
        boolean zD;
        boolean z16;
        if (this.f423598g == 2) {
            j.b("Matrix.MemoryCanaryPlugin", "already started", new Object[0]);
            return;
        }
        super.e();
        try {
            zD = d0.f34247k.d();
        } catch (Throwable th6) {
            j.d("Matrix.MemoryCanaryPlugin", th6, "", new Object[0]);
            zD = false;
        }
        a aVar = this.f327121h;
        if (zD) {
            j.a("Matrix.MemoryCanaryPlugin", "supervisor is " + m.b(this.f423596e), new Object[0]);
            h[] configs = aVar.f327118a;
            o.g(configs, "configs");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (h hVar : configs) {
                Long lValueOf = Long.valueOf(hVar.f336948e);
                Object arrayList = linkedHashMap.get(lValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(lValueOf, arrayList);
                }
                ((List) arrayList).add(hVar);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Iterable iterable = (Iterable) entry.getValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Object obj : iterable) {
                    IBackgroundStatefulOwner iBackgroundStatefulOwner = ((h) obj).f336947d;
                    Object arrayList2 = linkedHashMap2.get(iBackgroundStatefulOwner);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap2.put(iBackgroundStatefulOwner, arrayList2);
                    }
                    ((List) arrayList2).add(obj);
                }
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    long jLongValue = ((Number) entry.getKey()).longValue();
                    IBackgroundStatefulOwner iBackgroundStatefulOwner2 = (IBackgroundStatefulOwner) entry2.getKey();
                    Object[] array = ((Collection) entry2.getValue()).toArray(new h[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    e eVar = new e(jLongValue, iBackgroundStatefulOwner2, (h[]) array);
                    h[] hVarArr = eVar.f336941e;
                    String string = Arrays.toString(hVarArr);
                    o.f(string, "java.util.Arrays.toString(this)");
                    j.c("Matrix.monitor.AppBgSumPssMonitor", string, new Object[0]);
                    int length = hVarArr.length;
                    int i16 = 0;
                    while (true) {
                        if (i16 >= length) {
                            z16 = true;
                            break;
                        } else {
                            if (hVarArr[i16].f336946c) {
                                z16 = false;
                                break;
                            }
                            i16++;
                        }
                    }
                    if (z16) {
                        j.c("Matrix.monitor.AppBgSumPssMonitor", "none enabled", new Object[0]);
                    } else {
                        eVar.f336940d.addLifecycleCallback(new d(eVar));
                    }
                }
            }
        }
        for (p pVar : aVar.f327119b) {
            qh.o oVar = new qh.o(pVar);
            p pVar2 = oVar.f336959c;
            j.c("Matrix.monitor.BackgroundMemoryMonitor", String.valueOf(pVar2), new Object[0]);
            if (pVar2.f336964e) {
                pVar2.f336965f.observeForever(new n(oVar));
            }
        }
        ArrayList arrayList3 = i.f345933a;
        rh.b config = aVar.f327120c;
        o.g(config, "config");
        if (config.f345918a) {
            if (config.f345919b.isEmpty()) {
                throw new IllegalArgumentException("config.delayMillis is empty");
            }
            if (!pg.d.c()) {
                j.b("Matrix.TrimMemoryNotifier", "Matrix NOT installed yet", new Object[0]);
                return;
            }
            pg.d dVarD = pg.d.d();
            o.f(dVarD, "Matrix.with()");
            dVarD.f326958b.registerComponentCallbacks(new rh.h());
            ProcessStagedBackgroundOwner processStagedBackgroundOwner = ProcessStagedBackgroundOwner.INSTANCE;
            ArrayList arrayList4 = i.f345933a;
            rh.d dVar = new rh.d("ProcessStagedBg", processStagedBackgroundOwner, arrayList4, config, false);
            dVar.f345924g.addLifecycleCallback(new c(dVar));
            rh.d dVar2 = new rh.d("ProcessDeepBg", ProcessDeepBackgroundOwner.INSTANCE, arrayList4, config, true);
            dVar2.f345924g.addLifecycleCallback(new c(dVar2));
            AppStagedBackgroundOwner appStagedBackgroundOwner = AppStagedBackgroundOwner.INSTANCE;
            ArrayList arrayList5 = i.f345934b;
            rh.d dVar3 = new rh.d("AppStagedBg", appStagedBackgroundOwner, arrayList5, config, false);
            dVar3.f345924g.addLifecycleCallback(new c(dVar3));
            rh.d dVar4 = new rh.d("AppDeepBg", AppDeepBackgroundOwner.INSTANCE, arrayList5, config, true);
            dVar4.f345924g.addLifecycleCallback(new c(dVar4));
        }
    }
}
