package com.tencent.thumbplayer.core.common;

import com.tencent.mapsdk.internal.rv;

/* loaded from: classes11.dex */
public class TPNativeLog {
    public static final int LEVEL_DEBUG = 1;
    public static final int LEVEL_ERROR = 4;
    public static final int LEVEL_INFO = 2;
    public static final int LEVEL_VERBOSE = 0;
    public static final int LEVEL_WARN = 3;
    private static final String TAG = "PlayerCore";
    private static ITPNativeLogCallback mLogCallback;

    private static void onPrintLog(int i16, byte[] bArr, int i17, byte[] bArr2, int i18) {
        try {
            int i19 = 0;
            String str = new String(bArr, 0, i17, rv.f32703b);
            String str2 = new String(bArr2, 0, i18, rv.f32703b);
            if (i16 == 0) {
                i19 = 4;
            } else if (i16 == 1) {
                i19 = 3;
            } else if (i16 == 2) {
                i19 = 2;
            } else if (i16 == 3) {
                i19 = 1;
            }
            printLog(i19, str, str2);
        } catch (Exception e16) {
            printLog(4, e16.getMessage());
        }
    }

    public static void printLog(int i16, String str) {
        printLog(i16, TAG, str);
    }

    public static void printLogDefault(int i16, String str, String str2) {
    }

    public static void setLogCallback(ITPNativeLogCallback iTPNativeLogCallback) {
        mLogCallback = iTPNativeLogCallback;
    }

    public static void printLog(int i16, String str, String str2) {
        ITPNativeLogCallback iTPNativeLogCallback = mLogCallback;
        if (iTPNativeLogCallback != null) {
            iTPNativeLogCallback.onPrintLog(i16, str, str2);
        } else {
            printLogDefault(i16, str, str2);
        }
    }
}
