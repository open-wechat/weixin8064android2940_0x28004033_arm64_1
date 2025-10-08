package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f73659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f73660e;

    public e(AppBrandRuntime appBrandRuntime, i iVar) {
        this.f73659d = appBrandRuntime;
        this.f73660e = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (com.tencent.mm.plugin.appbrand.jsapi.bluetooth.i.f75570b.e(this.f73659d)) {
            return;
        }
        this.f73660e.E1();
    }
}
