package wu0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import rd5.p;
import xu0.j;

/* loaded from: classes11.dex */
public class a extends rd5.f implements j {

    /* renamed from: v, reason: collision with root package name */
    public boolean f417247v;

    /* renamed from: w, reason: collision with root package name */
    public final ReentrantLock f417248w;

    /* renamed from: x, reason: collision with root package name */
    public final Condition f417249x;

    /* renamed from: y, reason: collision with root package name */
    public final BlockingQueue f417250y;

    public a(String str, int i16, int i17, BlockingQueue blockingQueue, p pVar) {
        super(str, i16, i17, blockingQueue, pVar);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f417248w = reentrantLock;
        this.f417249x = reentrantLock.newCondition();
        this.f417250y = blockingQueue;
    }

    @Override // rd5.f
    public void b(Runnable runnable, Throwable th6) {
    }

    @Override // rd5.f
    public void c(Thread thread, Runnable runnable) {
        ReentrantLock reentrantLock = this.f417248w;
        reentrantLock.lock();
        while (this.f417247v) {
            try {
                try {
                    this.f417249x.await();
                } catch (Exception e16) {
                    thread.interrupt();
                    m2.s("MicroMsg.imageloader.DefaultThreadPoolExecutor", "[cpan] before execute exception:%s", e16.toString());
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // rd5.f, java.util.concurrent.Executor
    public void execute(Runnable runnable) throws Throwable {
        super.execute(runnable);
    }

    @Override // xu0.j
    public boolean i() {
        return this.f417247v;
    }

    @Override // rd5.f, java.util.concurrent.ExecutorService, xu0.j
    public boolean isShutdown() {
        return super.isShutdown();
    }

    @Override // xu0.j
    public void pause() {
        ReentrantLock reentrantLock = this.f417248w;
        reentrantLock.lock();
        try {
            this.f417247v = true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // xu0.j
    public void remove(Object obj) {
        BlockingQueue blockingQueue = this.f417250y;
        if (blockingQueue != null) {
            blockingQueue.remove(obj);
        }
    }

    @Override // xu0.j
    public void resume() {
        ReentrantLock reentrantLock = this.f417248w;
        reentrantLock.lock();
        try {
            this.f417247v = false;
            this.f417249x.signalAll();
        } finally {
            reentrantLock.unlock();
        }
    }
}
