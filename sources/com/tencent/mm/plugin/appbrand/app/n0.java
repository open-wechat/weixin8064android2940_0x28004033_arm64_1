package com.tencent.mm.plugin.appbrand.app;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandProcessSuicideLogic$RebootProcessAndTask f70847d;

    public n0(AppBrandProcessSuicideLogic$RebootProcessAndTask appBrandProcessSuicideLogic$RebootProcessAndTask) {
        this.f70847d = appBrandProcessSuicideLogic$RebootProcessAndTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandProcessSuicideLogic$RebootProcessAndTask appBrandProcessSuicideLogic$RebootProcessAndTask = this.f70847d;
        String str = appBrandProcessSuicideLogic$RebootProcessAndTask.f70650i;
        if (str != null) {
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, str, 1).show();
        }
        AppBrandInitConfigWC cfg = appBrandProcessSuicideLogic$RebootProcessAndTask.f70648g;
        AppBrandStatObject stat = appBrandProcessSuicideLogic$RebootProcessAndTask.f70649h;
        kotlin.jvm.internal.o.g(cfg, "cfg");
        kotlin.jvm.internal.o.g(stat, "stat");
        com.tencent.mm.plugin.appbrand.task.y0 y0Var = new com.tencent.mm.plugin.appbrand.task.y0(cfg, stat, null);
        com.tencent.mm.plugin.appbrand.task.s0 s0VarB = com.tencent.mm.plugin.appbrand.task.s0.B();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.luggage.sdk.processes.r.y(s0VarB, context, y0Var, null, null, 12, null);
    }
}
