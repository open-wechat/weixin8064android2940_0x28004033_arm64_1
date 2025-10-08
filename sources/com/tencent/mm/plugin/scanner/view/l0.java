package com.tencent.mm.plugin.scanner.view;

import android.content.Context;

/* loaded from: classes13.dex */
public final class l0 extends xc5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f150586a;

    public l0(t0 t0Var) {
        this.f150586a = t0Var;
    }

    @Override // xc5.e
    public void a() {
        t0 t0Var = this.f150586a;
        t0Var.i(new h0(t0Var));
        if (((xc5.c) this.f150586a.f201916e).f422472b) {
            tn.n.f365950a.f(this.f150586a.getContext());
            return;
        }
        tn.n nVar = tn.n.f365950a;
        Context context = this.f150586a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        nVar.a(context, xc5.c.class);
        t0 t0Var2 = this.f150586a;
        nVar.g(3, true, new i0(t0Var2), new k0(t0Var2));
    }
}
