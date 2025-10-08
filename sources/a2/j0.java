package a2;

/* loaded from: classes12.dex */
public abstract class j0 {
    public static float[] a(float[] values, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 1) != 0) {
            values = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        }
        kotlin.jvm.internal.o.g(values, "values");
        return values;
    }

    public static final long b(float[] fArr, long j16) {
        float fC = z1.e.c(j16);
        float fD = z1.e.d(j16);
        float f16 = (fArr[3] * fC) + (fArr[7] * fD) + fArr[15];
        float f17 = (f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1)) == 0 ? 0.0f : 1.0f / f16;
        return z1.f.a(((fArr[0] * fC) + (fArr[4] * fD) + fArr[12]) * f17, f17 * ((fArr[1] * fC) + (fArr[5] * fD) + fArr[13]));
    }

    public static final void c(float[] fArr, z1.d rect) {
        kotlin.jvm.internal.o.g(rect, "rect");
        long jB = b(fArr, z1.f.a(rect.f441003a, rect.f441004b));
        long jB2 = b(fArr, z1.f.a(rect.f441003a, rect.f441006d));
        long jB3 = b(fArr, z1.f.a(rect.f441005c, rect.f441004b));
        long jB4 = b(fArr, z1.f.a(rect.f441005c, rect.f441006d));
        rect.f441003a = Math.min(Math.min(z1.e.c(jB), z1.e.c(jB2)), Math.min(z1.e.c(jB3), z1.e.c(jB4)));
        rect.f441004b = Math.min(Math.min(z1.e.d(jB), z1.e.d(jB2)), Math.min(z1.e.d(jB3), z1.e.d(jB4)));
        rect.f441005c = Math.max(Math.max(z1.e.c(jB), z1.e.c(jB2)), Math.max(z1.e.c(jB3), z1.e.c(jB4)));
        rect.f441006d = Math.max(Math.max(z1.e.d(jB), z1.e.d(jB2)), Math.max(z1.e.d(jB3), z1.e.d(jB4)));
    }

    public static final void d(float[] fArr) {
        int i16 = 0;
        while (i16 < 4) {
            int i17 = 0;
            while (i17 < 4) {
                fArr[(i17 * 4) + i16] = i16 == i17 ? 1.0f : 0.0f;
                i17++;
            }
            i16++;
        }
    }

    public static void e(float[] fArr, float f16, float f17, float f18, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = 0.0f;
        }
        if ((i16 & 2) != 0) {
            f17 = 0.0f;
        }
        if ((i16 & 4) != 0) {
            f18 = 0.0f;
        }
        float f19 = (fArr[0] * f16) + (fArr[4] * f17) + (fArr[8] * f18) + fArr[12];
        float f26 = (fArr[1] * f16) + (fArr[5] * f17) + (fArr[9] * f18) + fArr[13];
        float f27 = (fArr[2] * f16) + (fArr[6] * f17) + (fArr[10] * f18) + fArr[14];
        float f28 = (fArr[3] * f16) + (fArr[7] * f17) + (fArr[11] * f18) + fArr[15];
        fArr[12] = f19;
        fArr[13] = f26;
        fArr[14] = f27;
        fArr[15] = f28;
    }
}
