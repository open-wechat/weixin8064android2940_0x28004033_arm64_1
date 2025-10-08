package com.tencent.mm.plugin.scanner.view;

/* loaded from: classes13.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f150584d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(t0 t0Var) {
        super(2);
        this.f150584d = t0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        di5.l callback = (di5.l) obj2;
        kotlin.jvm.internal.o.g(callback, "callback");
        t0 t0Var = this.f150584d;
        t0Var.g(new j0(t0Var, iIntValue, callback));
        return oh5.f0.f319900a;
    }
}
