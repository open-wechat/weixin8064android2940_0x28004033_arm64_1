package com.tencent.mm.plugin.emoji.sync;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes11.dex */
public class d extends rd5.f implements xu0.j {

    /* renamed from: v, reason: collision with root package name */
    public boolean f92248v;

    /* renamed from: w, reason: collision with root package name */
    public final ReentrantLock f92249w;

    /* renamed from: x, reason: collision with root package name */
    public final Condition f92250x;

    public d(int i16, int i17, BlockingQueue blockingQueue) {
        super("bkg_loader_default", i16, i17, blockingQueue);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f92249w = reentrantLock;
        this.f92250x = reentrantLock.newCondition();
    }

    @Override // rd5.f
    public void c(Thread thread, Runnable runnable) {
        ReentrantLock reentrantLock = this.f92249w;
        reentrantLock.lock();
        while (this.f92248v) {
            try {
                try {
                    this.f92250x.await();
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
        return this.f92248v;
    }

    @Override // rd5.f, java.util.concurrent.ExecutorService, xu0.j
    public boolean isShutdown() {
        return super.isShutdown();
    }

    @Override // xu0.j
    public void pause() {
        ReentrantLock reentrantLock = this.f92249w;
        reentrantLock.lock();
        try {
            this.f92248v = true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // xu0.j
    public void remove(Object obj) {
    }

    @Override // xu0.j
    public void resume() {
        ReentrantLock reentrantLock = this.f92249w;
        reentrantLock.lock();
        try {
            this.f92248v = false;
            this.f92250x.signalAll();
        } finally {
            reentrantLock.unlock();
        }
    }
}
