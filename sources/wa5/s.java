package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f390263a = oh5.h.a(r.f390262d);

    public static final long a(float f16, float f17) {
        long jFloatToIntBits = (Float.floatToIntBits(f17) & KeyboardMap.kValueMask) | (Float.floatToIntBits(f16) << 32);
        p pVar = q.f390259b;
        return jFloatToIntBits;
    }

    public static final long b(p pVar) {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        return ((q) ((oh5.n) f390263a).getValue()).f390261a;
    }

    public static final long c(long j16, long j17) {
        return u.a(t.b(j16) * q.b(j17), t.a(j16) * q.c(j17));
    }

    public static final String d(long j16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(b.c(q.b(j16), 2));
        sb6.append('x');
        sb6.append(b.c(q.c(j16), 2));
        return sb6.toString();
    }
}
