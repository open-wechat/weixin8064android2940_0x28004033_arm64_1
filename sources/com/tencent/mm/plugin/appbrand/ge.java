package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class ge implements com.tencent.mm.plugin.appbrand.launching.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final k6 f73808a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.launching.r1 f73809b;

    /* renamed from: c, reason: collision with root package name */
    public final String f73810c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f73811d;

    public ge(k6 rt5, com.tencent.mm.plugin.appbrand.launching.r1 prepareTask) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(prepareTask, "prepareTask");
        this.f73808a = rt5;
        this.f73809b = prepareTask;
        this.f73810c = "MicroMsg.AppBrand.RuntimeLaunchTimeoutFallbackReloadTask[" + rt5.f70470m + '|' + rt5.hashCode() + ']';
        this.f73811d = new AtomicBoolean(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.o0
    public void a(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        boolean z16 = this.f73811d.get();
        String str = this.f73810c;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "onResult but canceled", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "onResult with config:" + appBrandInitConfigWC, null);
        this.f73809b.b();
        k6 k6Var = this.f73808a;
        if (appBrandInitConfigWC == null) {
            k6Var.O();
        } else {
            k6Var.g1(new fe(appBrandInitConfigWC, appBrandStatObject, this));
        }
    }
}
