package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public abstract class l0 {
    public static final void a(float[] fArr, float[] fArr2) {
        float fB = b(fArr2, 0, fArr, 0);
        float fB2 = b(fArr2, 0, fArr, 1);
        float fB3 = b(fArr2, 0, fArr, 2);
        float fB4 = b(fArr2, 0, fArr, 3);
        float fB5 = b(fArr2, 1, fArr, 0);
        float fB6 = b(fArr2, 1, fArr, 1);
        float fB7 = b(fArr2, 1, fArr, 2);
        float fB8 = b(fArr2, 1, fArr, 3);
        float fB9 = b(fArr2, 2, fArr, 0);
        float fB10 = b(fArr2, 2, fArr, 1);
        float fB11 = b(fArr2, 2, fArr, 2);
        float fB12 = b(fArr2, 2, fArr, 3);
        float fB13 = b(fArr2, 3, fArr, 0);
        float fB14 = b(fArr2, 3, fArr, 1);
        float fB15 = b(fArr2, 3, fArr, 2);
        float fB16 = b(fArr2, 3, fArr, 3);
        fArr[0] = fB;
        fArr[1] = fB2;
        fArr[2] = fB3;
        fArr[3] = fB4;
        fArr[4] = fB5;
        fArr[5] = fB6;
        fArr[6] = fB7;
        fArr[7] = fB8;
        fArr[8] = fB9;
        fArr[9] = fB10;
        fArr[10] = fB11;
        fArr[11] = fB12;
        fArr[12] = fB13;
        fArr[13] = fB14;
        fArr[14] = fB15;
        fArr[15] = fB16;
    }

    public static final float b(float[] fArr, int i16, float[] fArr2, int i17) {
        int i18 = i16 * 4;
        return (fArr[i18 + 0] * fArr2[0 + i17]) + (fArr[i18 + 1] * fArr2[4 + i17]) + (fArr[i18 + 2] * fArr2[8 + i17]) + (fArr[i18 + 3] * fArr2[12 + i17]);
    }
}
