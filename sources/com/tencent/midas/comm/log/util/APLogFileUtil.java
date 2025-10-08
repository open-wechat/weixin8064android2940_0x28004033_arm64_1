package com.tencent.midas.comm.log.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.tencent.midas.data.APPluginDataInterface;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes11.dex */
public class APLogFileUtil {
    private static final String DEBUG_CONF = "MidasLogDebug.ini";
    private static final int DEFAULT_MAX_LOG_FILE_NUM = 2;
    private static final int DEFAULT_MAX_LOG_FILE_SIZE_MB = 1;
    private static final int DEFAULT_MAX_LOG_KEEP_DAYS = 15;
    public static final String SEPARATOR_LINE = "\r\n";
    public static final String SEPARATOR_LOG = " | ";
    private static int maxDirSizeMB = (15 * 2) * 1;
    public static int maxLogFileNum = 2;
    public static int maxLogFileSizeMB = 1;
    public static int maxLogKeepDays = 15;
    public static int minSDCardSpace = 20;

    public static void deleteFileUpMaxInDir(String str, long j16, long j17, int i16) {
        try {
            File file = new File(str);
            if (file.exists() && !file.isFile()) {
                double d16 = j17;
                boolean z16 = getFileOrFilesSize(str) >= d16;
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    for (File file2 : fileArrListFiles) {
                        long jLastModified = file2.lastModified();
                        if (!file2.getName().equals("MidasLog.mmap") && file2.isFile() && (z16 || jCurrentTimeMillis - jLastModified > i16 * 24 * 3600 * 1000 || (getFileSize(file2) / 1024) / 1024 >= j16)) {
                            file2.delete();
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void deleteOldFileToday(String str) {
        deleteOldFileToday(str, maxLogFileNum);
    }

    private static int getConfValue(SharedPreferences sharedPreferences, String str, int i16) {
        String string = sharedPreferences.getString(str, null);
        if (TextUtils.isEmpty(string)) {
            return i16;
        }
        try {
            String.format(Locale.CHINA, "Read log conf[%s]: %s", str, string);
            int i17 = Integer.parseInt(string);
            return i17 > 0 ? i17 : i16;
        } catch (Throwable th6) {
            String.format(Locale.CHINA, "Read log conf[%s] error: %s", str, th6.getMessage());
            return i16;
        }
    }

    public static double getFileOrFilesSize(String str) {
        long fileSizes;
        File file = new File(str);
        try {
            fileSizes = file.isDirectory() ? getFileSizes(file) : getFileSize(file);
        } catch (Throwable unused) {
            fileSizes = 0;
        }
        return (fileSizes / 1024) / 1024;
    }

    private static long getFileSize(File file) {
        long jAvailable = 0;
        try {
            if (file.exists()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                jAvailable = fileInputStream.available();
                fileInputStream.close();
            } else {
                file.createNewFile();
            }
        } catch (Throwable unused) {
        }
        return jAvailable;
    }

    private static long getFileSizes(File file) {
        File[] fileArrListFiles = file.listFiles();
        long fileSizes = 0;
        for (int i16 = 0; i16 < fileArrListFiles.length; i16++) {
            fileSizes += fileArrListFiles[i16].isDirectory() ? getFileSizes(fileArrListFiles[i16]) : getFileSize(fileArrListFiles[i16]);
        }
        return fileSizes;
    }

    public static String getLastLogFileName(String str) {
        ArrayList<File> logFiles = getLogFiles(str, getToday());
        return logFiles.size() > 0 ? logFiles.get(logFiles.size() - 1).getName() : "";
    }

    public static ArrayList<File> getLogFiles(String str, final String str2) {
        File file = new File(str);
        if (!file.isDirectory()) {
            return new ArrayList<>();
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.tencent.midas.comm.log.util.APLogFileUtil.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str3) {
                return str3.startsWith(str2);
            }
        });
        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.tencent.midas.comm.log.util.APLogFileUtil.2
            private int extractNumber(String str3) {
                try {
                    return Integer.parseInt(str3.substring(str3.indexOf(95) + 1, str3.lastIndexOf(46)));
                } catch (Throwable unused) {
                    return 0;
                }
            }

            @Override // java.util.Comparator
            public int compare(File file2, File file3) {
                return extractNumber(file2.getName()) - extractNumber(file3.getName());
            }
        });
        return new ArrayList<>(Arrays.asList(fileArrListFiles));
    }

    public static double getSDCardSpace() {
        long availableBlocks;
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            availableBlocks = ((statFs.getAvailableBlocks() * statFs.getBlockSize()) / 1024) / 1024;
        } catch (Throwable th6) {
            th6.toString();
            availableBlocks = 0;
        }
        return availableBlocks;
    }

    public static String getToday() {
        return new SimpleDateFormat("yyyyMMdd", Locale.CHINA).format(new Date(System.currentTimeMillis()));
    }

    public static boolean initLogDir(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return file.mkdirs();
            }
            deleteFileUpMaxInDir(str, maxLogFileSizeMB, maxDirSizeMB, maxLogKeepDays);
            deleteOldFileToday(str, maxLogFileNum);
            return true;
        } catch (Throwable th6) {
            th6.toString();
            return false;
        }
    }

    public static boolean isDebugMode(String str) {
        return new File(str + DEBUG_CONF).exists();
    }

    public static void readLogKeepConf(Context context) {
        int i16 = maxLogFileSizeMB;
        if (i16 <= 0) {
            i16 = 1;
        }
        maxLogFileSizeMB = i16;
        int i17 = maxLogFileNum;
        if (i17 <= 0) {
            i17 = 2;
        }
        maxLogFileNum = i17;
        int i18 = maxLogKeepDays;
        if (i18 <= 0) {
            i18 = 15;
        }
        maxLogKeepDays = i18;
        maxDirSizeMB = i16 * i17 * i18;
        String.format(Locale.CHINA, "current config: max log size: %d MB, max log num: %d, max keep %d DAYS", Integer.valueOf(maxLogFileSizeMB), Integer.valueOf(maxLogFileNum), Integer.valueOf(maxLogKeepDays));
        SharedPreferences sharedPreferences = context.getSharedPreferences(APPluginDataInterface.SHARE_PREFERENCE_NAME, 4);
        maxLogFileSizeMB = getConfValue(sharedPreferences, "size", maxLogFileSizeMB);
        maxLogFileNum = getConfValue(sharedPreferences, "num", maxLogFileNum);
        int confValue = getConfValue(sharedPreferences, "log_keep_time", maxLogKeepDays);
        maxLogKeepDays = confValue;
        maxDirSizeMB = maxLogFileSizeMB * maxLogFileNum * confValue;
        String.format(Locale.CHINA, "final config: max log size: %d MB, max log num: %d, max keep %d DAYS", Integer.valueOf(maxLogFileSizeMB), Integer.valueOf(maxLogFileNum), Integer.valueOf(maxLogKeepDays));
    }

    public static void deleteOldFileToday(String str, int i16) {
        ArrayList<File> logFiles = getLogFiles(str, getToday() + "_");
        int size = logFiles.size();
        if (size < i16 || i16 <= 0) {
            return;
        }
        for (int i17 = 0; i17 < size; i17++) {
            File file = logFiles.get(i17);
            if (file != null) {
                file.getName();
                if (i17 < size - i16) {
                    file.getName();
                    file.delete();
                }
            }
        }
    }
}
