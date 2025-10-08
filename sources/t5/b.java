package t5;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public class b implements ThreadFactory {

    /* renamed from: d */
    public final AtomicInteger f361454d = new AtomicInteger(0);

    /* renamed from: e */
    public final /* synthetic */ boolean f361455e;

    public b(d dVar, boolean z16) {
        this.f361455e = z16;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, (this.f361455e ? "WM.task-" : "androidx.work-") + this.f361454d.incrementAndGet());
    }
}
