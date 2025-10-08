package com.tencent.mm.plugin.appbrand.menu.devtools;

/* loaded from: classes6.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f80985d;

    public z(com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f80985d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f80985d.L.N().f28912a.requestV8GarbageCollectionForTest();
    }
}
