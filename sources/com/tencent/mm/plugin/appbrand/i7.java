package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.AppBrandPreInitTask;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;

/* loaded from: classes8.dex */
public class i7 extends de5.b {

    /* renamed from: e */
    public ge f73924e;

    /* renamed from: f */
    public final /* synthetic */ e7 f73925f;

    public i7(e7 e7Var) {
        this.f73925f = e7Var;
    }

    @Override // de5.b
    public boolean b() {
        ge geVar = this.f73924e;
        if (geVar != null) {
            geVar.f73811d.set(true);
        }
        return super.b();
    }

    @Override // de5.g
    public String getKey() {
        return "RuntimeLaunchTimeoutFallbackReloadTask|" + this.f73925f.f73565h;
    }

    @Override // java.lang.Runnable
    public void run() {
        e7 e7Var = this.f73925f;
        k6 rt5 = e7Var.f73565h;
        com.tencent.mm.plugin.appbrand.launching.r1 prepareTask = e7Var.f73563f;
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(prepareTask, "prepareTask");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RuntimeLaunchTimeoutFallbackReloadTask", "start(" + rt5 + "), stack:" + Log.getStackTraceString(new Throwable()), null);
        Context contextU = rt5.U();
        if (contextU == null) {
            contextU = rt5.f70463d;
        }
        kotlin.jvm.internal.o.d(contextU);
        AppBrandInitConfigWC appBrandInitConfigWCA0 = rt5.a0();
        kotlin.jvm.internal.o.f(appBrandInitConfigWCA0, "getInitConfig(...)");
        LaunchParcel launchParcelA = h21.f0.a(appBrandInitConfigWCA0);
        String instanceId = rt5.a0().f72862a2.f83042d;
        kotlin.jvm.internal.o.f(instanceId, "instanceId");
        launchParcelA.M = new AppBrandRuntimeReloadReportBundle(instanceId, k91.b.f287801e.h());
        ge geVar = new ge(rt5, prepareTask);
        new AppBrandPreInitTask(contextU, launchParcelA, true, geVar).C(true).E();
        this.f73924e = geVar;
    }
}
