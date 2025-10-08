package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.FinderDataLoader;

/* loaded from: classes2.dex */
public final class l0 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ r0 f126955a;

    public l0(r0 r0Var) {
        this.f126955a = r0Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
        r0 r0Var = this.f126955a;
        FinderDataLoader finderDataLoader = r0Var.f127579q;
        e52.d dVar = new e52.d();
        String strC3 = r0Var.C3();
        kotlin.jvm.internal.o.f(strC3, "access$getFinderUsername(...)");
        dVar.f218664b = new g32.j(strC3, r0Var.f127580r, r0Var.D3());
        dVar.f218665c = new e52.b(i0.f126600d);
        dVar.f218674a = new k0(r0Var, null);
        finderDataLoader.a(dVar);
    }

    @Override // k75.c
    public boolean onLoadMore() {
        r0 r0Var = this.f126955a;
        FinderDataLoader finderDataLoader = r0Var.f127579q;
        e52.d dVar = new e52.d();
        String strC3 = r0Var.C3();
        kotlin.jvm.internal.o.f(strC3, "access$getFinderUsername(...)");
        dVar.f218664b = new g32.j(strC3, r0Var.f127580r, r0Var.D3());
        dVar.f218665c = new e52.b(f0.f126275d);
        dVar.f218674a = new h0(r0Var, null);
        finderDataLoader.a(dVar);
        return true;
    }
}
