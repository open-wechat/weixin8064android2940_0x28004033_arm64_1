package xk5;

import ji5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public abstract class c {
    public static final long a(long j16) {
        long j17 = (j16 << 1) + 1;
        int i16 = a.f424571f;
        int i17 = b.f424572a;
        return j17;
    }

    public static final long b(long j16) {
        boolean z16 = false;
        if (-4611686018426L <= j16 && j16 < 4611686018427L) {
            z16 = true;
        }
        return z16 ? c(j16 * 1000000) : a(p.g(j16, -4611686018427387903L, 4611686018427387903L));
    }

    public static final long c(long j16) {
        long j17 = j16 << 1;
        int i16 = a.f424571f;
        int i17 = b.f424572a;
        return j17;
    }

    public static final long d(int i16, d unit) {
        o.g(unit, "unit");
        return unit.compareTo(d.f424575g) <= 0 ? c(e.c(i16, unit, d.f424573e)) : e(i16, unit);
    }

    public static final long e(long j16, d unit) {
        o.g(unit, "unit");
        d dVar = d.f424573e;
        long jC = e.c(4611686018426999999L, dVar, unit);
        boolean z16 = false;
        if ((-jC) <= j16 && j16 <= jC) {
            z16 = true;
        }
        return z16 ? c(e.c(j16, unit, dVar)) : a(p.g(e.b(j16, unit, d.f424574f), -4611686018427387903L, 4611686018427387903L));
    }
}
