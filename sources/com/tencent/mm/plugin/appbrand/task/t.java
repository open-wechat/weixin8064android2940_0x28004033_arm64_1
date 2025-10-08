package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.plugin.appbrand.s9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public class t implements s9 {

    /* renamed from: a */
    public final /* synthetic */ long f83982a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f83983b;

    public t(w wVar, long j16, Runnable runnable) {
        this.f83982a = j16;
        this.f83983b = runnable;
    }

    @Override // com.tencent.mm.plugin.appbrand.s9
    public void b() {
        m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "XWebPreloader onPreloadFailed, trigger preloadAppBrandRuntime", null);
        x3.h(this.f83983b);
    }

    @Override // com.tencent.mm.plugin.appbrand.s9
    public void d() {
        com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.n(true, null, this.f83982a, com.tencent.mm.plugin.appbrand.report.i1.a(null));
        x3.h(this.f83983b);
    }
}
