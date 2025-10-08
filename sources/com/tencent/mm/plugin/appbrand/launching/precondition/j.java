package com.tencent.mm.plugin.appbrand.launching.precondition;

/* loaded from: classes8.dex */
public class j implements com.tencent.mm.plugin.appbrand.ipc.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f80129a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f80130b;

    public j(f fVar, Runnable runnable) {
        this.f80130b = fVar;
        this.f80129a = runnable;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.n
    public void a() {
        this.f80129a.run();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.n
    public void cancel() {
        this.f80130b.f80109b.f80087f.e(null, null);
    }
}
