package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f83371d;

    public a(e eVar) {
        this.f83371d = eVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(com.tencent.mm.plugin.appbrand.w0 w0Var) {
        e eVar = this.f83371d;
        m2.j(e.a(eVar), "onPause, stopWatching", null);
        x0 x0Var = eVar.f83381d;
        w0 w0Var2 = x0Var.f83439a;
        if (w0Var2 != null) {
            w0Var2.stopWatching();
        }
        w0 w0Var3 = x0Var.f83440b;
        if (w0Var3 != null) {
            w0Var3.stopWatching();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        e eVar = this.f83371d;
        m2.j(e.a(eVar), "onResume, startWatching", null);
        x0 x0Var = eVar.f83381d;
        w0 w0Var = x0Var.f83439a;
        if (w0Var != null) {
            w0Var.startWatching();
        }
        w0 w0Var2 = x0Var.f83440b;
        if (w0Var2 != null) {
            w0Var2.startWatching();
        }
    }
}
