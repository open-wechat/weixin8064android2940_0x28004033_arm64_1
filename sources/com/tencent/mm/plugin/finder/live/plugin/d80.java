package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class d80 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ g80 f106347d;

    public d80(g80 g80Var) {
        this.f106347d = g80Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean zB = kotlin.jvm.internal.o.b((Boolean) obj, Boolean.TRUE);
        g80 g80Var = this.f106347d;
        if (zB && md2.k4.f304092a.h2(g80Var.S0())) {
            g80Var.K0(0);
        } else {
            g80Var.K0(8);
        }
    }
}
