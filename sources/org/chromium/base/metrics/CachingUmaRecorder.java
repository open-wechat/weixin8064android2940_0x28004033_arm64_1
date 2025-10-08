package org.chromium.base.metrics;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.chromium.base.Callback;
import org.chromium.base.Log;
import org.chromium.build.BuildConfig;

/* loaded from: classes14.dex */
final class CachingUmaRecorder implements UmaRecorder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_HISTOGRAM_COUNT = 256;
    static final int MAX_USER_ACTION_COUNT = 256;
    private static final String TAG = "CachingUmaRecorder";
    private UmaRecorder mDelegate;
    private int mDroppedUserActionCount;
    private List<Callback<String>> mUserActionCallbacksForTesting;
    private final ReentrantReadWriteLock mRwLock = new ReentrantReadWriteLock(false);
    private Map<String, Histogram> mHistogramByName = new HashMap();
    private AtomicInteger mDroppedHistogramSampleCount = new AtomicInteger();
    private List<UserAction> mUserActions = new ArrayList();

    public static class Histogram {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final int MAX_SAMPLE_COUNT = 256;
        private final int mMax;
        private final int mMin;
        private final String mName;
        private final int mNumBuckets;
        private final List<Integer> mSamples = new ArrayList(1);
        private final int mType;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes11.dex */
        public @interface Type {
            public static final int BOOLEAN = 1;
            public static final int EXPONENTIAL = 2;
            public static final int LINEAR = 3;
            public static final int SPARSE = 4;
        }

        public Histogram(int i16, String str, int i17, int i18, int i19) {
            this.mType = i16;
            this.mName = str;
            this.mMin = i17;
            this.mMax = i18;
            this.mNumBuckets = i19;
        }

        public synchronized boolean addSample(int i16, String str, int i17, int i18, int i19, int i26) {
            if (this.mSamples.size() >= 256) {
                return false;
            }
            this.mSamples.add(Integer.valueOf(i17));
            return true;
        }

        public synchronized int flushTo(UmaRecorder umaRecorder) {
            int size;
            int i16 = this.mType;
            int i17 = 0;
            if (i16 == 1) {
                for (int i18 = 0; i18 < this.mSamples.size(); i18++) {
                    umaRecorder.recordBooleanHistogram(this.mName, this.mSamples.get(i18).intValue() != 0);
                }
            } else if (i16 == 2) {
                while (i17 < this.mSamples.size()) {
                    umaRecorder.recordExponentialHistogram(this.mName, this.mSamples.get(i17).intValue(), this.mMin, this.mMax, this.mNumBuckets);
                    i17++;
                }
            } else if (i16 == 3) {
                while (i17 < this.mSamples.size()) {
                    umaRecorder.recordLinearHistogram(this.mName, this.mSamples.get(i17).intValue(), this.mMin, this.mMax, this.mNumBuckets);
                    i17++;
                }
            } else if (i16 == 4) {
                while (i17 < this.mSamples.size()) {
                    umaRecorder.recordSparseHistogram(this.mName, this.mSamples.get(i17).intValue());
                    i17++;
                }
            }
            size = this.mSamples.size();
            this.mSamples.clear();
            return size;
        }
    }

    public static class UserAction {
        private final long mElapsedRealtimeMillis;
        private final String mName;

        public UserAction(String str, long j16) {
            this.mName = str;
            this.mElapsedRealtimeMillis = j16;
        }

        public void flushTo(UmaRecorder umaRecorder) {
            umaRecorder.recordUserAction(this.mName, this.mElapsedRealtimeMillis);
        }
    }

    private void cacheHistogramSampleAlreadyWriteLocked(int i16, String str, int i17, int i18, int i19, int i26) {
        Histogram histogram = this.mHistogramByName.get(str);
        if (histogram == null) {
            if (this.mHistogramByName.size() >= 256) {
                this.mDroppedHistogramSampleCount.incrementAndGet();
                return;
            } else {
                Histogram histogram2 = new Histogram(i16, str, i18, i19, i26);
                this.mHistogramByName.put(str, histogram2);
                histogram = histogram2;
            }
        }
        if (histogram.addSample(i16, str, i17, i18, i19, i26)) {
            return;
        }
        this.mDroppedHistogramSampleCount.incrementAndGet();
    }

    private void cacheOrRecordHistogramSample(int i16, String str, int i17, int i18, int i19, int i26) {
        if (tryAppendOrRecordSample(i16, str, i17, i18, i19, i26)) {
            return;
        }
        this.mRwLock.writeLock().lock();
        try {
            if (this.mDelegate == null) {
                cacheHistogramSampleAlreadyWriteLocked(i16, str, i17, i18, i19, i26);
                return;
            }
            this.mRwLock.readLock().lock();
            try {
                recordHistogramSampleAlreadyLocked(i16, str, i17, i18, i19, i26);
            } finally {
                this.mRwLock.readLock().unlock();
            }
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    private void flushHistogramsAlreadyLocked(Map<String, Histogram> map, int i16) {
        int size = map.size();
        Iterator<Histogram> it = map.values().iterator();
        int iFlushTo = 0;
        while (it.hasNext()) {
            iFlushTo += it.next().flushTo(this.mDelegate);
        }
        Log.i(TAG, "Flushed %d samples from %d histograms, %d samples were dropped.", Integer.valueOf(iFlushTo), Integer.valueOf(size), Integer.valueOf(i16));
    }

    private void flushUserActionsAlreadyLocked(List<UserAction> list, int i16) {
        Iterator<UserAction> it = list.iterator();
        while (it.hasNext()) {
            it.next().flushTo(this.mDelegate);
        }
        Log.i(TAG, "Flushed %d user action samples, %d samples were dropped.", Integer.valueOf(list.size()), Integer.valueOf(i16));
    }

    private void recordHistogramSampleAlreadyLocked(int i16, String str, int i17, int i18, int i19, int i26) {
        if (i16 == 1) {
            this.mDelegate.recordBooleanHistogram(str, i17 != 0);
            return;
        }
        if (i16 == 2) {
            this.mDelegate.recordExponentialHistogram(str, i17, i18, i19, i26);
            return;
        }
        if (i16 == 3) {
            this.mDelegate.recordLinearHistogram(str, i17, i18, i19, i26);
        } else if (i16 == 4) {
            this.mDelegate.recordSparseHistogram(str, i17);
        } else {
            throw new UnsupportedOperationException("Unknown histogram type " + i16);
        }
    }

    private void swapUserActionCallbacksForTesting(UmaRecorder umaRecorder, UmaRecorder umaRecorder2) {
        if (this.mUserActionCallbacksForTesting == null) {
            return;
        }
        for (int i16 = 0; i16 < this.mUserActionCallbacksForTesting.size(); i16++) {
            if (umaRecorder != null) {
                umaRecorder.removeUserActionCallbackForTesting(this.mUserActionCallbacksForTesting.get(i16));
            }
            if (umaRecorder2 != null) {
                umaRecorder2.addUserActionCallbackForTesting(this.mUserActionCallbacksForTesting.get(i16));
            }
        }
    }

    private boolean tryAppendOrRecordSample(int i16, String str, int i17, int i18, int i19, int i26) {
        this.mRwLock.readLock().lock();
        try {
            if (this.mDelegate != null) {
                recordHistogramSampleAlreadyLocked(i16, str, i17, i18, i19, i26);
            } else {
                Histogram histogram = this.mHistogramByName.get(str);
                if (histogram == null) {
                    this.mRwLock.readLock().unlock();
                    return false;
                }
                if (!histogram.addSample(i16, str, i17, i18, i19, i26)) {
                    this.mDroppedHistogramSampleCount.incrementAndGet();
                }
            }
            return true;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }

    @Override // org.chromium.base.metrics.UmaRecorder
    public void addUserActionCallbackForTesting(Callback<String> callback) {
        this.mRwLock.writeLock().lock();
        try {
            if (this.mUserActionCallbacksForTesting == null) {
                this.mUserActionCallbacksForTesting = new ArrayList();
            }
            this.mUserActionCallbacksForTesting.add(callback);
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                umaRecorder.addUserActionCallbackForTesting(callback);
            }
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List<org.chromium.base.metrics.HistogramBucket>] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.List] */
    @Override // org.chromium.base.metrics.UmaRecorder
    public List<HistogramBucket> getHistogramSamplesForTesting(String str) {
        Integer[] numArr;
        ?? arrayList;
        this.mRwLock.readLock().lock();
        try {
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                arrayList = umaRecorder.getHistogramSamplesForTesting(str);
            } else {
                Histogram histogram = this.mHistogramByName.get(str);
                if (histogram == null) {
                    arrayList = Collections.emptyList();
                } else {
                    synchronized (histogram) {
                        numArr = (Integer[]) histogram.mSamples.toArray(new Integer[0]);
                    }
                    Arrays.sort(numArr);
                    arrayList = new ArrayList();
                    int i16 = 0;
                    while (i16 < numArr.length) {
                        int iIntValue = numArr[i16].intValue();
                        int i17 = 0;
                        do {
                            i17++;
                            i16++;
                            if (i16 < numArr.length) {
                            }
                            arrayList.add(new HistogramBucket(iIntValue, iIntValue + 1, i17));
                        } while (numArr[i16].intValue() == iIntValue);
                        arrayList.add(new HistogramBucket(iIntValue, iIntValue + 1, i17));
                    }
                }
            }
            return arrayList;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }

    @Override // org.chromium.base.metrics.UmaRecorder
    public int getHistogramTotalCountForTesting(String str) {
        int size;
        this.mRwLock.readLock().lock();
        try {
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                return umaRecorder.getHistogramTotalCountForTesting(str);
            }
            Histogram histogram = this.mHistogramByName.get(str);
            if (histogram == null) {
                this.mRwLock.readLock().unlock();
                return 0;
            }
            synchronized (histogram) {
                size = histogram.mSamples.size();
            }
            return size;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }

    @Override // org.chromium.base.metrics.UmaRecorder
    public int getHistogramValueCountForTesting(String str, int i16) {
        int i17;
        this.mRwLock.readLock().lock();
        try {
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                return umaRecorder.getHistogramValueCountForTesting(str, i16);
            }
            Histogram histogram = this.mHistogramByName.get(str);
            if (histogram == null) {
                return 0;
            }
            synchronized (histogram) {
                i17 = 0;
                for (int i18 = 0; i18 < histogram.mSamples.size(); i18++) {
                    if (((Integer) histogram.mSamples.get(i18)).intValue() == i16) {
                        i17++;
                    }
                }
            }
            return i17;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }

    @Override // org.chromium.base.metrics.UmaRecorder
    public void recordBooleanHistogram(String str, boolean z16) {
        cacheOrRecordHistogramSample(1, str, z16 ? 1 : 0, 0, 0, 0);
    }

    @Override // org.chromium.base.metrics.UmaRecorder
    public void recordExponentialHistogram(String str, int i16, int i17, int i18, int i19) {
        cacheOrRecordHistogramSample(2, str, i16, i17, i18, i19);
    }

    @Override // org.chromium.base.metrics.UmaRecorder
    public void recordLinearHistogram(String str, int i16, int i17, int i18, int i19) {
        cacheOrRecordHistogramSample(3, str, i16, i17, i18, i19);
    }

    @Override // org.chromium.base.metrics.UmaRecorder
    public void recordSparseHistogram(String str, int i16) {
        cacheOrRecordHistogramSample(4, str, i16, 0, 0, 0);
    }

    @Override // org.chromium.base.metrics.UmaRecorder
    public void recordUserAction(String str, long j16) {
        this.mRwLock.readLock().lock();
        try {
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                umaRecorder.recordUserAction(str, j16);
                return;
            }
            this.mRwLock.readLock().unlock();
            this.mRwLock.writeLock().lock();
            try {
                if (this.mDelegate != null) {
                    this.mRwLock.readLock().lock();
                    try {
                        this.mDelegate.recordUserAction(str, j16);
                        return;
                    } finally {
                    }
                }
                if (this.mUserActions.size() < 256) {
                    this.mUserActions.add(new UserAction(str, j16));
                } else {
                    this.mDroppedUserActionCount++;
                }
                if (this.mUserActionCallbacksForTesting != null) {
                    for (int i16 = 0; i16 < this.mUserActionCallbacksForTesting.size(); i16++) {
                        this.mUserActionCallbacksForTesting.get(i16).lambda$bind$0(str);
                    }
                }
            } finally {
                this.mRwLock.writeLock().unlock();
            }
        } finally {
        }
    }

    @Override // org.chromium.base.metrics.UmaRecorder
    public void removeUserActionCallbackForTesting(Callback<String> callback) {
        this.mRwLock.writeLock().lock();
        try {
            List<Callback<String>> list = this.mUserActionCallbacksForTesting;
            if (list == null) {
                return;
            }
            list.remove(callback);
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                umaRecorder.removeUserActionCallbackForTesting(callback);
            }
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    public UmaRecorder setDelegate(UmaRecorder umaRecorder) {
        Map<String, Histogram> map;
        int andSet;
        this.mRwLock.writeLock().lock();
        try {
            UmaRecorder umaRecorder2 = this.mDelegate;
            this.mDelegate = umaRecorder;
            if (BuildConfig.IS_FOR_TEST) {
                swapUserActionCallbacksForTesting(umaRecorder2, umaRecorder);
            }
            if (umaRecorder == null) {
                return umaRecorder2;
            }
            List<UserAction> list = null;
            int i16 = 0;
            if (this.mHistogramByName.isEmpty()) {
                map = null;
                andSet = 0;
            } else {
                map = this.mHistogramByName;
                this.mHistogramByName = new HashMap();
                andSet = this.mDroppedHistogramSampleCount.getAndSet(0);
            }
            if (!this.mUserActions.isEmpty()) {
                list = this.mUserActions;
                this.mUserActions = new ArrayList();
                int i17 = this.mDroppedUserActionCount;
                this.mDroppedUserActionCount = 0;
                i16 = i17;
            }
            this.mRwLock.readLock().lock();
            if (map != null) {
                try {
                    flushHistogramsAlreadyLocked(map, andSet);
                } catch (Throwable th6) {
                    this.mRwLock.readLock().unlock();
                    throw th6;
                }
            }
            if (list != null) {
                flushUserActionsAlreadyLocked(list, i16);
            }
            this.mRwLock.readLock().unlock();
            return umaRecorder2;
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }
}
