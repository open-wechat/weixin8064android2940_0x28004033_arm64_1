package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import wq4.hr3;

/* loaded from: classes15.dex */
public class x6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f78987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hr3 f78988e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e7 f78989f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z6 f78990g;

    public x6(z6 z6Var, Intent intent, hr3 hr3Var, e7 e7Var) {
        this.f78990g = z6Var;
        this.f78987d = intent;
        this.f78988e = hr3Var;
        this.f78989f = e7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        z6 z6Var = this.f78990g;
        this.f78989f.b(((cs.c) i0Var).Ka(z6Var.f79033g.f74276a.getF139119d(), this.f78987d, null, this.f78988e.f400985f, this.f78989f, z6Var.f79033g.f74279d));
    }
}
