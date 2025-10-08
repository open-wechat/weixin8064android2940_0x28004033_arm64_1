package oh5;

/* loaded from: classes8.dex */
public abstract class h0 {
    public static final double a(long j16) {
        return ((j16 >>> 11) * 2048) + (j16 & 2047);
    }

    public static final String b(long j16, int i16) {
        if (j16 >= 0) {
            wk5.a.a(i16);
            String string = Long.toString(j16, i16);
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        }
        long j17 = i16;
        long j18 = ((j16 >>> 1) / j17) << 1;
        long j19 = j16 - (j18 * j17);
        if (j19 >= j17) {
            j19 -= j17;
            j18++;
        }
        wk5.a.a(i16);
        String string2 = Long.toString(j18, i16);
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        wk5.a.a(i16);
        String string3 = Long.toString(j19, i16);
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        return string2.concat(string3);
    }
}
