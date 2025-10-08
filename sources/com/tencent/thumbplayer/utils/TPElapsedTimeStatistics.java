package com.tencent.thumbplayer.utils;

import android.os.SystemClock;

/* loaded from: classes14.dex */
public class TPElapsedTimeStatistics {
    private long mLastPointTimeMs;
    private long mStartTimeMs;

    public long costTimeMsFromLastPoint() {
        return SystemClock.elapsedRealtime() - this.mLastPointTimeMs;
    }

    public long costTimeMsFromLastPointAndPoint() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = jElapsedRealtime - this.mLastPointTimeMs;
        this.mLastPointTimeMs = jElapsedRealtime;
        return j16;
    }

    public long costTimeMsFromStartPoint() {
        return SystemClock.elapsedRealtime() - this.mStartTimeMs;
    }

    public long costTimeMsFromStartPointAndPoint() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mLastPointTimeMs = jElapsedRealtime;
        return jElapsedRealtime - this.mStartTimeMs;
    }

    public void point() {
        this.mLastPointTimeMs = SystemClock.elapsedRealtime();
    }

    public void startPoint() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mStartTimeMs = jElapsedRealtime;
        this.mLastPointTimeMs = jElapsedRealtime;
    }
}
