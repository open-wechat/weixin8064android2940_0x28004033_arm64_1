package db5;

/* loaded from: classes14.dex */
public final class x implements h0 {
    @Override // db5.h0
    public g0 a(long j16, long j17, long j18, n contentScale, float f16, float f17) {
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        if (kotlin.jvm.internal.o.b(contentScale, m.f209878g) || f17 <= f16) {
            f17 = f16 * 0.0f;
        }
        return new g0(f16, f17, 0.0f * f17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        ((x) obj).getClass();
        return Float.compare(0.0f, 0.0f) == 0;
    }

    public int hashCode() {
        return Float.hashCode(0.0f);
    }

    public String toString() {
        return "FixedScalesCalculator(multiple=" + wa5.b.c(0.0f, 2) + ')';
    }
}
