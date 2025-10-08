package com.tencent.mm.feature.performance.adpf;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f63465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f63465d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue > 0 && iIntValue <= 6) {
            k2 k2Var = IAdpfState.Companion;
            k2Var.d(IAdpfState.STATE_THERMAL_HIGH).toggle(iIntValue >= 4, new b0(iIntValue));
            k2Var.d(IAdpfState.STATE_THERMAL_HIGH_CRITICAL).toggle(iIntValue >= 5, new c0(iIntValue, this.f63465d));
        }
        return oh5.f0.f319900a;
    }
}
