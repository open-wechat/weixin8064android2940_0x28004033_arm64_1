package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes3.dex */
public final class o5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s5 f127254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(s5 s5Var) {
        super(1);
        this.f127254d = s5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s5 s5Var = this.f127254d;
        kotlinx.coroutines.x0 lifecycleScope = s5Var.getLifecycleScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(lifecycleScope, kotlinx.coroutines.internal.b0.f293133a, null, new n5((com.tencent.mm.modelbase.f) obj, s5Var, null), 2, null);
        return oh5.f0.f319900a;
    }
}
