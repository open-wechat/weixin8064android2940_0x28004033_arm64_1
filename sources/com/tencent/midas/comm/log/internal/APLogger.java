package com.tencent.midas.comm.log.internal;

import java.util.Locale;

/* loaded from: classes11.dex */
public class APLogger {
    public static final int LOG_LEVEL_DEBUG = 2;
    public static final int LOG_LEVEL_ERROR = 5;
    public static final int LOG_LEVEL_INFO = 3;
    public static final int LOG_LEVEL_SILENT = 6;
    public static final int LOG_LEVEL_VERBOSE = 1;
    public static final int LOG_LEVEL_WARN = 4;
    private APLogAppender appender = null;

    private APLogger() {
    }

    public static void log(int i16, String str, String str2) {
        int i17 = 0;
        while (i17 < str2.length()) {
            try {
                int i18 = i17 + 3600;
                if (str2.length() <= i18) {
                    str2.substring(i17);
                } else {
                    str2.substring(i17, i18);
                }
                switch (i16) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    default:
                        i17 = i18;
                }
            } catch (Throwable th6) {
                String.format(Locale.CHINA, "print log error: <%s>%s", th6.getClass().getName(), th6.getMessage());
                return;
            }
        }
    }

    public static APLogger open() {
        APLogger aPLogger = new APLogger();
        aPLogger.openAppender();
        return aPLogger;
    }

    private void openAppender() {
        this.appender = APLogAppender.open();
    }

    public void flush() {
        try {
            APLogAppender aPLogAppender = this.appender;
            if (aPLogAppender != null) {
                aPLogAppender.flushAndWrite();
            }
        } catch (Throwable th6) {
            String.format(Locale.CHINA, "flush log error: %s\n, stackTrace: %s", th6.toString(), th6.getStackTrace()[3]);
        }
    }

    public void write(String str) {
        this.appender.append(str);
    }
}
