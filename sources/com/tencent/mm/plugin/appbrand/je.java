package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final class je implements com.tencent.mm.plugin.appbrand.launching.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f74071a;

    public je(com.tencent.mm.ipcinvoker.r rVar) {
        this.f74071a = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.o0
    public final void a(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        com.tencent.mm.ipcinvoker.r rVar = this.f74071a;
        if (rVar != null) {
            rVar.a(new RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult(appBrandInitConfigWC != null, appBrandInitConfigWC, appBrandStatObject));
        }
    }
}
