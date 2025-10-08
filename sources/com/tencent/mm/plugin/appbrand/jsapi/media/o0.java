package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.view.MenuItem;

/* loaded from: classes8.dex */
public final class o0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f77115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e65.b f77116e;

    public o0(r0 r0Var, e65.b bVar) {
        this.f77115d = r0Var;
        this.f77116e = bVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        r0 r0Var = this.f77115d;
        ma5.g gVarC = itemId != 1 ? itemId != 2 ? ma5.h.c(v.f77244a) : r0.a(r0Var) : r0.b(r0Var);
        e65.b bVar = this.f77116e;
        final m0 m0Var = new m0(bVar);
        gVarC.s(new a65.a(m0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.media.j0

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ di5.l f77033a;

            {
                kotlin.jvm.internal.o.g(m0Var, "function");
                this.f77033a = m0Var;
            }

            @Override // a65.a
            public final /* synthetic */ Object call(Object obj) {
                return this.f77033a.invoke(obj);
            }
        }).p(new n0(bVar));
    }
}
