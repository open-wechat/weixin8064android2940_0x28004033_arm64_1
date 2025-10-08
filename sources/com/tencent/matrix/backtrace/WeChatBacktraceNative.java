package com.tencent.matrix.backtrace;

/* loaded from: classes11.dex */
public class WeChatBacktraceNative {
    public static native String[] consumeRequestedQut();

    public static native void enableLogger(boolean z16);

    public static native void immediateGeneration(boolean z16);

    public static native void notifyWarmedUp(String str, int i16);

    public static void requestQutGenerate() {
    }

    public static native void setBacktraceMode(int i16);

    public static native void setPackageName(String str);

    public static native void setQuickenAlwaysOn(boolean z16);

    public static native void setSavingPath(String str);

    public static native void setWarmedUp(boolean z16);

    public static native int[] statistic(String str);

    public static native boolean testLoadQut(String str, int i16);

    public static native boolean warmUp(String str, int i16, boolean z16);
}
