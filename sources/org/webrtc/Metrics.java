package org.webrtc;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class Metrics {
    private static final String TAG = "Metrics";
    public final Map<String, HistogramInfo> map = new HashMap();

    public static class HistogramInfo {
        public final int bucketCount;
        public final int max;
        public final int min;
        public final Map<Integer, Integer> samples = new HashMap();

        public HistogramInfo(int i16, int i17, int i18) {
            this.min = i16;
            this.max = i17;
            this.bucketCount = i18;
        }

        public void addSample(int i16, int i17) {
            this.samples.put(Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }

    private void add(String str, HistogramInfo histogramInfo) {
        this.map.put(str, histogramInfo);
    }

    public static void enable() {
        nativeEnable();
    }

    public static Metrics getAndReset() {
        return nativeGetAndReset();
    }

    private static native void nativeEnable();

    private static native Metrics nativeGetAndReset();
}
