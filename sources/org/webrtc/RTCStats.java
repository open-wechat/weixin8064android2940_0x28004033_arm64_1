package org.webrtc;

import java.util.Map;

/* loaded from: classes3.dex */
public class RTCStats {

    /* renamed from: id, reason: collision with root package name */
    private final String f321718id;
    private final Map<String, Object> members;
    private final long timestampUs;
    private final String type;

    public RTCStats(long j16, String str, String str2, Map<String, Object> map) {
        this.timestampUs = j16;
        this.type = str;
        this.f321718id = str2;
        this.members = map;
    }

    private static void appendValue(StringBuilder sb6, Object obj) {
        if (!(obj instanceof Object[])) {
            if (!(obj instanceof String)) {
                sb6.append(obj);
                return;
            }
            sb6.append('\"');
            sb6.append(obj);
            sb6.append('\"');
            return;
        }
        Object[] objArr = (Object[]) obj;
        sb6.append('[');
        for (int i16 = 0; i16 < objArr.length; i16++) {
            if (i16 != 0) {
                sb6.append(", ");
            }
            appendValue(sb6, objArr[i16]);
        }
        sb6.append(']');
    }

    public static RTCStats create(long j16, String str, String str2, Map map) {
        return new RTCStats(j16, str, str2, map);
    }

    public String getId() {
        return this.f321718id;
    }

    public Map<String, Object> getMembers() {
        return this.members;
    }

    public double getTimestampUs() {
        return this.timestampUs;
    }

    public String getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("{ timestampUs: ");
        sb6.append(this.timestampUs);
        sb6.append(", type: ");
        sb6.append(this.type);
        sb6.append(", id: ");
        sb6.append(this.f321718id);
        for (Map.Entry<String, Object> entry : this.members.entrySet()) {
            sb6.append(", ");
            sb6.append(entry.getKey());
            sb6.append(": ");
            appendValue(sb6, entry.getValue());
        }
        sb6.append(" }");
        return sb6.toString();
    }
}
