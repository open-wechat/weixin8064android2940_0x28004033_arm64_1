package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class l80 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ q80 f107290d;

    public l80(q80 q80Var) {
        this.f107290d = q80Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Float f16 = (Float) obj;
        if (f16 != null) {
            this.f107290d.f3734d.setAlpha(f16.floatValue());
        }
    }
}
