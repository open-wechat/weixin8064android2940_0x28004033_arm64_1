package com.tencent.wcdb.database;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class SQLiteAsyncCheckpointer implements SQLiteCheckpointListener, Handler.Callback {
    private static final int DEFAULT_BLOCKING_THRESHOLD = Integer.MAX_VALUE;
    private static final long DEFAULT_DELAY = 10000;
    private static final int DEFAULT_THRESHOLD = 0;
    private static HandlerThread gDefaultThread;
    private static final Object gDefaultThreadLock = new Object();
    private static int gDefaultThreadRefCount;
    private final int mBlockingThreshold;
    private final long mDelay;
    private Handler mHandler;
    private int mLastSyncMode;
    private Looper mLooper;
    private final HashSet<Pair<SQLiteDatabase, String>> mPendingCheckpoints;
    private final int mThreshold;
    private boolean mUseDefaultLooper;

    public SQLiteAsyncCheckpointer() {
        this(null, 0, Integer.MAX_VALUE, DEFAULT_DELAY);
    }

    private static Looper acquireDefaultLooper() {
        Looper looper;
        synchronized (gDefaultThreadLock) {
            int i16 = gDefaultThreadRefCount;
            gDefaultThreadRefCount = i16 + 1;
            if (i16 == 0) {
                if (gDefaultThread != null) {
                    throw new AssertionError("gDefaultThread == null");
                }
                HandlerThread handlerThread = new HandlerThread("WCDB.AsyncCheckpointer", 4);
                gDefaultThread = handlerThread;
                handlerThread.start();
            }
            looper = gDefaultThread.getLooper();
        }
        return looper;
    }

    private static void releaseDefaultLooper() {
        synchronized (gDefaultThreadLock) {
            int i16 = gDefaultThreadRefCount - 1;
            gDefaultThreadRefCount = i16;
            if (i16 <= 0) {
                if (i16 < 0) {
                    throw new AssertionError("gDefaultThreadRefCount == 0");
                }
                gDefaultThread.quit();
                gDefaultThread = null;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Pair pair = (Pair) message.obj;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) pair.first;
        String str = (String) pair.second;
        boolean z16 = message.arg1 != 0;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            Pair<Integer, Integer> pairWalCheckpoint = sQLiteDatabase.walCheckpoint(str, z16);
            onCheckpointResult(sQLiteDatabase, ((Integer) pairWalCheckpoint.first).intValue(), ((Integer) pairWalCheckpoint.second).intValue(), SystemClock.uptimeMillis() - jUptimeMillis);
            sQLiteDatabase.releaseReference();
            synchronized (this.mPendingCheckpoints) {
                if (!this.mPendingCheckpoints.remove(pair)) {
                    throw new AssertionError("mPendingCheckpoints.remove(p)");
                }
            }
            return true;
        } catch (Throwable th6) {
            sQLiteDatabase.releaseReference();
            throw th6;
        }
    }

    @Override // com.tencent.wcdb.database.SQLiteCheckpointListener
    public void onAttach(SQLiteDatabase sQLiteDatabase) {
        if (this.mLooper == null) {
            this.mLooper = acquireDefaultLooper();
            this.mUseDefaultLooper = true;
        }
        this.mHandler = new Handler(this.mLooper, this);
        this.mLastSyncMode = sQLiteDatabase.getSynchronousMode();
        sQLiteDatabase.setSynchronousMode(1);
    }

    public void onCheckpointResult(SQLiteDatabase sQLiteDatabase, int i16, int i17, long j16) {
    }

    @Override // com.tencent.wcdb.database.SQLiteCheckpointListener
    public void onDetach(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.setSynchronousMode(this.mLastSyncMode);
        this.mHandler = null;
        if (this.mUseDefaultLooper) {
            this.mLooper = null;
            releaseDefaultLooper();
            this.mUseDefaultLooper = false;
        }
    }

    @Override // com.tencent.wcdb.database.SQLiteCheckpointListener
    public void onWALCommit(SQLiteDatabase sQLiteDatabase, String str, int i16) {
        boolean zAdd;
        if (i16 < this.mThreshold) {
            return;
        }
        int i17 = i16 >= this.mBlockingThreshold ? 1 : 0;
        Pair<SQLiteDatabase, String> pair = new Pair<>(sQLiteDatabase, str);
        synchronized (this.mPendingCheckpoints) {
            zAdd = this.mPendingCheckpoints.add(pair);
        }
        if (zAdd) {
            sQLiteDatabase.acquireReference();
            this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(0, i17, 0, pair), this.mDelay);
        }
    }

    public SQLiteAsyncCheckpointer(Looper looper) {
        this(looper, 0, Integer.MAX_VALUE, DEFAULT_DELAY);
    }

    public SQLiteAsyncCheckpointer(Looper looper, int i16, int i17, long j16) {
        this.mLooper = looper;
        this.mThreshold = i16;
        this.mBlockingThreshold = i17;
        this.mDelay = j16;
        this.mPendingCheckpoints = new HashSet<>();
    }
}
