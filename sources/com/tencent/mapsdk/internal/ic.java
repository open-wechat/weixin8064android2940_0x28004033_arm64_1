package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class ic implements jk<fu> {
    @Override // com.tencent.mapsdk.internal.jk
    public final /* synthetic */ fu a(float f16, fu fuVar, fu fuVar2) {
        fu fuVar3 = fuVar;
        fu fuVar4 = fuVar2;
        double d16 = fuVar3.f30905a;
        double d17 = f16;
        double d18 = d16 + ((fuVar4.f30905a - d16) * d17);
        double d19 = fuVar3.f30906b;
        return new fu(d18, d19 + (d17 * (fuVar4.f30906b - d19)));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static fu a2(float f16, fu fuVar, fu fuVar2) {
        double d16 = fuVar.f30905a;
        double d17 = f16;
        double d18 = d16 + ((fuVar2.f30905a - d16) * d17);
        double d19 = fuVar.f30906b;
        return new fu(d18, d19 + (d17 * (fuVar2.f30906b - d19)));
    }
}
