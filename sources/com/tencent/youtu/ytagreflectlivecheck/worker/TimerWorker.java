package com.tencent.youtu.ytagreflectlivecheck.worker;

import android.os.SystemClock;
import com.tencent.youtu.ytagreflectlivecheck.jni.YTAGReflectLiveCheckJNIInterface;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes13.dex */
public abstract class TimerWorker {
    private static final String TAG = "CloudFaceCountDownTimer";
    private volatile boolean mCancelled = false;
    private final long mCountdownInterval;
    private final long mMillisInFuture;
    private long mStopTimeInFuture;
    private volatile Timer mTimer;
    private volatile TimerTask mTimerTask;

    public TimerWorker(long j16, long j17) {
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[TimerWorker.TimerWorker] mCountDownTimer");
        this.mMillisInFuture = j16;
        this.mCountdownInterval = j17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void continueTimerJudge() {
        if (this.mCancelled) {
            return;
        }
        long jElapsedRealtime = this.mStopTimeInFuture - SystemClock.elapsedRealtime();
        if (jElapsedRealtime <= 0) {
            cancel();
            onFinish();
        } else {
            if (jElapsedRealtime < this.mCountdownInterval) {
                return;
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            onTick(jElapsedRealtime);
            long jElapsedRealtime3 = (jElapsedRealtime2 + this.mCountdownInterval) - SystemClock.elapsedRealtime();
            while (jElapsedRealtime3 < 0) {
                jElapsedRealtime3 += this.mCountdownInterval;
            }
        }
    }

    public final synchronized void cancel() {
        this.mCancelled = true;
        if (this.mTimer != null) {
            this.mTimer.cancel();
            this.mTimer = null;
        }
        if (this.mTimerTask != null) {
            this.mTimerTask.cancel();
            this.mTimerTask = null;
        }
    }

    public abstract void onFinish();

    public abstract void onTick(long j16);

    public final synchronized TimerWorker start() {
        this.mCancelled = false;
        if (this.mMillisInFuture <= 0) {
            onFinish();
            return this;
        }
        this.mStopTimeInFuture = SystemClock.elapsedRealtime() + this.mMillisInFuture;
        this.mTimer = new Timer();
        this.mTimerTask = new TimerTask() { // from class: com.tencent.youtu.ytagreflectlivecheck.worker.TimerWorker.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (TimerWorker.this.mCancelled) {
                    return;
                }
                TimerWorker.this.continueTimerJudge();
            }
        };
        this.mTimer.schedule(this.mTimerTask, 0L, this.mCountdownInterval);
        return this;
    }
}
