package com.tencent.qqmusic.mediaplayer.util;

import com.tencent.qqmusic.mediaplayer.ILog;

/* loaded from: classes11.dex */
public class Logger {
    private static ILog mILog = new ILog() { // from class: com.tencent.qqmusic.mediaplayer.util.Logger.1
        @Override // com.tencent.qqmusic.mediaplayer.ILog
        public void d(String str, String str2) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.ILog
        public void e(String str, String str2) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.ILog
        public void i(String str, String str2) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.ILog
        public void w(String str, String str2) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.ILog
        public void e(String str, String str2, Throwable th6) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.ILog
        public void i(String str, String str2, Throwable th6) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.ILog
        public void e(String str, Throwable th6) {
        }

        @Override // com.tencent.qqmusic.mediaplayer.ILog
        public void e(String str, String str2, Object... objArr) {
            String.format(str2, objArr);
        }
    };

    public static void d(String str, String str2) {
        ILog iLog = mILog;
        if (iLog != null) {
            iLog.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        ILog iLog = mILog;
        if (iLog != null) {
            iLog.e(str, str2);
        }
    }

    public static void i(String str, String str2) {
        ILog iLog = mILog;
        if (iLog != null) {
            iLog.i(str, str2);
        }
    }

    public static void setLog(ILog iLog) {
        mILog = iLog;
    }

    public static void w(String str, String str2) {
        ILog iLog = mILog;
        if (iLog != null) {
            iLog.w(str, str2);
        }
    }

    public static void e(String str, Throwable th6) {
        ILog iLog = mILog;
        if (iLog != null) {
            iLog.e(str, th6);
        }
    }

    public static void i(String str, String str2, Throwable th6) {
        ILog iLog = mILog;
        if (iLog != null) {
            iLog.i(str, str2, th6);
        }
    }

    public static void e(String str, String str2, Throwable th6) {
        ILog iLog = mILog;
        if (iLog != null) {
            iLog.e(str, str2, th6);
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        ILog iLog = mILog;
        if (iLog != null) {
            iLog.e(str, str2, objArr);
        }
    }
}
