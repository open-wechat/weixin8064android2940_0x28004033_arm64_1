package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;

/* loaded from: classes8.dex */
public final class me implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f80816d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f80817e;

    public me(k6 k6Var, String str) {
        this.f80816d = k6Var;
        this.f80817e = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult runtimeMigrateRestartHelper$MigrateRestartPreLaunchResult = (RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult) obj;
        String str = this.f80817e;
        k6 k6Var = this.f80816d;
        if (runtimeMigrateRestartHelper$MigrateRestartPreLaunchResult == null || !runtimeMigrateRestartHelper$MigrateRestartPreLaunchResult.f70553d) {
            k6Var.c("MigrateRestartPreLaunch for " + str + " failed", new Object[0]);
            k6Var.O();
            return;
        }
        k6Var.c("MigrateRestartPreLaunch for " + str + " succeed, container:" + k6Var.f70464e, new Object[0]);
        xb xbVar = k6Var.f70464e;
        if (xbVar == null) {
            k6Var.O();
            return;
        }
        AppBrandInitConfigWC appBrandInitConfigWC = runtimeMigrateRestartHelper$MigrateRestartPreLaunchResult.f70554e;
        kotlin.jvm.internal.o.d(appBrandInitConfigWC);
        appBrandInitConfigWC.R1 = runtimeMigrateRestartHelper$MigrateRestartPreLaunchResult.f70555f;
        ah0.v.V(new le(xbVar, appBrandInitConfigWC, k6Var));
    }
}
