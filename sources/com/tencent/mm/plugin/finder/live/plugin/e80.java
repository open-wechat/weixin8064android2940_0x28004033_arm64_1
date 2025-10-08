package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class e80 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ g80 f106479d;

    public e80(g80 g80Var) {
        this.f106479d = g80Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean zB = kotlin.jvm.internal.o.b((Boolean) obj, Boolean.TRUE);
        g80 g80Var = this.f106479d;
        if (zB && md2.k4.f304092a.h2(g80Var.S0()) && ((zd2.e6) g80Var.P0(zd2.e6.class)).f443755m) {
            g80Var.K0(0);
        } else {
            g80Var.K0(8);
        }
    }
}
