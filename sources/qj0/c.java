package qj0;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes8.dex */
public class c extends rd5.f implements pj0.a {

    /* renamed from: v, reason: collision with root package name */
    public final ReentrantLock f337585v;

    public c(String str, int i16, int i17, BlockingQueue blockingQueue) {
        super(str, i16, i17, blockingQueue);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f337585v = reentrantLock;
        reentrantLock.newCondition();
    }

    @Override // rd5.f
    public void c(Thread thread, Runnable runnable) {
        ReentrantLock reentrantLock = this.f337585v;
        reentrantLock.lock();
        reentrantLock.unlock();
    }

    @Override // rd5.f, java.util.concurrent.Executor
    public void execute(Runnable runnable) throws Throwable {
        super.execute(runnable);
    }
}
