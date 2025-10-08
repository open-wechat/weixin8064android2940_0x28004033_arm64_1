package com.tencent.mapsdk.internal;

/* loaded from: classes3.dex */
public final class iz implements jk<Object> {
    @Override // com.tencent.mapsdk.internal.jk
    public final Object a(float f16, Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        int i16 = iIntValue >> 24;
        int i17 = (iIntValue >> 16) & 255;
        int i18 = (iIntValue >> 8) & 255;
        int i19 = iIntValue & 255;
        int iIntValue2 = ((Integer) obj2).intValue();
        return Integer.valueOf(((i16 + ((int) (((iIntValue2 >> 24) - i16) * f16))) << 24) | ((i17 + ((int) ((((iIntValue2 >> 16) & 255) - i17) * f16))) << 16) | ((i18 + ((int) ((((iIntValue2 >> 8) & 255) - i18) * f16))) << 8) | (i19 + ((int) (f16 * ((iIntValue2 & 255) - i19)))));
    }
}
