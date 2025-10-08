package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class n5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f81065d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ge.n f81066e;

    public n5(AppBrandRuntimeContainerWC appBrandRuntimeContainerWC, ge.n nVar) {
        this.f81066e = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f81065d.getAndSet(true)) {
            return;
        }
        ((k6) this.f81066e).B2();
    }
}
