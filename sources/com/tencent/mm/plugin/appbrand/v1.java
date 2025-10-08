package com.tencent.mm.plugin.appbrand;

import com.tencent.luggage.sdk.processes.main.LuggagePopRuntimeTask;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandStashRuntimeTask;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class v1 {

    /* renamed from: a */
    public static final ConcurrentHashMap f85385a = new ConcurrentHashMap();

    public static final k6 a(AppBrandInitConfigWC cfg, xb container) {
        kotlin.jvm.internal.o.g(cfg, "cfg");
        kotlin.jvm.internal.o.g(container, "container");
        k6 k6Var = (k6) f85385a.remove(cfg.f72848d);
        if (k6Var != null) {
            new LuggagePopRuntimeTask(k6Var).e();
            if (!b(k6Var, "stashed")) {
                return null;
            }
            k6Var.m1(container);
            return k6Var;
        }
        k6 k6VarB = l.b(cfg.f72848d);
        if (k6VarB != null) {
            if ((AppBrandRuntimeWCAccessible.e(k6VarB) || k6VarB.t0()) && ((k6VarB.f70464e == null || !k6VarB.u0()) && b(k6VarB, "preferPersistent"))) {
                k6VarB.m1(container);
                return k6VarB;
            }
        }
        return null;
    }

    public static final boolean b(k6 k6Var, String str) {
        boolean z16;
        Boolean[] boolArr = {Boolean.valueOf(k6Var.o0()), Boolean.valueOf(!k6Var.R), Boolean.valueOf(!k6Var.q0())};
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSharedPersistentRuntimeStore", "pollOrCreate, existed runtime[" + k6Var.f70470m + "], reason[" + str + "] conditions[" + ym5.a.c(boolArr, "{}") + ']', null);
        Boolean bool = Boolean.TRUE;
        int i16 = 0;
        while (true) {
            if (i16 >= 3) {
                z16 = true;
                break;
            }
            if (!kotlin.jvm.internal.o.b(boolArr[i16], bool)) {
                z16 = false;
                break;
            }
            i16++;
        }
        return z16;
    }

    public static final void c(k6 runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSharedPersistentRuntimeStore", "stash " + runtime, null);
        if (!(runtime.f70464e instanceof ob1.a)) {
            runtime.m1(null);
        }
        ConcurrentHashMap concurrentHashMap = f85385a;
        String str = runtime.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        concurrentHashMap.put(str, runtime);
        new AppBrandStashRuntimeTask(runtime).e();
    }
}
