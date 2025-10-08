package m0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class c implements ThreadFactory {

    /* renamed from: d */
    public final AtomicInteger f301585d = new AtomicInteger(0);

    public c(d dVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f301585d.getAndIncrement())));
        return thread;
    }
}
