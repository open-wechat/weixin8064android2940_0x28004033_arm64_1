package l2;

/* loaded from: classes12.dex */
public abstract class m {
    public static final boolean a(s sVar) {
        kotlin.jvm.internal.o.g(sVar, "<this>");
        return !sVar.f295243g && sVar.f295240d;
    }

    public static final boolean b(s sVar) {
        kotlin.jvm.internal.o.g(sVar, "<this>");
        return sVar.f295243g && !sVar.f295240d;
    }

    public static final boolean c(s isOutOfBounds, long j16) {
        kotlin.jvm.internal.o.g(isOutOfBounds, "$this$isOutOfBounds");
        long j17 = isOutOfBounds.f295239c;
        float fC = z1.e.c(j17);
        float fD = z1.e.d(j17);
        return fC < 0.0f || fC > ((float) ((int) (j16 >> 32))) || fD < 0.0f || fD > ((float) i3.q.b(j16));
    }

    public static final boolean d(s isOutOfBounds, long j16, long j17) {
        kotlin.jvm.internal.o.g(isOutOfBounds, "$this$isOutOfBounds");
        if (!(isOutOfBounds.f295244h == 1)) {
            return c(isOutOfBounds, j16);
        }
        long j18 = isOutOfBounds.f295239c;
        float fC = z1.e.c(j18);
        float fD = z1.e.d(j18);
        return fC < (-z1.k.d(j17)) || fC > ((float) ((int) (j16 >> 32))) + z1.k.d(j17) || fD < (-z1.k.b(j17)) || fD > ((float) i3.q.b(j16)) + z1.k.b(j17);
    }

    public static final long e(s sVar, boolean z16) {
        long jE = z1.e.e(sVar.f295239c, sVar.f295242f);
        if (z16 || !sVar.b()) {
            return jE;
        }
        int i16 = z1.e.f441010e;
        return z1.e.f441007b;
    }
}
