package com.tencent.liteav.base.datareport;

import com.tencent.liteav.base.annotations.JNINamespace;

@JNINamespace("liteav")
/* loaded from: classes8.dex */
public class Event4XReporter {
    private static final int INVALID_INSTANCE = 0;
    public static final int REPORT_EVENT = 1;
    public static final int REPORT_STATUS = 2;
    private static final String TAG = "Event4XReporter";
    private long mNativeEvent4XReporterAndroid;

    public Event4XReporter(int i16, int i17, String str, boolean z16, int i18) {
        this.mNativeEvent4XReporterAndroid = 0L;
        this.mNativeEvent4XReporterAndroid = nativeCreate(i16, i17, str, z16, i18);
    }

    private static native long nativeCreate(int i16, int i17, String str, boolean z16, int i18);

    private static native void nativeDestroy(long j16);

    private static native int nativeGetColdDownTime(long j16);

    private static native void nativeSendReport(long j16);

    private static native void nativeSetCommonIntValue(long j16, String str, long j17);

    private static native void nativeSetCommonStringValue(long j16, String str, String str2);

    private static native void nativeSetEventIntValue(long j16, String str, long j17);

    private static native void nativeSetEventStringValue(long j16, String str, String str2);

    public synchronized void destroy() {
        long j16 = this.mNativeEvent4XReporterAndroid;
        if (j16 == 0) {
            return;
        }
        nativeDestroy(j16);
        this.mNativeEvent4XReporterAndroid = 0L;
    }

    public void finalize() throws Throwable {
        super.finalize();
        destroy();
    }

    public int getColdDownTime() {
        long j16 = this.mNativeEvent4XReporterAndroid;
        if (j16 == 0) {
            return 10000;
        }
        return nativeGetColdDownTime(j16);
    }

    public synchronized void reportDau(int i16, int i17, String str) {
        long j16 = this.mNativeEvent4XReporterAndroid;
        if (j16 == 0) {
            return;
        }
        nativeSetEventStringValue(j16, "event_id", String.valueOf(i16));
        nativeSetEventStringValue(this.mNativeEvent4XReporterAndroid, "err_code", String.valueOf(i17));
        nativeSetEventStringValue(this.mNativeEvent4XReporterAndroid, "err_info", str);
        nativeSendReport(this.mNativeEvent4XReporterAndroid);
    }

    public synchronized void sendReport() {
        long j16 = this.mNativeEvent4XReporterAndroid;
        if (j16 == 0) {
            return;
        }
        nativeSendReport(j16);
    }

    public synchronized void setCommonIntValue(String str, long j16) {
        long j17 = this.mNativeEvent4XReporterAndroid;
        if (j17 != 0 && str != null) {
            nativeSetCommonIntValue(j17, str, j16);
        }
    }

    public synchronized void setCommonStringValue(String str, String str2) {
        long j16 = this.mNativeEvent4XReporterAndroid;
        if (j16 != 0 && str != null && str2 != null) {
            nativeSetCommonStringValue(j16, str, str2);
        }
    }

    public synchronized void setEventIntValue(String str, long j16) {
        long j17 = this.mNativeEvent4XReporterAndroid;
        if (j17 != 0 && str != null) {
            nativeSetEventIntValue(j17, str, j16);
        }
    }

    public synchronized void setEventStringValue(String str, String str2) {
        long j16 = this.mNativeEvent4XReporterAndroid;
        if (j16 != 0 && str != null && str2 != null) {
            nativeSetEventStringValue(j16, str, str2);
        }
    }
}
