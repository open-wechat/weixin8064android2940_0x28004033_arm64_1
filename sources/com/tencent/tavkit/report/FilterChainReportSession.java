package com.tencent.tavkit.report;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class FilterChainReportSession {
    private static IReporter reporter;
    private Map<String, TimeConsumer> timeConsumerMap = new HashMap();

    public interface IReporter {
        void onCommit(Map<String, Long> map);
    }

    public static class TimeConsumer {
        private final String key;
        private long totalUs = 0;
        private long count = 0;

        public TimeConsumer(String str) {
            this.key = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long getAvgTimeUs() {
            long j16 = this.count;
            if (j16 == 0) {
                return 0L;
            }
            return this.totalUs / j16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tick(long j16) {
            this.totalUs += j16;
            this.count++;
        }
    }

    public static synchronized void setReporter(IReporter iReporter) {
        reporter = iReporter;
    }

    public void commit() {
        HashMap map = new HashMap();
        for (TimeConsumer timeConsumer : this.timeConsumerMap.values()) {
            if (timeConsumer != null) {
                map.put(timeConsumer.key, Long.valueOf(timeConsumer.getAvgTimeUs()));
            }
        }
        synchronized (FilterChainReportSession.class) {
            IReporter iReporter = reporter;
            if (iReporter != null) {
                iReporter.onCommit(map);
            }
        }
    }

    public void tick(String str, long j16) {
        TimeConsumer timeConsumer = this.timeConsumerMap.get(str);
        if (timeConsumer == null) {
            timeConsumer = new TimeConsumer(str);
            this.timeConsumerMap.put(timeConsumer.key, timeConsumer);
        }
        timeConsumer.tick(j16 / 1000);
    }
}
