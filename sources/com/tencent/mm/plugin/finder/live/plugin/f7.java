package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class f7 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f106603d;

    public f7(q7 q7Var) {
        this.f106603d = q7Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            q7.s1(this.f106603d);
        }
    }
}
