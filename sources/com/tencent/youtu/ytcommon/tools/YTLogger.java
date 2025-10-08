package com.tencent.youtu.ytcommon.tools;

/* loaded from: classes13.dex */
public class YTLogger {
    private static IFaceLiveLogger iFaceLiveLogger;
    private static boolean sEnableLog;
    private static boolean sEnableNativeLog;

    public interface IFaceLiveLogger {
        void d(String str, String str2);

        void e(String str, String str2);

        void i(String str, String str2);

        void v(String str, String str2);

        void w(String str, String str2);
    }

    public static void d(String str, String str2) {
        IFaceLiveLogger iFaceLiveLogger2;
        if (sEnableLog && (iFaceLiveLogger2 = iFaceLiveLogger) != null) {
            iFaceLiveLogger2.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        IFaceLiveLogger iFaceLiveLogger2 = iFaceLiveLogger;
        if (iFaceLiveLogger2 != null) {
            iFaceLiveLogger2.e(str, str2);
        }
    }

    public static void i(String str, String str2) {
        IFaceLiveLogger iFaceLiveLogger2;
        if (sEnableLog && (iFaceLiveLogger2 = iFaceLiveLogger) != null) {
            iFaceLiveLogger2.i(str, str2);
        }
    }

    public static boolean isEnableLog() {
        return sEnableLog;
    }

    public static boolean isEnableNativeLog() {
        return sEnableNativeLog;
    }

    public static void setIsEnabledLog(boolean z16) {
        sEnableLog = z16;
    }

    public static void setIsEnabledNativeLog(boolean z16) {
        sEnableNativeLog = z16;
    }

    public static void setLog(IFaceLiveLogger iFaceLiveLogger2) {
        iFaceLiveLogger = iFaceLiveLogger2;
    }

    public static void v(String str, String str2) {
        IFaceLiveLogger iFaceLiveLogger2;
        if (sEnableLog && (iFaceLiveLogger2 = iFaceLiveLogger) != null) {
            iFaceLiveLogger2.v(str, str2);
        }
    }

    public static void w(String str, String str2) {
        IFaceLiveLogger iFaceLiveLogger2;
        if (sEnableLog && (iFaceLiveLogger2 = iFaceLiveLogger) != null) {
            iFaceLiveLogger2.w(str, str2);
        }
    }
}
