package bi;

import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class a {
    public static long a(long j16) {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - j16);
    }
}
