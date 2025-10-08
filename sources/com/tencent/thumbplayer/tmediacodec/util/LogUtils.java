package com.tencent.thumbplayer.tmediacodec.util;

/* loaded from: classes13.dex */
public final class LogUtils {
    private static final String GLOBAL_TAG = "TMediaCodec";
    private static final String TAG = "LogUtils";
    private static ILogProxy mLogProxy = new ILogProxy() { // from class: com.tencent.thumbplayer.tmediacodec.util.LogUtils.1
        @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
        public void d(String str, String str2) {
        }

        @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
        public void e(String str, String str2, Throwable th6) {
        }

        @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
        public void i(String str, String str2) {
        }

        @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
        public void v(String str, String str2) {
        }

        @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
        public void w(String str, String str2, Throwable th6) {
        }
    };
    private static boolean sLogEnable = true;
    private static int sLogLevel = 2;

    public static void d(String str, String str2) {
        if (isEnableLog(3)) {
            mLogProxy.d("TMediaCodec." + str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (isEnableLog(6)) {
            mLogProxy.e("TMediaCodec." + str, str2, null);
        }
    }

    public static void i(String str, String str2) {
        if (isEnableLog(4)) {
            mLogProxy.i("TMediaCodec." + str, str2);
        }
    }

    public static boolean isEnableLog(int i16) {
        return sLogEnable && i16 >= sLogLevel;
    }

    public static boolean isLogEnable() {
        return sLogEnable;
    }

    public static void setLogEnable(boolean z16) {
        sLogEnable = z16;
    }

    public static void setLogLevel(int i16) {
        sLogLevel = i16;
    }

    public static void setLogProxy(ILogProxy iLogProxy) {
        mLogProxy = iLogProxy;
    }

    public static void v(String str, String str2) {
        if (isEnableLog(2)) {
            mLogProxy.v("TMediaCodec." + str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (isEnableLog(5)) {
            mLogProxy.w("TMediaCodec." + str, str2, null);
        }
    }

    public static void e(String str, String str2, Throwable th6) {
        if (isEnableLog(6)) {
            mLogProxy.e("TMediaCodec." + str, str2, th6);
        }
    }

    public static void w(String str, String str2, Throwable th6) {
        if (isEnableLog(5)) {
            mLogProxy.w("TMediaCodec." + str, str2, th6);
        }
    }
}
