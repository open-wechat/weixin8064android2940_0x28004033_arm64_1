package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public abstract class a0 {

    /* renamed from: a */
    public static final oh5.g f390229a = oh5.h.a(z.f390275d);

    public static final long a(float f16, float f17) {
        long jFloatToIntBits = (Float.floatToIntBits(f17) & KeyboardMap.kValueMask) | (Float.floatToIntBits(f16) << 32);
        x xVar = y.f390273b;
        return jFloatToIntBits;
    }

    public static final long b(x xVar) {
        kotlin.jvm.internal.o.g(xVar, "<this>");
        return ((y) ((oh5.n) f390229a).getValue()).f390274a;
    }

    public static final String c(long j16) {
        StringBuilder sb6 = new StringBuilder();
        x xVar = y.f390273b;
        sb6.append(b.c(Float.intBitsToFloat((int) (j16 >> 32)), 2));
        sb6.append('x');
        sb6.append(b.c(Float.intBitsToFloat((int) (j16 & KeyboardMap.kValueMask)), 2));
        return sb6.toString();
    }
}
