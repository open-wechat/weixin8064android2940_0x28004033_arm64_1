package com.tencent.qqmusic.mediaplayer;

import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes14.dex */
public class DataRangeTracker {
    private static final long LOCK_INTERVAL = 1000;
    private static final String TAG = "DataRangeTracker";
    private long waitingPosition;
    private int waitingSize;
    private final ArrayList<Range> mDownloadDataList = new ArrayList<>();
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private long mFileTotalSize = 0;
    private boolean isUpstreamSizeSet = false;
    private Comparator<Range> mComparator = new Comparator<Range>() { // from class: com.tencent.qqmusic.mediaplayer.DataRangeTracker.1
        @Override // java.util.Comparator
        public int compare(Range range, Range range2) {
            return (int) (range.first - range2.first);
        }
    };

    public interface LockJudgerCallback {
        boolean isToAbandonLock();
    }

    public static class Range {
        private final long first;
        private final long second;

        public String toString() {
            return "[" + this.first + ", " + this.second + ']';
        }

        private Range(long j16, long j17) {
            this.first = j16;
            this.second = j17;
        }
    }

    private void lockRead() {
        this.lock.readLock().lock();
    }

    private synchronized void unlock() {
        Logger.i(TAG, "[unlock].");
        notifyAll();
    }

    private void unlockRead() {
        this.lock.readLock().unlock();
    }

    public void abandonLock() {
        Logger.i(TAG, "[abandonLock]");
        unblock();
        unlock();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addRange(long r22, long r24, boolean r26) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.DataRangeTracker.addRange(long, long, boolean):void");
    }

    public void block() {
        Logger.i(TAG, "[block]");
    }

    public long findEnd(long j16) {
        int i16;
        lockRead();
        try {
            int size = this.mDownloadDataList.size();
            if (size == 0) {
                unlockRead();
                return -1L;
            }
            for (int i17 = 0; i17 < size; i17++) {
                if (j16 < this.mDownloadDataList.get(i17).first) {
                    return this.mDownloadDataList.get(i17).first - 1;
                }
                if (j16 <= this.mDownloadDataList.get(i17).second && (i16 = i17 + 1) < size) {
                    return this.mDownloadDataList.get(i16).first - 1;
                }
            }
            unlockRead();
            return 0L;
        } finally {
            unlockRead();
        }
    }

    public long findStart(long j16) {
        lockRead();
        try {
            int size = this.mDownloadDataList.size();
            if (size == 0) {
                unlockRead();
                return -1L;
            }
            long j17 = this.mDownloadDataList.get(0).second + 1;
            for (int i16 = 0; i16 < size; i16++) {
                if (j16 < this.mDownloadDataList.get(i16).first) {
                    return j17;
                }
                j17 = this.mDownloadDataList.get(i16).second + 1;
                if (j16 <= this.mDownloadDataList.get(i16).second) {
                    return this.mDownloadDataList.get(i16).second + 1;
                }
            }
            return this.mDownloadDataList.get(r10.size() - 1).second + 1;
        } finally {
            unlockRead();
        }
    }

    public long getContinuousEnd() {
        lockRead();
        try {
            if (this.mDownloadDataList.size() != 0) {
                return this.mDownloadDataList.get(0).second;
            }
            unlockRead();
            return -1L;
        } finally {
            unlockRead();
        }
    }

    public long getContinuousStart() {
        lockRead();
        try {
            if (this.mDownloadDataList.size() != 0) {
                return this.mDownloadDataList.get(0).first;
            }
            unlockRead();
            return -1L;
        } finally {
            unlockRead();
        }
    }

    public boolean isCached(long j16, int i16) {
        lockRead();
        try {
            long jFindStart = findStart(j16);
            long j17 = i16 + j16;
            long jFindStart2 = findStart(j17);
            long jFindEnd = findEnd(j16);
            long jFindEnd2 = findEnd(j17);
            if (jFindStart != jFindStart2 || jFindEnd != jFindEnd2) {
                return false;
            }
            if (jFindEnd == -1) {
                return false;
            }
            long j18 = this.mFileTotalSize;
            if (j18 > 0 && j17 > j18) {
                j17 = j18;
            }
            return j17 <= jFindStart;
        } finally {
            unlockRead();
        }
    }

    public synchronized boolean lock(long j16, int i16, long j17, LockJudgerCallback lockJudgerCallback) {
        Logger.i(TAG, "[lock] position = [" + j16 + "]. size = [" + i16 + "]. timeout = [" + j17 + "].");
        this.waitingPosition = j16;
        this.waitingSize = i16;
        int i17 = (int) (j17 / 1000);
        if (i17 <= 0) {
            i17 = 1;
        }
        int i18 = 0;
        while (true) {
            if (i18 >= i17) {
                break;
            }
            wait(1000L);
            if (lockJudgerCallback != null && lockJudgerCallback.isToAbandonLock()) {
                Logger.i(TAG, "lockJudgerCallback.isToAbandonLock() is true, exit the wait loop");
                break;
            }
            if (isCached(this.waitingPosition, this.waitingSize)) {
                Logger.i(TAG, "isCached(waitingPosition, waitingSize) is true, exit the wait loop, wawaitingPosition = " + this.waitingPosition + ", waitingSize = " + this.waitingSize);
                break;
            }
            Logger.i(TAG, "continue [lock] position = [" + j16 + "]. size = [" + i16 + "]. totalSize = [" + this.mFileTotalSize + "]. findStart(position) = [" + findStart(j16) + "]. i = " + i18);
            i18++;
        }
        return true;
    }

    public void setFileTotalSize(long j16, boolean z16) {
        if (j16 <= 0 || this.mFileTotalSize == j16) {
            return;
        }
        Logger.i(TAG, "setFileTotalSize mFileTotalSize = " + this.mFileTotalSize + " isUpstreamSizeSet = " + this.isUpstreamSizeSet + " fileTotalSize = " + j16 + " isUpstreamSize = " + z16);
        if (!this.isUpstreamSizeSet) {
            this.mFileTotalSize = j16;
            this.isUpstreamSizeSet = z16;
        } else if (z16) {
            this.mFileTotalSize = j16;
        }
    }

    public void unblock() {
        Logger.i(TAG, "[unblock]");
    }
}
