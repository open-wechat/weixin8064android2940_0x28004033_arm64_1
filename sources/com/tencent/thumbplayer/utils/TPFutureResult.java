package com.tencent.thumbplayer.utils;

/* loaded from: classes11.dex */
public class TPFutureResult {
    private static final int INTERRUPTED_TIMES = 2;
    private static final String TAG = "TPFutureResult";
    private Object mRealResult = null;
    private boolean mIsReady = false;
    private Throwable mException = null;

    private void waitAndDealInterrupted() throws InterruptedException {
        int i16 = 2;
        boolean z16 = false;
        while (true) {
            i16--;
            if (i16 < 0) {
                break;
            }
            try {
                wait();
                break;
            } catch (InterruptedException unused) {
                TPLogUtil.i(TAG, "getResult wait has InterruptedException, interrupted:" + i16);
                z16 = true;
            }
        }
        if (z16) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized Object getResult() {
        if (!this.mIsReady) {
            waitAndDealInterrupted();
        }
        Throwable th6 = this.mException;
        if (th6 != null) {
            throw th6;
        }
        return this.mRealResult;
    }

    public synchronized void setException(Throwable th6) {
        if (th6 != null) {
            this.mException = th6;
            this.mIsReady = true;
            notifyAll();
        }
    }

    public synchronized void setResult(Object obj) {
        if (this.mIsReady) {
            return;
        }
        this.mRealResult = obj;
        this.mIsReady = true;
        notifyAll();
    }

    private void waitAndDealInterrupted(long j16) throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z16 = false;
        while (j16 > 0) {
            try {
                wait(j16);
                break;
            } catch (InterruptedException unused) {
                j16 -= System.currentTimeMillis() - jCurrentTimeMillis;
                TPLogUtil.i(TAG, "getResult wait has InterruptedException, remainTime:" + j16);
                z16 = true;
            }
        }
        if (z16) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized Object getResult(long j16) {
        if (!this.mIsReady) {
            waitAndDealInterrupted(j16);
        }
        Throwable th6 = this.mException;
        if (th6 == null) {
        } else {
            throw th6;
        }
        return this.mRealResult;
    }
}
