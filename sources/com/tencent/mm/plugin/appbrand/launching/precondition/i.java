package com.tencent.mm.plugin.appbrand.launching.precondition;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f80123d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f80124e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f80125f;

    public i(f fVar, AppBrandInitConfigWC appBrandInitConfigWC, Runnable runnable) {
        this.f80125f = fVar;
        this.f80123d = appBrandInitConfigWC;
        this.f80124e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f80125f;
        e eVar = fVar.f80109b;
        boolean zK = eVar.f80087f.k(this.f80123d, eVar.f80085d.f80024o);
        Runnable runnable = this.f80124e;
        if (!zK) {
            runnable.run();
            return;
        }
        a aVar = fVar.f80109b.f80087f;
        aVar.getClass();
        c cVar = new c(aVar);
        d dVar = new d(aVar, runnable);
        ((kz.a) ((lz.h) n0.c(lz.h.class))).da("appbrand");
        dVar.b(cVar);
    }
}
