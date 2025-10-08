package com.tencent.mars.xlog;

import android.os.Debug;
import android.os.Process;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;

/* loaded from: classes10.dex */
public class LogLogic {
    private static ICallBack callBack;

    public interface ICallBack {
        void hitLogRuleCallback(String str, String str2, String str3, int i16, String str4);
    }

    public static native void addLogRule(int i16, String str, String str2);

    public static String appendMemLog(String str) {
        return str;
    }

    public static String convertStreamToString(InputStream inputStream) throws Throwable {
        StringBuilder sb6 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        bufferedReader2.close();
                        return sb6.toString();
                    }
                    sb6.append(line);
                    sb6.append('\n');
                } catch (Throwable th6) {
                    th = th6;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static native int getAppenderModeFromCfg();

    public static long getDalvikHeap() {
        Runtime runtime = Runtime.getRuntime();
        return (runtime.totalMemory() - runtime.freeMemory()) / 1024;
    }

    public static native int getIPxxLogLevel();

    public static native int getLogLevelFromCfg();

    public static long getNativeHeap() {
        return Debug.getNativeHeapAllocatedSize() / 1024;
    }

    public static String getStringFromFile(String str) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th6;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(str)));
        } catch (Throwable th7) {
            bufferedInputStream = null;
            th6 = th7;
        }
        try {
            String strConvertStreamToString = convertStreamToString(bufferedInputStream);
            bufferedInputStream.close();
            return strConvertStreamToString;
        } catch (Throwable th8) {
            th6 = th8;
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
            throw th6;
        }
    }

    public static String getVmSize() {
        try {
            String[] strArrSplit = getStringFromFile(String.format("/proc/%s/status", Integer.valueOf(Process.myPid()))).trim().split("\n");
            for (String str : strArrSplit) {
                if (str.startsWith("VmSize")) {
                    return str;
                }
            }
            return strArrSplit[12];
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getVmStatus() {
        String str = String.format("/proc/%s/status", Integer.valueOf(Process.myPid()));
        StringBuilder sb6 = new StringBuilder();
        try {
            sb6.append(getStringFromFile(str).trim());
            return sb6.toString();
        } catch (Exception unused) {
            return sb6.toString();
        }
    }

    public static void hitLogRuleCallback(String str, String str2, String str3, int i16, String str4) {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return;
        }
        iCallBack.hitLogRuleCallback(str, str2, str3, i16, str4);
    }

    public static native void initIPxxLogInfo();

    public static native void removeLogRule(String str);

    public static void setCallBack(ICallBack iCallBack) {
        callBack = iCallBack;
    }

    public static native void setIPxxLogML(int i16, int i17);
}
