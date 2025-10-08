package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class j10 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ m10 f107037d;

    public j10(m10 m10Var) {
        this.f107037d = m10Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            this.f107037d.t1();
        }
    }
}
