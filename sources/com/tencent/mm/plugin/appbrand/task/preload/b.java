package com.tencent.mm.plugin.appbrand.task.preload;

import com.tencent.mm.plugin.appbrand.service.q5;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.appbrand.task.b0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b implements b0 {

    /* renamed from: a */
    public final /* synthetic */ int f83925a;

    public b(AppBrandBatchPreloadController appBrandBatchPreloadController, int i16) {
        this.f83925a = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.task.b0
    public void onReady() {
        g0 g0Var = g0.INSTANCE;
        q5 q5Var = r5.f83585f;
        g0Var.y(this.f83925a, 50);
        m2.j("MicroMsg.Predownload.AppBrandBatchPreloadController", "preloadMiniProgramEnv success", null);
    }
}
