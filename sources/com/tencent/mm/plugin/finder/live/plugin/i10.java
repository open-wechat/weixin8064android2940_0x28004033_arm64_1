package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class i10 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ m10 f106947d;

    public i10(m10 m10Var) {
        this.f106947d = m10Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        m10 m10Var = this.f106947d;
        if (zBooleanValue) {
            m10Var.K0(8);
        } else {
            m10Var.K0(m10Var.B);
        }
    }
}
