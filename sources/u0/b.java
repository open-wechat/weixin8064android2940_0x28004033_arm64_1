package u0;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f368559a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f368560b;

    static {
        float f16;
        float f17;
        float f18;
        float f19;
        float f26;
        float f27;
        float f28;
        float f29;
        float[] fArr = new float[101];
        f368560b = fArr;
        float[] fArr2 = new float[101];
        float f36 = 0.0f;
        float f37 = 0.0f;
        for (int i16 = 0; i16 < 100; i16++) {
            float f38 = i16 / 100;
            float f39 = 1.0f;
            while (true) {
                f16 = ((f39 - f36) / 2.0f) + f36;
                f17 = 1.0f - f16;
                f18 = f16 * 3.0f * f17;
                f19 = f16 * f16 * f16;
                float f46 = (((f17 * 0.175f) + (f16 * 0.35000002f)) * f18) + f19;
                if (Math.abs(f46 - f38) < 1.0E-5d) {
                    break;
                } else if (f46 > f38) {
                    f39 = f16;
                } else {
                    f36 = f16;
                }
            }
            float f47 = 0.5f;
            fArr[i16] = (f18 * ((f17 * 0.5f) + f16)) + f19;
            float f48 = 1.0f;
            while (true) {
                f26 = ((f48 - f37) / 2.0f) + f37;
                f27 = 1.0f - f26;
                f28 = f26 * 3.0f * f27;
                f29 = f26 * f26 * f26;
                float f49 = (((f27 * f47) + f26) * f28) + f29;
                if (Math.abs(f49 - f38) >= 1.0E-5d) {
                    if (f49 > f38) {
                        f48 = f26;
                    } else {
                        f37 = f26;
                    }
                    f47 = 0.5f;
                }
            }
            fArr2[i16] = (f28 * ((f27 * 0.175f) + (f26 * 0.35000002f))) + f29;
        }
        fArr2[100] = 1.0f;
        fArr[100] = 1.0f;
    }

    public final a a(float f16) {
        float f17;
        float f18;
        float f19 = 100;
        int i16 = (int) (f19 * f16);
        if (i16 < 100) {
            float f26 = i16 / f19;
            int i17 = i16 + 1;
            float f27 = i17 / f19;
            float[] fArr = f368560b;
            float f28 = fArr[i16];
            f18 = (fArr[i17] - f28) / (f27 - f26);
            f17 = f28 + ((f16 - f26) * f18);
        } else {
            f17 = 1.0f;
            f18 = 0.0f;
        }
        return new a(f17, f18);
    }
}
