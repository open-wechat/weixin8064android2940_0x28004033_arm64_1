package com.tencent.liteav.base.util;

import com.tencent.liteav.base.annotations.JNINamespace;

@JNINamespace("liteav")
/* loaded from: classes14.dex */
public class CommonUtil {
    private static long mNativeNtpTimeManagerDelegate;
    private static a sCallback;

    public interface a {
        void a(int i16, String str);
    }

    static {
        q.a();
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String getFileExtension(String str) {
        int iLastIndexOf;
        if (str == null || str.length() <= 0 || (iLastIndexOf = str.lastIndexOf(46)) < 0 || iLastIndexOf >= str.length() - 1) {
            return null;
        }
        return str.substring(iLastIndexOf + 1);
    }

    public static long getNetworkTimestamp() {
        if (nativeNtpTimeManagerDelegateHasBeenCreated()) {
            return nativeGetNetworkTimestamp(mNativeNtpTimeManagerDelegate);
        }
        return 0L;
    }

    public static String getSDKVersionStr() {
        return nativeGetSDKVersion();
    }

    private static native long nativeCreate();

    private static native long nativeGetNetworkTimestamp(long j16);

    public static native String nativeGetSDKVersion();

    private static boolean nativeNtpTimeManagerDelegateHasBeenCreated() {
        return sCallback != null;
    }

    private static native int nativeSetGlobalEnv(String str);

    private static native boolean nativeSetSocks5Proxy(String str, int i16, String str2, String str3, boolean z16, boolean z17, boolean z18);

    private static native int nativeUpdateNetworkTime(long j16);

    public static void onUpdateNetworkTime(int i16, String str) {
        a aVar = sCallback;
        if (aVar != null) {
            aVar.a(i16, str);
        }
    }

    public static int setGlobalEnv(String str) {
        return nativeSetGlobalEnv(str);
    }

    public static boolean setSocks5Proxy(String str, int i16, String str2, String str3, boolean z16, boolean z17, boolean z18) {
        return nativeSetSocks5Proxy(str, i16, str2, str3, z16, z17, z18);
    }

    public static void setUpdateNetworkTimeCallback(a aVar) {
        if (nativeNtpTimeManagerDelegateHasBeenCreated()) {
            return;
        }
        mNativeNtpTimeManagerDelegate = nativeCreate();
        sCallback = aVar;
    }

    public static int updateNetworkTime() {
        if (nativeNtpTimeManagerDelegateHasBeenCreated()) {
            return nativeUpdateNetworkTime(mNativeNtpTimeManagerDelegate);
        }
        return -1;
    }
}
