package ii5;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a extends hi5.a {
    @Override // hi5.e
    public int e(int i16, int i17) {
        return ThreadLocalRandom.current().nextInt(i16, i17);
    }

    @Override // hi5.e
    public long g(long j16) {
        return ThreadLocalRandom.current().nextLong(j16);
    }

    @Override // hi5.e
    public long h(long j16, long j17) {
        return ThreadLocalRandom.current().nextLong(j16, j17);
    }

    @Override // hi5.a
    public Random i() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        o.f(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
