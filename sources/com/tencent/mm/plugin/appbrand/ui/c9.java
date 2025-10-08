package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class c9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f84397d;

    public c9(b9 b9Var) {
        this.f84397d = b9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b9 b9Var = this.f84397d;
        AppBrandRuntime appBrandRuntime = b9Var.f84346x;
        b9Var.setActionBar((appBrandRuntime == null || appBrandRuntime.V() == null) ? new cb1.i(b9Var.getContext()) : (cb1.i) b9Var.f84346x.V().a(b9Var.getContext(), cb1.i.class));
    }
}
