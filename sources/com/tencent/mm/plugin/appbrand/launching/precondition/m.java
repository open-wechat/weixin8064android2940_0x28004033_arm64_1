package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandInitConfigWC f80142d;

    /* renamed from: e */
    public final /* synthetic */ Runnable f80143e;

    /* renamed from: f */
    public final /* synthetic */ f f80144f;

    public m(f fVar, AppBrandInitConfigWC appBrandInitConfigWC, Runnable runnable) {
        this.f80144f = fVar;
        this.f80142d = appBrandInitConfigWC;
        this.f80143e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f80144f;
        com.tencent.mm.plugin.appbrand.launching.teenmode.k.d(fVar.f80109b.f80085d.f80015d);
        com.tencent.mm.plugin.appbrand.launching.teenmode.l.f80344a.b(fVar.f80109b.f80087f.getBaseContext(), this.f80142d, new l(this));
    }
}
