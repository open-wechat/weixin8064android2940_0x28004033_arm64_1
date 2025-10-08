package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public class m0 implements com.tencent.mm.plugin.appbrand.ipc.n {

    /* renamed from: a */
    public final /* synthetic */ Runnable f79895a;

    /* renamed from: b */
    public final /* synthetic */ l0 f79896b;

    public m0(l0 l0Var, Runnable runnable) {
        this.f79896b = l0Var;
        this.f79895a = runnable;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.n
    public void a() {
        this.f79896b.f79872f.f79502t = false;
        this.f79895a.run();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.n
    public void cancel() {
        AppBrandPreInitTask appBrandPreInitTask = this.f79896b.f79872f;
        appBrandPreInitTask.f79502t = true;
        appBrandPreInitTask.c();
    }
}
