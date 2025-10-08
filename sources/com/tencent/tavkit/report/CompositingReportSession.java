package com.tencent.tavkit.report;

import com.tencent.tavkit.report.FilterChainReportSession;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public final class CompositingReportSession {
    private static final int FLUSH_DURATION_THRESHOLD = 10;
    private static final String REPORT_EVENT = "android_tavkit_compositing";
    public static final String REPORT_KEY_AVG_RENDER_TIME_US = "avg_render_time_us";
    private static final String REPORT_SERVICE = "TAVKit_Android";
    private static final String TAG = "CompositingReportSessio";
    private static IReporter reporter;
    private final FilterChainReporter filterChainReporter;
    private float renderHeight;
    private float renderWidth;
    private long beginTimeMs = 0;
    private int successCount = 0;
    private int failureCount = 0;
    private long totalCostUs = 0;

    public static class FilterChainReporter implements FilterChainReportSession.IReporter {
        private Map<String, Long> values;

        private FilterChainReporter() {
            this.values = new HashMap();
        }

        @Override // com.tencent.tavkit.report.FilterChainReportSession.IReporter
        public void onCommit(Map<String, Long> map) {
            map.putAll(map);
        }
    }

    public interface IReporter {
        void onCommit(Map<String, Long> map, Map<String, Long> map2);
    }

    public CompositingReportSession(float f16, float f17) {
        this.renderWidth = f16;
        this.renderHeight = f17;
        FilterChainReporter filterChainReporter = new FilterChainReporter();
        this.filterChainReporter = filterChainReporter;
        FilterChainReportSession.setReporter(filterChainReporter);
    }

    private void commit() {
    }

    private void reset() {
        this.beginTimeMs = 0L;
        this.totalCostUs = 0L;
        this.successCount = 0;
    }

    public static synchronized void setReporter(IReporter iReporter) {
        reporter = iReporter;
    }

    public final void flush() {
        if (this.beginTimeMs == 0) {
            return;
        }
        if (this.successCount >= 10) {
            commit();
        }
        reset();
    }

    public void tickFailed() {
        this.failureCount++;
    }

    public final void tickSuccess(long j16) {
        if (this.beginTimeMs == 0) {
            this.beginTimeMs = System.currentTimeMillis() - ((j16 / 1000) / 1000);
        }
        this.successCount++;
        this.totalCostUs += j16 / 1000;
    }
}
