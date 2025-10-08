package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class z4 implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ Runnable f82206d;

    /* renamed from: e */
    public final /* synthetic */ a5 f82207e;

    public z4(a5 a5Var, Runnable runnable) {
        this.f82207e = a5Var;
        this.f82206d = runnable;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.BACKGROUND == bVar) {
            com.tencent.mm.plugin.appbrand.k6 runtime = this.f82207e.f81341e.getRuntime();
            runtime.f70466g.removeCallbacks(this.f82206d);
            this.f82207e.f81341e.getRuntime().M.c(this);
        }
    }
}
