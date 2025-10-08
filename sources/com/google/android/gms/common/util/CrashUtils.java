package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Debug;
import android.os.DropBoxManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public final class CrashUtils {
    private static boolean zzzf;
    private static boolean zzzg;
    private static final String[] zzzc = {"android.", "com.android.", "dalvik.", "java.", "javax."};
    private static DropBoxManager zzzd = null;
    private static boolean zzze = false;
    private static int zzzh = -1;
    private static int zzzi = 0;
    private static int zzzj = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorDialogData {
        public static final int AVG_CRASH_FREQ = 2;
        public static final int BINDER_CRASH = 268435456;
        public static final int DYNAMITE_CRASH = 536870912;
        public static final int FORCED_SHUSHED_BY_WRAPPER = 4;
        public static final int NONE = 0;
        public static final int POPUP_FREQ = 1;
        public static final int SUPPRESSED = 1073741824;
    }

    public static boolean addDynamiteErrorToDropBox(Context context, Throwable th6) {
        return addErrorToDropBoxInternal(context, th6, 536870912);
    }

    @Deprecated
    public static boolean addErrorToDropBox(Context context, Throwable th6) {
        return addDynamiteErrorToDropBox(context, th6);
    }

    public static boolean addErrorToDropBoxInternal(Context context, String str, String str2, int i16) {
        return zza(context, str, str2, i16, null);
    }

    private static boolean isPackageSide() {
        if (zzze) {
            return zzzf;
        }
        return false;
    }

    public static boolean isSystemClassPrefixInternal(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : zzzc) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static synchronized void setTestVariables(DropBoxManager dropBoxManager, boolean z16, boolean z17, int i16) {
        zzze = true;
        zzzd = dropBoxManager;
        zzzg = z16;
        zzzf = z17;
        zzzh = i16;
        zzzi = 0;
        zzzj = 0;
    }

    private static synchronized String zza(Context context, String str, String str2, int i16) {
        StringBuilder sb6;
        int i17;
        sb6 = new StringBuilder(1024);
        sb6.append("Process: ");
        sb6.append(Strings.nullToEmpty(str2));
        sb6.append("\n");
        sb6.append("Package: com.google.android.gms");
        String strConcat = "12.4.51 (020308-{{cl}})";
        int i18 = 12451009;
        if (zzdb()) {
            try {
                PackageInfo packageInfo = Wrappers.packageManager(context).getPackageInfo(context.getPackageName(), 0);
                i18 = packageInfo.versionCode;
                String str3 = packageInfo.versionName;
                if (str3 != null) {
                    strConcat = str3;
                }
            } catch (Exception unused) {
            }
        }
        sb6.append(" v");
        sb6.append(i18);
        if (!TextUtils.isEmpty(strConcat)) {
            if (strConcat.contains("(") && !strConcat.contains(")")) {
                if (strConcat.endsWith("-")) {
                    strConcat = strConcat.concat("111111111");
                }
                strConcat = String.valueOf(strConcat).concat(")");
            }
            sb6.append(" (");
            sb6.append(strConcat);
            sb6.append(")");
        }
        sb6.append("\n");
        sb6.append("Build: ");
        sb6.append(Build.FINGERPRINT);
        sb6.append("\n");
        if (Debug.isDebuggerConnected()) {
            sb6.append("Debugger: Connected\n");
        }
        if (i16 != 0) {
            sb6.append("DD-EDD: ");
            sb6.append(i16);
            sb6.append("\n");
        }
        sb6.append("\n");
        if (!TextUtils.isEmpty(str)) {
            sb6.append(str);
        }
        if (zzdb()) {
            i17 = zzzh;
            if (i17 < 0) {
                i17 = Settings.Secure.getInt(context.getContentResolver(), "logcat_for_system_app_crash", 0);
            }
        } else {
            i17 = 0;
        }
        if (i17 > 0) {
            sb6.append("\n");
            InputStreamReader inputStreamReader = null;
            try {
                try {
                    try {
                        Process processStart = new ProcessBuilder("/system/bin/logcat", "-v", "time", "-b", "events", "-b", "system", "-b", FlattProperty.PROC_MM, "-b", AppMeasurement.CRASH_ORIGIN, "-t", String.valueOf(i17)).redirectErrorStream(true).start();
                        try {
                            processStart.getOutputStream().close();
                        } catch (IOException unused2) {
                        }
                        try {
                            processStart.getErrorStream().close();
                        } catch (IOException unused3) {
                        }
                        InputStreamReader inputStreamReader2 = new InputStreamReader(processStart.getInputStream());
                        try {
                            char[] cArr = new char[8192];
                            while (true) {
                                int i19 = inputStreamReader2.read(cArr);
                                if (i19 <= 0) {
                                    break;
                                }
                                sb6.append(cArr, 0, i19);
                            }
                            inputStreamReader2.close();
                        } catch (IOException unused4) {
                            inputStreamReader = inputStreamReader2;
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            return sb6.toString();
                        } catch (Throwable th6) {
                            th = th6;
                            inputStreamReader = inputStreamReader2;
                            if (inputStreamReader != null) {
                                try {
                                    inputStreamReader.close();
                                } catch (IOException unused5) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (IOException unused6) {
                }
            } catch (IOException unused7) {
            }
        }
        return sb6.toString();
    }

    private static boolean zzdb() {
        if (zzze) {
            return zzzg;
        }
        return false;
    }

    public static boolean addErrorToDropBoxInternal(Context context, Throwable th6, int i16) throws Exception {
        boolean zZzdb;
        try {
            Preconditions.checkNotNull(context);
            Preconditions.checkNotNull(th6);
            if (!isPackageSide()) {
                return false;
            }
            if (zzdb() || (th6 = zza(th6)) != null) {
                return zza(context, Log.getStackTraceString(th6), ProcessUtils.getMyProcessName(), i16, th6);
            }
            return false;
        } catch (Exception e16) {
            try {
                zZzdb = zzdb();
            } catch (Exception unused) {
                zZzdb = false;
            }
            if (zZzdb) {
                throw e16;
            }
            return false;
        }
    }

    private static synchronized Throwable zza(Throwable th6) {
        Throwable th7;
        boolean z16;
        LinkedList linkedList = new LinkedList();
        while (th6 != null) {
            linkedList.push(th6);
            th6 = th6.getCause();
        }
        th7 = null;
        z16 = false;
        while (!linkedList.isEmpty()) {
            Throwable th8 = (Throwable) linkedList.pop();
            StackTraceElement[] stackTrace = th8.getStackTrace();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new StackTraceElement(th8.getClass().getName(), "<filtered>", "<filtered>", 1));
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                String fileName = stackTraceElement.getFileName();
                boolean z17 = !TextUtils.isEmpty(fileName) && fileName.startsWith(":com.google.android.gms");
                z16 |= z17;
                if (!z17 && !isSystemClassPrefixInternal(className)) {
                    stackTraceElement = new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1);
                }
                arrayList.add(stackTraceElement);
            }
            th7 = th7 == null ? new Throwable("<filtered>") : new Throwable("<filtered>", th7);
            th7.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
        }
        if (z16) {
            return th7;
        }
        return null;
    }

    private static synchronized boolean zza(Context context, String str, String str2, int i16, Throwable th6) {
        Preconditions.checkNotNull(context);
        if (isPackageSide() && !Strings.isEmptyOrWhitespace(str)) {
            int iHashCode = str.hashCode();
            int iHashCode2 = th6 == null ? zzzj : th6.hashCode();
            if (zzzi == iHashCode && zzzj == iHashCode2) {
                return false;
            }
            zzzi = iHashCode;
            zzzj = iHashCode2;
            DropBoxManager dropBoxManager = zzzd;
            if (dropBoxManager == null) {
                dropBoxManager = (DropBoxManager) context.getSystemService("dropbox");
            }
            if (dropBoxManager != null && dropBoxManager.isTagEnabled("system_app_crash")) {
                dropBoxManager.addText("system_app_crash", zza(context, str, str2, i16));
                return true;
            }
            return false;
        }
        return false;
    }
}
