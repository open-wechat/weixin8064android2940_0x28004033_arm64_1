package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.content.Intent;
import wq4.hr3;

/* loaded from: classes15.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f74514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hr3 f74515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f74516f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z0 f74517g;

    public x0(z0 z0Var, Intent intent, hr3 hr3Var, e1 e1Var) {
        this.f74517g = z0Var;
        this.f74514d = intent;
        this.f74515e = hr3Var;
        this.f74516f = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        z0 z0Var = this.f74517g;
        this.f74516f.b(((cs.c) i0Var).Ka(z0Var.f74523g.f74469a.getF139119d(), this.f74514d, null, this.f74515e.f400985f, this.f74516f, z0Var.f74523g.f74472d));
    }
}
