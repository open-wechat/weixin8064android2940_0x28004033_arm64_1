package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import wq4.hr3;

/* loaded from: classes15.dex */
public class i7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f76518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hr3 f76519e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t7 f76520f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k7 f76521g;

    public i7(k7 k7Var, Intent intent, hr3 hr3Var, t7 t7Var) {
        this.f76521g = k7Var;
        this.f76518d = intent;
        this.f76519e = hr3Var;
        this.f76520f = t7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        s7 s7Var;
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        k7 k7Var = this.f76521g;
        boolean zKa = ((cs.c) i0Var).Ka(k7Var.f76561g.f76576a.getF139119d(), this.f76518d, null, this.f76519e.f400985f, this.f76520f, k7Var.f76561g.f76585j);
        t7 t7Var = this.f76520f;
        t7Var.f78556a = zKa;
        t7Var.f78559d = true;
        if (!t7Var.f78558c || (s7Var = t7Var.f78560e) == null) {
            return;
        }
        s7Var.a(zKa, t7Var.f78557b);
    }
}
