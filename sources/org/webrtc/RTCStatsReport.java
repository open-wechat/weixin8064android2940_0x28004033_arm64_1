package org.webrtc;

import java.util.Map;

/* loaded from: classes3.dex */
public class RTCStatsReport {
    private final Map<String, RTCStats> stats;
    private final long timestampUs;

    public RTCStatsReport(long j16, Map<String, RTCStats> map) {
        this.timestampUs = j16;
        this.stats = map;
    }

    private static RTCStatsReport create(long j16, Map map) {
        return new RTCStatsReport(j16, map);
    }

    public Map<String, RTCStats> getStatsMap() {
        return this.stats;
    }

    public double getTimestampUs() {
        return this.timestampUs;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("{ timestampUs: ");
        sb6.append(this.timestampUs);
        sb6.append(", stats: [\n");
        boolean z16 = true;
        for (RTCStats rTCStats : this.stats.values()) {
            if (!z16) {
                sb6.append(",\n");
            }
            sb6.append(rTCStats);
            z16 = false;
        }
        sb6.append(" ] }");
        return sb6.toString();
    }
}
