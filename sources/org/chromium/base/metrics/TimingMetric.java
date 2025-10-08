package org.chromium.base.metrics;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.chromium.base.TimeUtils;

/* loaded from: classes11.dex */
public class TimingMetric implements AutoCloseable {
    private final String mMetricName;
    private long mStartTime;
    private final int mTimerType;

    @Retention(RetentionPolicy.SOURCE)
    public @interface TimerType {
        public static final int MEDIUM_UPTIME = 1;
        public static final int SHORT_THREAD_TIME = 2;
        public static final int SHORT_UPTIME = 0;
    }

    private TimingMetric(String str, int i16) {
        this.mMetricName = str;
        this.mTimerType = i16;
    }

    public static TimingMetric mediumUptime(String str) {
        TimingMetric timingMetric = new TimingMetric(str, 1);
        timingMetric.mStartTime = TimeUtils.uptimeMillis();
        return timingMetric;
    }

    public static TimingMetric shortThreadTime(String str) {
        TimingMetric timingMetric = new TimingMetric(str, 2);
        timingMetric.mStartTime = TimeUtils.currentThreadTimeMillis();
        return timingMetric;
    }

    public static TimingMetric shortUptime(String str) {
        TimingMetric timingMetric = new TimingMetric(str, 0);
        timingMetric.mStartTime = TimeUtils.uptimeMillis();
        return timingMetric;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        String str = this.mMetricName;
        long j16 = this.mStartTime;
        if (j16 == 0) {
            return;
        }
        this.mStartTime = 0L;
        int i16 = this.mTimerType;
        if (i16 == 0) {
            RecordHistogram.recordTimesHistogram(str, TimeUtils.uptimeMillis() - j16);
        } else if (i16 == 1) {
            RecordHistogram.recordMediumTimesHistogram(str, TimeUtils.uptimeMillis() - j16);
        } else {
            if (i16 != 2) {
                return;
            }
            RecordHistogram.recordTimesHistogram(str, TimeUtils.currentThreadTimeMillis() - j16);
        }
    }
}
