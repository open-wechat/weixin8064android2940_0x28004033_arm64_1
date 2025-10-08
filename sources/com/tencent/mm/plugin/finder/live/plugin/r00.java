package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class r00 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ x00 f108038d;

    public r00(x00 x00Var) {
        this.f108038d = x00Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            this.f108038d.t1();
        }
    }
}
