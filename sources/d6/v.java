package d6;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes11.dex */
public class v implements ThreadFactory {

    /* renamed from: d */
    public int f208281d = 0;

    public v(y yVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
        threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.f208281d);
        this.f208281d = this.f208281d + 1;
        return threadNewThread;
    }
}
