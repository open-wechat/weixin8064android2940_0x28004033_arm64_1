package mr0;

import ph5.z;

/* loaded from: classes6.dex */
public abstract class t {
    public static float[] a(float[] fArr, float f16, float f17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = 0.01f;
        }
        kotlin.jvm.internal.o.g(fArr, "<this>");
        float f18 = f17 - f16;
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArr2 = new float[fArr.length];
        Float fB0 = z.b0(fArr);
        if (fB0 == null) {
            return fArr;
        }
        float fFloatValue = fB0.floatValue();
        Float fD0 = z.d0(fArr);
        if (fD0 == null) {
            return fArr;
        }
        float fFloatValue2 = fD0.floatValue();
        int length = fArr.length;
        for (int i17 = 0; i17 < length; i17++) {
            fArr2[i17] = (((fArr[i17] - fFloatValue2) / (fFloatValue - fFloatValue2)) * f18) + f16;
        }
        return fArr2;
    }
}
