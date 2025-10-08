package com.tencent.matrix.xlog;

/* loaded from: classes11.dex */
public class XLogNative {
    public static void a(String str) {
        setXLoggerNative(str);
    }

    private static native void setXLoggerNative(String str);
}
