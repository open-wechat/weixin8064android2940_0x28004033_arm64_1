package org.chromium.base.metrics;

import java.util.List;
import org.chromium.build.annotations.MainDex;

@MainDex
/* loaded from: classes14.dex */
public class RecordHistogram {
    private static int clampToInt(long j16) {
        if (j16 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j16 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j16;
    }

    public static List<HistogramBucket> getHistogramSamplesForTesting(String str) {
        return UmaRecorderHolder.get().getHistogramSamplesForTesting(str);
    }

    @Deprecated
    public static int getHistogramTotalCountForTesting(String str) {
        return UmaRecorderHolder.get().getHistogramTotalCountForTesting(str);
    }

    @Deprecated
    public static int getHistogramValueCountForTesting(String str, int i16) {
        return UmaRecorderHolder.get().getHistogramValueCountForTesting(str, i16);
    }

    public static void recordBooleanHistogram(String str, boolean z16) {
        UmaRecorderHolder.get().recordBooleanHistogram(str, z16);
    }

    public static void recordCount100000Histogram(String str, int i16) {
        UmaRecorderHolder.get().recordExponentialHistogram(str, i16, 1, 100000, 50);
    }

    public static void recordCount1000Histogram(String str, int i16) {
        UmaRecorderHolder.get().recordExponentialHistogram(str, i16, 1, 1000, 50);
    }

    public static void recordCount100Histogram(String str, int i16) {
        UmaRecorderHolder.get().recordExponentialHistogram(str, i16, 1, 100, 50);
    }

    public static void recordCount1MHistogram(String str, int i16) {
        UmaRecorderHolder.get().recordExponentialHistogram(str, i16, 1, 1000000, 50);
    }

    public static void recordCustomCountHistogram(String str, int i16, int i17, int i18, int i19) {
        UmaRecorderHolder.get().recordExponentialHistogram(str, i16, i17, i18, i19);
    }

    public static void recordCustomTimesHistogram(String str, long j16, long j17, long j18, int i16) {
        recordCustomTimesHistogramMilliseconds(str, j16, j17, j18, i16);
    }

    private static void recordCustomTimesHistogramMilliseconds(String str, long j16, long j17, long j18, int i16) {
        UmaRecorderHolder.get().recordExponentialHistogram(str, clampToInt(j16), clampToInt(j17), clampToInt(j18), i16);
    }

    public static void recordEnumeratedHistogram(String str, int i16, int i17) {
        recordExactLinearHistogram(str, i16, i17);
    }

    public static void recordExactLinearHistogram(String str, int i16, int i17) {
        UmaRecorderHolder.get().recordLinearHistogram(str, i16, 1, i17, i17 + 1);
    }

    public static void recordLinearCountHistogram(String str, int i16, int i17, int i18, int i19) {
        UmaRecorderHolder.get().recordLinearHistogram(str, i16, i17, i18, i19);
    }

    public static void recordLongTimesHistogram(String str, long j16) {
        recordCustomTimesHistogramMilliseconds(str, j16, 1L, 3600000L, 50);
    }

    public static void recordLongTimesHistogram100(String str, long j16) {
        recordCustomTimesHistogramMilliseconds(str, j16, 1L, 3600000L, 100);
    }

    public static void recordMediumTimesHistogram(String str, long j16) {
        recordCustomTimesHistogramMilliseconds(str, j16, 10L, 180000L, 50);
    }

    public static void recordMemoryKBHistogram(String str, int i16) {
        UmaRecorderHolder.get().recordExponentialHistogram(str, i16, 1000, 500000, 50);
    }

    public static void recordMemoryMediumMBHistogram(String str, int i16) {
        UmaRecorderHolder.get().recordExponentialHistogram(str, i16, 1, 4000, 100);
    }

    public static void recordPercentageHistogram(String str, int i16) {
        recordExactLinearHistogram(str, i16, 101);
    }

    public static void recordSparseHistogram(String str, int i16) {
        UmaRecorderHolder.get().recordSparseHistogram(str, i16);
    }

    public static void recordTimesHistogram(String str, long j16) {
        recordCustomTimesHistogramMilliseconds(str, j16, 1L, 10000L, 50);
    }
}
