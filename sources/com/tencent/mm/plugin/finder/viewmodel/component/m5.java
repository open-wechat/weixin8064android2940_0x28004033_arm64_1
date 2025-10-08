package com.tencent.mm.plugin.finder.viewmodel.component;

import wq4.qs2;

/* loaded from: classes9.dex */
public final class m5 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s5 f127080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(s5 s5Var) {
        super(3);
        this.f127080d = s5Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        qs2 resp = (qs2) obj;
        String md52 = (String) obj2;
        int iIntValue = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(md52, "md5");
        kotlinx.coroutines.x0 lifecycleScope = this.f127080d.getLifecycleScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(lifecycleScope, kotlinx.coroutines.internal.b0.f293133a, null, new l5(resp, md52, iIntValue, this.f127080d, null), 2, null);
        return oh5.f0.f319900a;
    }
}
