package com.tencent.qqmusic.mediaplayer.util;

/* loaded from: classes11.dex */
public class Util4Phone {
    private static final String TAG = "Util4Phone";

    public static boolean isSupportARMv7() {
        try {
            return Util4NativeCommon.isSupportARMv7();
        } catch (Throwable th6) {
            Logger.e(TAG, "isSupportARMv7", th6);
            return true;
        }
    }

    public static boolean isSupportNeon() {
        try {
            return Util4NativeCommon.isSupportNeon();
        } catch (Throwable th6) {
            Logger.e(TAG, "isSupportNeon", th6);
            return false;
        }
    }
}
