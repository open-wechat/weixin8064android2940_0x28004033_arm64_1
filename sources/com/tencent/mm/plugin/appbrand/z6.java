package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public class z6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f86929d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f86930e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k6 f86931f;

    public z6(k6 k6Var, Runnable runnable) {
        this.f86931f = k6Var;
        this.f86930e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f86929d.getAndSet(true)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "[ILaunchWxaAppInfoNotify] addPendingPermissionUpdateTask run()", null);
        this.f86930e.run();
    }
}
