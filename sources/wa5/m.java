package wa5;

import com.tencent.wxmm.v2helper;
import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public abstract class m {
    public static final long a(float f16, float f17) {
        long jFloatToIntBits = (Float.floatToIntBits(f17) & KeyboardMap.kValueMask) | (Float.floatToIntBits(f16) << 32);
        int i16 = l.f390252d;
        return jFloatToIntBits;
    }

    public static final long b(long j16, n rect) {
        kotlin.jvm.internal.o.g(rect, "rect");
        float fB = l.b(j16);
        float f16 = rect.f390255a;
        float f17 = rect.f390258d;
        float f18 = rect.f390256b;
        float f19 = rect.f390257c;
        return (fB < f16 || l.b(j16) > f19 || l.c(j16) < f18 || l.c(j16) > f17) ? a(ji5.p.e(l.b(j16), f16, f19), ji5.p.e(l.c(j16), f18, f17)) : j16;
    }

    public static final long c(long j16, long j17, int i16) {
        if (!(i16 % 90 == 0)) {
            throw new IllegalArgumentException(("rotation must be a multiple of 90, rotation: " + i16).toString());
        }
        int i17 = i16 % v2helper.VOIP_ENC_HEIGHT_LV1;
        if (i17 < 0) {
            i17 += v2helper.VOIP_ENC_HEIGHT_LV1;
        }
        return i17 != 90 ? i17 != 180 ? i17 != 270 ? j16 : a(l.c(j16), t.b(j17) - l.b(j16)) : a(t.b(j17) - l.b(j16), t.a(j17) - l.c(j16)) : a(t.a(j17) - l.c(j16), l.b(j16));
    }

    public static final long d(long j16, long j17) {
        return a(l.b(j16) * q.b(j17), l.c(j16) * q.c(j17));
    }

    public static final String e(long j16) {
        if (!(j16 != l.f390251c)) {
            return "Unspecified";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(b.c(l.b(j16), 2));
        sb6.append('x');
        sb6.append(b.c(l.c(j16), 2));
        return sb6.toString();
    }
}
