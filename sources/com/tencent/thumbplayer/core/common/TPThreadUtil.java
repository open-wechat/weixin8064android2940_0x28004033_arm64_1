package com.tencent.thumbplayer.core.common;

import android.os.Process;
import android.text.TextUtils;

/* loaded from: classes11.dex */
public class TPThreadUtil {
    private static final String TAG = "PlayerCore.TPThreadUtil";

    public static void setThreadName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Thread.currentThread().setName(str);
    }

    public static void setThreadPriority(int i16) throws SecurityException, IllegalArgumentException {
        if (i16 < -19 || i16 > 19) {
            TPNativeLog.printLog(4, "setThreadPriority error, priority range:[-19,20], priority:" + i16);
            return;
        }
        try {
            if (Process.getThreadPriority(0) != i16) {
                Process.setThreadPriority(i16);
            }
            TPNativeLog.printLog(2, "setThreadPriority, priority:" + i16);
        } catch (Exception e16) {
            TPNativeLog.printLog(4, TAG, e16.toString());
        }
    }
}
