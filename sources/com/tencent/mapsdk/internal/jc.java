package com.tencent.mapsdk.internal;

/* loaded from: classes3.dex */
public final class jc implements jk<Integer> {
    @Override // com.tencent.mapsdk.internal.jk
    public final /* synthetic */ Integer a(float f16, Integer num, Integer num2) {
        return Integer.valueOf((int) (num.intValue() + (f16 * (num2.intValue() - r3))));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static Integer a2(float f16, Integer num, Integer num2) {
        return Integer.valueOf((int) (num.intValue() + (f16 * (num2.intValue() - r2))));
    }
}
