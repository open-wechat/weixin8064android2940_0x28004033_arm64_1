package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f110003d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(k0 k0Var) {
        super(2);
        this.f110003d = k0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        k0 k0Var = this.f110003d;
        if (zBooleanValue) {
            d72.y.f208552a.f(k0Var.getData().f422692f);
            aj0.c.e(k0Var, aj0.b.f3742b4, null, 2, null);
        } else {
            d72.y.f208552a.g(k0Var.getData().f422692f);
            aj0.c.e(k0Var, aj0.b.f3745c4, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
