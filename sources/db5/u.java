package db5;

/* loaded from: classes14.dex */
public final class u implements h0 {

    /* renamed from: b */
    public final float f209886b;

    public u(float f16, int i16, kotlin.jvm.internal.i iVar) {
        this.f209886b = (i16 & 1) != 0 ? 3.0f : f16;
    }

    @Override // db5.h0
    public g0 a(long j16, long j17, long j18, n contentScale, float f16, float f17) {
        float fMax;
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        float f18 = this.f209886b;
        float f19 = f16 * f18;
        int i16 = n.f209879a;
        if (kotlin.jvm.internal.o.b(contentScale, m.f209878g)) {
            fMax = f18 * f19;
        } else {
            float fMax2 = wa5.h.c(j18) ? Math.max(((int) (j18 >> 32)) / ((int) (j17 >> 32)), wa5.g.b(j18) / wa5.g.b(j17)) : 1.0f;
            if (f17 <= f16) {
                f17 = Math.max(f19, Math.max(Math.max(((int) (j16 >> 32)) / ((int) (j17 >> 32)), wa5.g.b(j16) / wa5.g.b(j17)), fMax2));
            }
            fMax = Math.max(f18 * f17, fMax2);
            f19 = f17;
        }
        return new g0(f16, f19, fMax);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && Float.compare(this.f209886b, ((u) obj).f209886b) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f209886b);
    }

    public String toString() {
        return "DynamicScalesCalculator(multiple=" + wa5.b.c(this.f209886b, 2) + ')';
    }
}
