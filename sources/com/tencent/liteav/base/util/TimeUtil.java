package com.tencent.liteav.base.util;

/* loaded from: classes14.dex */
public class TimeUtil {
    public static long a() {
        return nativeGetTimestamp();
    }

    private static native long nativeGetTimestamp();
}
