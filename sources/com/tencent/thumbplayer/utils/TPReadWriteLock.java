package com.tencent.thumbplayer.utils;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public class TPReadWriteLock extends ReentrantReadWriteLock {
    private static final int INTERRUPTED_TIMES = 3;
    private static final String TAG = "TPReadWriteLock";
    private Condition mWriteLockCond = writeLock().newCondition();

    public void read() {
        readLock().lock();
    }

    public boolean readTryLock(long j16) throws InterruptedException {
        int i16 = 3;
        while (true) {
            i16--;
            if (i16 < 0) {
                throw new InterruptedException("tryLock interrupted.");
            }
            try {
                return readLock().tryLock(j16, TimeUnit.MICROSECONDS);
            } catch (InterruptedException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
    }

    public void unReadLock() {
        readLock().unlock();
    }

    public void unWriteLock() {
        writeLock().unlock();
    }

    public void write() {
        writeLock().lock();
    }

    public void writeLockCondSignal() {
        this.mWriteLockCond.signal();
    }

    public void writeLockCondSignalAll() {
        this.mWriteLockCond.signalAll();
    }

    public boolean writeLockCondWait(long j16) {
        int i16 = 3;
        while (true) {
            i16--;
            if (i16 < 0) {
                return false;
            }
            try {
                return this.mWriteLockCond.await(j16, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
    }

    public boolean writeTryLock(long j16) throws InterruptedException {
        int i16 = 3;
        while (true) {
            i16--;
            if (i16 < 0) {
                throw new InterruptedException("tryLock interrupted.");
            }
            try {
                return writeLock().tryLock(j16, TimeUnit.MICROSECONDS);
            } catch (InterruptedException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
    }
}
