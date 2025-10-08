package org.webrtc;

import org.webrtc.Logging;

/* loaded from: classes6.dex */
public class CallSessionFileRotatingLogSink {
    private long nativeSink;

    public CallSessionFileRotatingLogSink(String str, int i16, Logging.Severity severity) {
        if (str == null) {
            throw new IllegalArgumentException("dirPath may not be null.");
        }
        this.nativeSink = nativeAddSink(str, i16, severity.ordinal());
    }

    public static byte[] getLogData(String str) {
        if (str != null) {
            return nativeGetLogData(str);
        }
        throw new IllegalArgumentException("dirPath may not be null.");
    }

    private static native long nativeAddSink(String str, int i16, int i17);

    private static native void nativeDeleteSink(long j16);

    private static native byte[] nativeGetLogData(String str);

    public void dispose() {
        long j16 = this.nativeSink;
        if (j16 != 0) {
            nativeDeleteSink(j16);
            this.nativeSink = 0L;
        }
    }
}
