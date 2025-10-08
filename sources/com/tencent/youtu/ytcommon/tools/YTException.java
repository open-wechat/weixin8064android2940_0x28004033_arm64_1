package com.tencent.youtu.ytcommon.tools;

/* loaded from: classes13.dex */
public class YTException {
    public static void report(Exception exc) {
        exc.getClass();
        YTLogger.e("YTException", "[YTException.report] ");
    }

    public static void report(Exception exc, String str, String str2) {
        exc.getClass();
        YTLogger.w("YTException" + str, str2);
    }
}
