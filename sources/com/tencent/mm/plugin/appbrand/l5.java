package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class l5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f79352d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ge.n f79353e;

    public l5(AppBrandRuntimeContainerWC appBrandRuntimeContainerWC, ge.n nVar) {
        this.f79353e = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f79352d.getAndSet(true)) {
            return;
        }
        ((k6) this.f79353e).B2();
    }
}
