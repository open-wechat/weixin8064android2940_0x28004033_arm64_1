package com.tencent.ilink;

import com.tencent.ilink.IlinkLogManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_AbazarEPK {
    private static final AtomicLong taskId = new AtomicLong(0);
    private final ConcurrentHashMap<String, IlinkLogManager.WriteLogEvent> writeLogEventMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, IlinkLogManager.FilterLogEvent> filterLogEventMap = new ConcurrentHashMap<>();

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    private void ZIDL_FI(int i16, String str, String str2, String str3, int i17, String str4, long j16, long j17, long j18) {
        this.writeLogEventMap.size();
        for (Map.Entry<String, IlinkLogManager.WriteLogEvent> entry : this.writeLogEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event(i16, str, str2, str3, i17, str4, j16, j17, j18);
        }
    }

    private void ZIDL_GI(int i16, String str, String str2, String str3, int i17, String str4, long j16, long j17, long j18) {
        this.filterLogEventMap.size();
        for (Map.Entry<String, IlinkLogManager.FilterLogEvent> entry : this.filterLogEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event(i16, str, str2, str3, i17, str4, j16, j17, j18);
        }
    }

    public native void ZIDL_A(long j16, byte[] bArr);

    public native void ZIDL_AbazarEPC(Object obj, String str, String str2);

    public native void ZIDL_B(long j16, String str, byte[] bArr);

    public native void ZIDL_C(long j16, int i16, String str, String str2, String str3, int i17, String str4, long j17, long j18, long j19);

    public native void ZIDL_D(long j16);

    public native void ZIDL_E(long j16);

    public void subscribeFilterLogEvent(String str, IlinkLogManager.FilterLogEvent filterLogEvent) {
        this.filterLogEventMap.put(str, filterLogEvent);
    }

    public void subscribeWriteLogEvent(String str, IlinkLogManager.WriteLogEvent writeLogEvent) {
        this.writeLogEventMap.put(str, writeLogEvent);
    }

    public void unsubscribeFilterLogEvent(String str) {
        this.filterLogEventMap.remove(str);
    }

    public void unsubscribeWriteLogEvent(String str) {
        this.writeLogEventMap.remove(str);
    }
}
