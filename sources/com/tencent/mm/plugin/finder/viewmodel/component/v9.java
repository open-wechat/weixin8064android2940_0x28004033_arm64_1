package com.tencent.mm.plugin.finder.viewmodel.component;

import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class v9 extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ ca f128081g;

    public v9(ca caVar) {
        this.f128081g = caVar;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        WeakReference weakReference;
        c75.s0 s0Var;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof g42.f) {
            g42.f fVar = (g42.f) ev5;
            if (fVar.f236016d == 11) {
                long j16 = fVar.f236022j;
                ca caVar = this.f128081g;
                if (j16 != caVar.f125963g || (weakReference = caVar.f125966m) == null || (s0Var = (c75.s0) weakReference.get()) == null) {
                    return;
                }
                ah0.v.V(new u9(caVar, s0Var));
            }
        }
    }
}
