package kotlinx.coroutines;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public abstract class u3 {
    public static final e2 a(final int i16, final String str) {
        if (i16 >= 1) {
            final AtomicInteger atomicInteger = new AtomicInteger();
            return new f2(Executors.newScheduledThreadPool(i16, new ThreadFactory() { // from class: kotlinx.coroutines.u3$$a
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    int i17 = i16;
                    String str2 = str;
                    if (i17 != 1) {
                        str2 = str2 + '-' + atomicInteger.incrementAndGet();
                    }
                    Thread thread = new Thread(runnable, str2);
                    thread.setDaemon(true);
                    return thread;
                }
            }));
        }
        throw new IllegalArgumentException(("Expected at least one thread, but " + i16 + " specified").toString());
    }
}
