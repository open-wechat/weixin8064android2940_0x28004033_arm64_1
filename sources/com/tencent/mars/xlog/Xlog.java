package com.tencent.mars.xlog;

import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.cso.CsoLoader;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.h8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.o2;
import com.tencent.mm.sdk.platformtools.s2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import com.tencent.mm.vfs.w6;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentLinkedDeque;
import qy1.d;
import rj.p;

/* loaded from: classes11.dex */
public class Xlog implements o2 {
    public static final int AppednerModeAsync = 0;
    public static final int AppednerModeSync = 1;
    public static final int LEVEL_ALL = 0;
    public static final int LEVEL_DEBUG = 1;
    public static final int LEVEL_ERROR = 4;
    public static final int LEVEL_FATAL = 5;
    public static final int LEVEL_INFO = 2;
    public static final int LEVEL_NONE = 6;
    public static final int LEVEL_VERBOSE = 0;
    public static final int LEVEL_WARNING = 3;
    private static final int MAX_RECENT_LOGS = 100;
    public static int MONITOR_LEVEL = 2;
    public static final int ZLIB_MODE = 0;
    public static final int ZSTD_COMPRESS_LEVEL1 = 1;
    public static final int ZSTD_COMPRESS_LEVEL2 = 2;
    public static final int ZSTD_COMPRESS_LEVEL3 = 3;
    public static final int ZSTD_COMPRESS_LEVEL4 = 4;
    public static final int ZSTD_COMPRESS_LEVEL5 = 5;
    public static final int ZSTD_COMPRESS_LEVEL6 = 6;
    public static final int ZSTD_COMPRESS_LEVEL7 = 7;
    public static final int ZSTD_COMPRESS_LEVEL8 = 8;
    public static final int ZSTD_COMPRESS_LEVEL9 = 9;
    public static final int ZSTD_MODE = 1;
    public static s2 logDecryptor = null;
    private static String mCacheDir = null;
    private static String mLogDir = null;
    private static LogMonitor monitor = null;
    private static String xlog_pubkey = "1dac3876bd566b60c7dcbffd219ca6af2d2c07f045711bf2a6d111a2b1fc27c4df31c1f568879708c5159e370ab141e6627ea028b47f8a5cf4d39ca30d501f81";
    private byte _hellAccFlag_;
    private static final ConcurrentLinkedDeque<String> recentLogs = new ConcurrentLinkedDeque<>();
    private static boolean crashXlog = false;

    /* renamed from: com.tencent.mars.xlog.Xlog$1 */
    /* loaded from: classes10.dex */
    public class AnonymousClass1 implements t6 {
        public AnonymousClass1() {
        }

        @Override // com.tencent.mm.vfs.t6
        public boolean accept(r6 r6Var) {
            if (r6Var.w()) {
                return false;
            }
            return r6Var.getName().toLowerCase().endsWith(".xlog");
        }
    }

    public static class XLogConfig {
        public String cachedir;
        public String logdir;
        public String nameprefix;
        public int level = 2;
        public int mode = 0;
        public String pubkey = "";
        public int compressmode = 0;
        public int compresslevel = 6;
        public int cachedays = 0;
    }

    /* loaded from: classes10.dex */
    public static class XLoggerInfo {
        public String filename;
        public String funcname;
        public int level;
        public int line;
        public long maintid;
        public long pid;
        public String tag;
        public long tid;
    }

    public Xlog() {
        this(false);
    }

    private static native void appenderOpen(XLogConfig xLogConfig);

    private static String decryptTag(String str) {
        String str2;
        String strSubstring;
        Exception e16;
        s2 s2Var = logDecryptor;
        if (s2Var == null) {
            return str;
        }
        s2Var.getClass();
        if (str == null || str.length() == 0) {
            return str;
        }
        int iCharAt = str.charAt(0) ^ '\udcba';
        if (iCharAt == 9030) {
            String strSubstring2 = str.substring(0, str.length());
            u2 u2Var = s2Var.f182482b;
            if (u2Var.m(strSubstring2)) {
                return (String) u2Var.get(strSubstring2);
            }
            int iIndexOf = str.indexOf(64, 1);
            int i16 = iIndexOf + 1;
            try {
                str2 = new String(p.b(Base64.decode(str.substring(i16, Integer.parseInt(str.substring(1, iIndexOf)) + i16), 0), s2Var.f182481a), rv.f32703b);
                u2Var.put(strSubstring2, str2);
            } catch (Exception e17) {
                m2.n("MicroMsg.LogDecryptor", e17, "", new Object[0]);
                return "[TD]" + strSubstring2;
            }
        } else {
            if (iCharAt != 56475) {
                return str;
            }
            h8 h8Var = s2Var.f182483c;
            h8Var.getClass();
            try {
                if (!str.startsWith("!")) {
                    return str;
                }
                u2 u2Var2 = h8Var.f182127b;
                if (u2Var2.k(str)) {
                    str2 = (String) u2Var2.get(str);
                } else {
                    strSubstring = str.substring(1);
                    try {
                        String[] strArrSplit = strSubstring.split("@");
                        if (strArrSplit.length <= 1) {
                            return strSubstring;
                        }
                        String str3 = strArrSplit[0];
                        int iIntValue = Integer.valueOf(str3).intValue();
                        String strSubstring3 = strSubstring.substring(str3.length() + 1, str3.length() + 1 + iIntValue);
                        str2 = h8Var.f182126a.a(strSubstring3) + strSubstring.substring(str3.length() + 1 + iIntValue);
                        u2Var2.put(str, str2);
                    } catch (Exception e18) {
                        e16 = e18;
                        m2.n("MicroMsg.TagDecrypter", e16, "", new Object[0]);
                        return "[td]" + strSubstring;
                    }
                }
            } catch (Exception e19) {
                strSubstring = str;
                e16 = e19;
            }
        }
        return str2;
    }

    public static native long getLogLevelFunc();

    public static native long getLogWriteFunc();

    public static String[] getRecentLogs() {
        return (String[]) recentLogs.toArray(new String[0]);
    }

    public static String levelToString(int i16) {
        switch (i16) {
            case 0:
                return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
            case 1:
                return "D";
            case 2:
                return "I";
            case 3:
                return ExifInterface.LONGITUDE_WEST;
            case 4:
                return ExifInterface.LONGITUDE_EAST;
            case 5:
                return "F";
            case 6:
                return "N";
            default:
                return "UNKNOWN(" + i16 + ")";
        }
    }

    private static void logMonitor(long j16, int i16, String str, String str2, String str3, int i17, int i18, long j17, long j18, String str4) {
        if (i16 < MONITOR_LEVEL || monitor.monitor(str, str4)) {
            logWrite2(j16, i16, str, str2, str3, i17, i18, j17, j18, str4);
            if (crashXlog) {
                String strValueOf = String.valueOf(System.currentTimeMillis());
                if (str4.length() > 1024) {
                    str4 = str4.substring(0, 1024);
                }
                ConcurrentLinkedDeque<String> concurrentLinkedDeque = recentLogs;
                Object[] objArr = new Object[7];
                objArr[0] = strValueOf;
                objArr[1] = Integer.valueOf(i18);
                objArr[2] = Long.valueOf(j17);
                objArr[3] = j17 == j18 ? "*" : "";
                objArr[4] = levelToString(i16);
                objArr[5] = str;
                objArr[6] = str4;
                concurrentLinkedDeque.offerLast(String.format("[ts%s][%d-%d%s][%s][%s]: %s", objArr));
                int size = concurrentLinkedDeque.size() - 100;
                for (int i19 = 0; i19 < size; i19++) {
                    recentLogs.pollFirst();
                }
            }
        }
    }

    public static native void logWrite(XLoggerInfo xLoggerInfo, String str);

    public static void logWrite2(int i16, String str, String str2, String str3, int i17, int i18, long j16, long j17, String str4) {
        logMonitor(0L, i16, str, str2, str3, i17, i18, j16, j17, str4);
    }

    public static native void logWrite2(long j16, int i16, String str, String str2, String str3, int i17, int i18, long j17, long j18, String str4);

    public static void open(boolean z16, int i16, int i17, String str, String str2, String str3, int i18) {
        if (z16) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("tencentxlog");
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/mars/xlog/Xlog", "open", "(ZIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            a.f(obj, "com/tencent/mars/xlog/Xlog", "open", "(ZIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        }
        o2 o2Var = m2.f182329b;
        if (o2Var != null) {
            o2Var.appenderOpen(i16, i17, str, str2, str3, i18);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public native void appenderClose();

    @Override // com.tencent.mm.sdk.platformtools.o2
    public native void appenderFlush(long j16, boolean z16);

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void appenderOpen(int i16, int i17, String str, String str2, String str3, int i18) {
        mCacheDir = str;
        mLogDir = str2;
        XLogConfig xLogConfig = new XLogConfig();
        xLogConfig.level = i16;
        xLogConfig.mode = i17;
        xLogConfig.logdir = str2;
        xLogConfig.nameprefix = str3;
        xLogConfig.compressmode = 0;
        xLogConfig.pubkey = xlog_pubkey;
        xLogConfig.cachedir = str;
        xLogConfig.cachedays = i18;
        appenderOpen(xLogConfig);
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public native int getLogLevel(long j16);

    public long getNativeLogLevelFunc() {
        return getLogLevelFunc();
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public long getNativeWriteLogFunc() {
        return getLogWriteFunc();
    }

    public native long getXlogInstance(String str);

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logD(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (monitor != null) {
            logMonitor(j16, 1, decryptTag(str), str2, str3, i16, i17, j17, j18, LogLogic.appendMemLog(str4));
        } else {
            logWrite2(j16, 1, decryptTag(str), str2, str3, i16, i17, j17, j18, str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logE(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (monitor != null) {
            logMonitor(j16, 4, decryptTag(str), str2, str3, i16, i17, j17, j18, LogLogic.appendMemLog(str4));
        } else {
            logWrite2(j16, 4, decryptTag(str), str2, str3, i16, i17, j17, j18, str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logF(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (monitor != null) {
            logMonitor(j16, 5, decryptTag(str), str2, str3, i16, i17, j17, j18, LogLogic.appendMemLog(str4));
        } else {
            logWrite2(j16, 5, decryptTag(str), str2, str3, i16, i17, j17, j18, str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logI(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (monitor != null) {
            logMonitor(j16, 2, decryptTag(str), str2, str3, i16, i17, j17, j18, LogLogic.appendMemLog(str4));
        } else {
            logWrite2(j16, 2, decryptTag(str), str2, str3, i16, i17, j17, j18, str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logV(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (monitor != null) {
            logMonitor(j16, 0, decryptTag(str), str2, str3, i16, i17, j17, j18, str4);
        } else {
            logWrite2(j16, 0, decryptTag(str), str2, str3, i16, i17, j17, j18, str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logW(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (monitor != null) {
            logMonitor(j16, 3, decryptTag(str), str2, str3, i16, i17, j17, j18, LogLogic.appendMemLog(str4));
        } else {
            logWrite2(j16, 3, decryptTag(str), str2, str3, i16, i17, j17, j18, str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void moveLogsFromCacheDirToLogDir() {
        String str = mCacheDir;
        if (str == null || mLogDir == null || str.length() == 0 || mLogDir.length() == 0) {
            return;
        }
        r6 r6Var = new r6(mCacheDir);
        if (r6Var.m()) {
            r6[] r6VarArrF = r6Var.F(new t6() { // from class: com.tencent.mars.xlog.Xlog.1
                public AnonymousClass1() {
                }

                @Override // com.tencent.mm.vfs.t6
                public boolean accept(r6 r6Var2) {
                    if (r6Var2.w()) {
                        return false;
                    }
                    return r6Var2.getName().toLowerCase().endsWith(".xlog");
                }
            });
            if (r6VarArrF.length == 0) {
                return;
            }
            for (r6 r6Var2 : r6VarArrF) {
                w6.x(r6Var2.t(), mLogDir + "/" + r6Var2.getName());
            }
        }
    }

    public native long newXlogInstance(XLogConfig xLogConfig);

    @Override // com.tencent.mm.sdk.platformtools.o2
    public long openLogInstance(int i16, int i17, String str, String str2, String str3, int i18) {
        XLogConfig xLogConfig = new XLogConfig();
        xLogConfig.level = i16;
        xLogConfig.mode = i17;
        xLogConfig.logdir = str2;
        xLogConfig.nameprefix = str3;
        xLogConfig.compressmode = 0;
        xLogConfig.pubkey = xlog_pubkey;
        xLogConfig.cachedir = str;
        xLogConfig.cachedays = i18;
        return newXlogInstance(xLogConfig);
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public native void releaseXlogInstance(String str);

    public native void setAppenderMode(long j16, int i16);

    @Override // com.tencent.mm.sdk.platformtools.o2
    public native void setConsoleLogOpen(long j16, boolean z16);

    @Override // com.tencent.mm.sdk.platformtools.o2
    public native void setMaxAliveTime(long j16, long j17);

    public native void setMaxFileSize(long j16, long j17);

    public Xlog(boolean z16) {
        if (z16) {
            return;
        }
        monitor = new LogMonitor();
        crashXlog = d.g().j("clicfg_enable_crash_json_format", "0", true, true).equals("1");
    }
}
