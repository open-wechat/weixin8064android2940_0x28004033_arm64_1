package com.tencent.mm.plugin.appbrand;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class o2 extends wt0.l {

    /* renamed from: d */
    public final c65.a f81185d;

    /* renamed from: e */
    public final /* synthetic */ nb1.g f81186e;

    /* renamed from: f */
    public final /* synthetic */ nb1.d f81187f;

    /* renamed from: g */
    public final /* synthetic */ p2 f81188g;

    public o2(p2 p2Var, nb1.g gVar, nb1.d dVar) {
        this.f81188g = p2Var;
        this.f81186e = gVar;
        this.f81187f = dVar;
        AppBrandRuntime appBrandRuntime = p2Var.f81267d;
        c65.a aVar = new c65.a() { // from class: com.tencent.mm.plugin.appbrand.o2$$a
            @Override // c65.a
            public final void dead() {
                wt0.d0.f417016a.e(this);
            }
        };
        this.f81185d = aVar;
        appBrandRuntime.keep(aVar);
    }

    @Override // wt0.l, wt0.u
    public void onBitmapLoaded(final Bitmap bitmap) {
        p2 p2Var = this.f81188g;
        AppBrandRuntime appBrandRuntime = p2Var.f81267d;
        final nb1.g gVar = this.f81186e;
        final nb1.d dVar = this.f81187f;
        appBrandRuntime.f1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.o2$$b
            @Override // java.lang.Runnable
            public final void run() {
                nb1.d dVar2 = dVar;
                gVar.setWindowDescription(new nb1.d(dVar2.f309616a, bitmap, dVar2.f309618c));
            }
        });
        p2Var.f81267d.Z3(this.f81185d);
    }
}
