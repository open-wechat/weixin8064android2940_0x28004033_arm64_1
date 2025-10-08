package com.tencent.mm.plugin.appbrand.launching;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class j2 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.k6 f79819a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.e3 f79820b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f79821c;

    public j2(com.tencent.mm.plugin.appbrand.k6 rt5, com.tencent.mm.plugin.appbrand.e3 process) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(process, "process");
        this.f79819a = rt5;
        this.f79820b = process;
        LinkedList linkedList = new LinkedList();
        this.f79821c = linkedList;
        if (rt5.L1() && ((com.tencent.mm.plugin.appbrand.performance.a) rt5.b(com.tencent.mm.plugin.appbrand.performance.a.class)).f82229f) {
            linkedList.add(f2.f79719d);
        }
        StringBuilder sb6 = new StringBuilder("app(");
        sb6.append(rt5.f70470m);
        sb6.append(") mayShowSplashAdWhenLaunch:");
        sb6.append(rt5.b0());
        sb6.append(", isCheckShowAdPrepareProcessReady:");
        sb6.append(rt5.f79168p2 != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimePostResourcePreparedJobsBatchRun[AppBrandSplashAd]", sb6.toString(), null);
        if (rt5.b0()) {
            if (!(rt5.f79168p2 != null)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimePostResourcePreparedJobsBatchRun[AppBrandSplashAd]", "app(" + rt5.f70470m + ") do not add prepare orientation action", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimePostResourcePreparedJobsBatchRun[AppBrandSplashAd]", "app(" + rt5.f70470m + ") add prepare orientation action", null);
        linkedList.add(new g2(this));
    }
}
