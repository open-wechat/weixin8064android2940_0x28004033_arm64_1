package xk5;

import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public abstract class e {
    public static final double a(double d16, d sourceUnit, d targetUnit) {
        o.g(sourceUnit, "sourceUnit");
        o.g(targetUnit, "targetUnit");
        long jConvert = targetUnit.f424579d.convert(1L, sourceUnit.f424579d);
        return jConvert > 0 ? d16 * jConvert : d16 / r8.convert(1L, r9);
    }

    public static final long b(long j16, d sourceUnit, d targetUnit) {
        o.g(sourceUnit, "sourceUnit");
        o.g(targetUnit, "targetUnit");
        return targetUnit.f424579d.convert(j16, sourceUnit.f424579d);
    }

    public static final long c(long j16, d sourceUnit, d targetUnit) {
        o.g(sourceUnit, "sourceUnit");
        o.g(targetUnit, "targetUnit");
        return targetUnit.f424579d.convert(j16, sourceUnit.f424579d);
    }
}
