package com.tencent.mapsdk.internal;

/* loaded from: classes3.dex */
public final class ja implements jk<Number> {
    @Override // com.tencent.mapsdk.internal.jk
    public final /* synthetic */ Number a(float f16, Number number, Number number2) {
        double dDoubleValue = number.doubleValue();
        return Double.valueOf(dDoubleValue + (f16 * (number2.doubleValue() - dDoubleValue)));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static Number a2(float f16, Number number, Number number2) {
        double dDoubleValue = number.doubleValue();
        return Double.valueOf(dDoubleValue + (f16 * (number2.doubleValue() - dDoubleValue)));
    }
}
