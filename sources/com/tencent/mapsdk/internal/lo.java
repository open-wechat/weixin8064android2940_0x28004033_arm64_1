package com.tencent.mapsdk.internal;

import android.opengl.Matrix;
import java.lang.reflect.Array;

/* loaded from: classes3.dex */
public final class lo {
    private static float[][] a(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[16];
        Matrix.multiplyMM(fArr3, 0, fArr2, 0, fArr, 0);
        float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 6, 4);
        float[] fArr5 = fArr4[0];
        fArr5[0] = fArr3[3] - fArr3[0];
        fArr5[1] = fArr3[7] - fArr3[4];
        fArr5[2] = fArr3[11] - fArr3[8];
        fArr5[3] = fArr3[15] - fArr3[12];
        double dSqrt = Math.sqrt((r7 * r7) + (r9 * r9) + (r12 * r12));
        float[] fArr6 = fArr4[0];
        fArr6[0] = (float) (fArr6[0] / dSqrt);
        fArr6[1] = (float) (fArr6[1] / dSqrt);
        fArr6[2] = (float) (fArr6[2] / dSqrt);
        fArr6[3] = (float) (fArr6[3] / dSqrt);
        float[] fArr7 = fArr4[1];
        fArr7[0] = fArr3[3] + fArr3[0];
        fArr7[1] = fArr3[7] + fArr3[4];
        fArr7[2] = fArr3[11] + fArr3[8];
        fArr7[3] = fArr3[15] + fArr3[12];
        double dSqrt2 = Math.sqrt((r2 * r2) + (r5 * r5) + (r11 * r11));
        float[] fArr8 = fArr4[1];
        fArr8[0] = (float) (fArr8[0] / dSqrt2);
        fArr8[1] = (float) (fArr8[1] / dSqrt2);
        fArr8[2] = (float) (fArr8[2] / dSqrt2);
        fArr8[3] = (float) (fArr8[3] / dSqrt2);
        float[] fArr9 = fArr4[2];
        fArr9[0] = fArr3[3] + fArr3[1];
        fArr9[1] = fArr3[7] + fArr3[5];
        fArr9[2] = fArr3[11] + fArr3[9];
        fArr9[3] = fArr3[15] + fArr3[13];
        double dSqrt3 = Math.sqrt((r2 * r2) + (r5 * r5) + (r12 * r12));
        float[] fArr10 = fArr4[2];
        fArr10[0] = (float) (fArr10[0] / dSqrt3);
        fArr10[1] = (float) (fArr10[1] / dSqrt3);
        fArr10[2] = (float) (fArr10[2] / dSqrt3);
        fArr10[3] = (float) (fArr10[3] / dSqrt3);
        float[] fArr11 = fArr4[3];
        fArr11[0] = fArr3[3] - fArr3[1];
        fArr11[1] = fArr3[7] - fArr3[5];
        fArr11[2] = fArr3[11] - fArr3[9];
        fArr11[3] = fArr3[15] - fArr3[13];
        double dSqrt4 = Math.sqrt((r2 * r2) + (r5 * r5) + (r13 * r13));
        float[] fArr12 = fArr4[3];
        fArr12[0] = (float) (fArr12[0] / dSqrt4);
        fArr12[1] = (float) (fArr12[1] / dSqrt4);
        fArr12[2] = (float) (fArr12[2] / dSqrt4);
        fArr12[3] = (float) (fArr12[3] / dSqrt4);
        float[] fArr13 = fArr4[4];
        fArr13[0] = fArr3[3] - fArr3[2];
        fArr13[1] = fArr3[7] - fArr3[6];
        fArr13[2] = fArr3[11] - fArr3[10];
        fArr13[3] = fArr3[15] - fArr3[14];
        double dSqrt5 = Math.sqrt((r1 * r1) + (r5 * r5) + (r12 * r12));
        float[] fArr14 = fArr4[4];
        fArr14[0] = (float) (fArr14[0] / dSqrt5);
        fArr14[1] = (float) (fArr14[1] / dSqrt5);
        fArr14[2] = (float) (fArr14[2] / dSqrt5);
        fArr14[3] = (float) (fArr14[3] / dSqrt5);
        float[] fArr15 = fArr4[5];
        fArr15[0] = fArr3[3] + fArr3[2];
        fArr15[1] = fArr3[7] + fArr3[6];
        fArr15[2] = fArr3[11] + fArr3[10];
        fArr15[3] = fArr3[15] + fArr3[14];
        double dSqrt6 = Math.sqrt((r2 * r2) + (r5 * r5) + (r8 * r8));
        float[] fArr16 = fArr4[5];
        fArr16[0] = (float) (fArr16[0] / dSqrt6);
        fArr16[1] = (float) (fArr16[1] / dSqrt6);
        fArr16[2] = (float) (fArr16[2] / dSqrt6);
        fArr16[3] = (float) (fArr16[3] / dSqrt6);
        return fArr4;
    }

    private static boolean b(float[][] fArr, float[] fArr2) {
        int length = fArr2.length / 3;
        for (int i16 = 0; i16 < 6; i16++) {
            int i17 = 0;
            int i18 = 0;
            while (i17 < length) {
                float[] fArr3 = fArr[i16];
                int i19 = i18 + 1;
                int i26 = i19 + 1;
                float f16 = (fArr3[0] * fArr2[i18]) + (fArr3[1] * fArr2[i19]);
                int i27 = i26 + 1;
                if (f16 + (fArr3[2] * fArr2[i26]) + fArr3[3] > 0.0f) {
                    break;
                }
                i17++;
                i18 = i27;
            }
            if (i17 == length) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(float[][] fArr, float[] fArr2) {
        int length = fArr2.length / 3;
        for (int i16 = 0; i16 < 6; i16++) {
            int i17 = 0;
            int i18 = 0;
            while (i17 < length) {
                float[] fArr3 = fArr[i16];
                int i19 = i18 + 1;
                int i26 = i19 + 1;
                float f16 = (fArr3[0] * fArr2[i18]) + (fArr3[1] * fArr2[i19]);
                int i27 = i26 + 1;
                if (f16 + (fArr3[2] * fArr2[i26]) + fArr3[3] > 0.0f) {
                    break;
                }
                i17++;
                i18 = i27;
            }
            if (i17 == length) {
                return false;
            }
        }
        return true;
    }
}
