package com.tencent.mm.plugin.appbrand.task;

import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final class y0 extends com.tencent.luggage.sdk.processes.w {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandInitConfigWC f84004d;

    /* renamed from: e, reason: collision with root package name */
    public final AppBrandStatObject f84005e;

    /* renamed from: f, reason: collision with root package name */
    public final ActivityStarterIpcDelegate f84006f;

    /* JADX WARN: Illegal instructions before constructor call */
    public y0(AppBrandInitConfigWC cfg, AppBrandStatObject stat, ActivityStarterIpcDelegate activityStarterIpcDelegate) {
        kotlin.jvm.internal.o.g(cfg, "cfg");
        kotlin.jvm.internal.o.g(stat, "stat");
        String appId = cfg.f72848d;
        kotlin.jvm.internal.o.f(appId, "appId");
        super(cfg, appId, cfg.k(), cfg.f72851g);
        this.f84004d = cfg;
        this.f84005e = stat;
        this.f84006f = activityStarterIpcDelegate;
    }
}
