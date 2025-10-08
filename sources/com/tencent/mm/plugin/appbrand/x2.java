package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class x2 implements d3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConcurrentLinkedQueue f86865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e3 f86866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f86867f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d3 f86868g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f86869h;

    public x2(AppBrandRuntime appBrandRuntime, ConcurrentLinkedQueue concurrentLinkedQueue, e3 e3Var, AtomicBoolean atomicBoolean, d3 d3Var) {
        this.f86869h = appBrandRuntime;
        this.f86865d = concurrentLinkedQueue;
        this.f86866e = e3Var;
        this.f86867f = atomicBoolean;
        this.f86868g = d3Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.d3
    public void a() {
        if (!this.f86865d.remove(this.f86866e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime", "AppBrandRuntime[%s].prepare() duplicate ready() called, PrepareProcess[%s]", this.f86869h.f70470m, this.f86866e);
            return;
        }
        this.f86869h.c("prepare() PrepareProcess[%s] done", this.f86866e);
        if (this.f86865d.isEmpty() && this.f86867f.compareAndSet(false, true)) {
            this.f86868g.a();
            AppBrandRuntime appBrandRuntime = this.f86869h;
            ExecutorService executorService = appBrandRuntime.D1;
            if (executorService == null || ((rd5.f) executorService).isShutdown()) {
                return;
            }
            ((rd5.f) appBrandRuntime.D1).shutdownNow();
        }
    }
}
