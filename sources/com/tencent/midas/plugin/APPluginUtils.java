package com.tencent.midas.plugin;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.widget.Toast;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.midas.api.APMidasResponse;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.comm.APMidasRSATools;
import com.tencent.midas.control.APMidasPayHelper;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.midas.data.APPluginReportManager;
import com.tencent.midas.jsbridge.APWebJSBridgeActivity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes11.dex */
public class APPluginUtils {
    private static final int BUFFER_LENGTH = 8192;
    private static final String TAG = "PluginUtils";
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    static String installErrMsg = null;
    private static ArrayList<String> emptyResList = null;
    private static String[] fileList = null;
    private static Object copyFileObject = new Object();

    private static void callbackInMidasPluginWhenRunningInNewProcess(Context context, int i16, String str) {
        try {
            Intent intent = new Intent();
            intent.putExtra("EXTRA_CALLBACK_RESULT_CODE", i16);
            intent.putExtra("EXTRA_CALLBACK_RESULT_MSG", str);
            APPluginInterfaceManager.initPluginInterface(context, APMidasPayHelper.MIDAS_PLUGIN_NAME, APMidasPayHelper.PKG_DISTRIBUTE, APMidasPayHelper.MED_DISTRIBUTE_CALLBACK_FROM_MIDAS_PAY, new Object[]{context, intent});
        } catch (Exception e16) {
            APLog.e("PluginProxyActivity", "openPlugin error:" + e16.toString());
        }
    }

    public static void callbackInMidasPluginWithoutCaringAboutNewProcess(Context context, int i16, String str) {
        if (context == null) {
            APLog.e(TAG, "Call back in plugin without caring process fail, null context!");
            return;
        }
        APLog.d(TAG, "Call back in plugin without caring process, context ok!");
        if (APMidasPayHelper.isNewProcess(context)) {
            APLog.d(TAG, "Call back in plugin without caring process, is new process!");
            callbackInMidasPluginWhenRunningInNewProcess(context, i16, str);
            return;
        }
        APLog.d(TAG, "Call back in plugin without caring process, not new process!");
        APMidasResponse aPMidasResponse = new APMidasResponse();
        aPMidasResponse.resultCode = i16;
        aPMidasResponse.resultMsg = str;
        APMidasPayHelper.midasCallBack(aPMidasResponse);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0047 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean checkFileMD5(java.lang.String r5, java.lang.String r6) {
        /*
            r0 = 0
            r1 = 0
            boolean r2 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L38
            if (r2 != 0) goto L37
            boolean r2 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L38
            if (r2 == 0) goto Lf
            goto L37
        Lf:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L38
            r2.<init>(r5)     // Catch: java.lang.Exception -> L38
            java.lang.String r5 = "MD5"
            java.security.MessageDigest r5 = java.security.MessageDigest.getInstance(r5)     // Catch: java.lang.Exception -> L35
            r1 = 8192(0x2000, float:1.148E-41)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Exception -> L35
        L1e:
            int r3 = r2.read(r1)     // Catch: java.lang.Exception -> L35
            r4 = -1
            if (r3 == r4) goto L29
            r5.update(r1, r0, r3)     // Catch: java.lang.Exception -> L35
            goto L1e
        L29:
            r2.close()     // Catch: java.lang.Exception -> L35
            byte[] r5 = r5.digest()     // Catch: java.lang.Exception -> L35
            java.lang.String r5 = toHexString(r5)     // Catch: java.lang.Exception -> L35
            goto L3f
        L35:
            r1 = r2
            goto L38
        L37:
            return r0
        L38:
            if (r1 == 0) goto L3d
            r1.close()     // Catch: java.io.IOException -> L3d
        L3d:
            java.lang.String r5 = ""
        L3f:
            boolean r5 = r5.equalsIgnoreCase(r6)
            if (r5 == 0) goto L47
            r5 = 1
            return r5
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.plugin.APPluginUtils.checkFileMD5(java.lang.String, java.lang.String):boolean");
    }

    public static void clearDirContent(File file) {
        if (file == null || (!file.exists() || !file.isDirectory())) {
            APLog.e(TAG, "call clear dir content, but parameter error!");
            return;
        }
        APLog.d(TAG, "About to clear dir, path = " + file.getAbsolutePath());
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2 != null && file2.exists()) {
                file2.delete();
            }
        }
    }

    public static void copyDirect(Context context, File file, File file2) throws Throwable {
        File[] fileArrListFiles;
        if (file == null || file2 == null || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file3 : fileArrListFiles) {
            copyFile(file3.getAbsolutePath(), file2.getAbsolutePath(), file3.getName());
        }
    }

    public static void copyEmtpyResAPKFromAssets(Context context) {
        String[] assetFileList;
        if (isHasBSL() && (assetFileList = getAssetFileList(context)) != null) {
            for (String str : assetFileList) {
                if (str.startsWith("MidasEmptyRes") && str.endsWith(".apk")) {
                    String str2 = APPluginConfig.getPluginEmptyResPath(context).getAbsolutePath() + File.separator + str;
                    APLog.i("APPluginUtils", "copyEmtpyResAPKFromAssets meptyResPath:" + str2);
                    try {
                        InputStream inputStreamOpen = context.getAssets().open(str);
                        File file = new File(str2);
                        file.createNewFile();
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i16 = inputStreamOpen.read(bArr);
                            if (i16 <= 0) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i16);
                            }
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    public static void copyFile(String str, String str2, String str3, String str4) throws Throwable {
        FileOutputStream fileOutputStream;
        File file;
        FileInputStream fileInputStream;
        MessageDigest messageDigest;
        String hexString = "";
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                messageDigest = MessageDigest.getInstance("MD5");
                File file2 = new File(str2);
                if (!file2.exists()) {
                    file2.mkdir();
                }
                file = new File(str2 + str3);
                try {
                } catch (Exception unused) {
                    fileOutputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream = null;
                }
            } catch (Exception unused2) {
                fileOutputStream = null;
                file = null;
            } catch (Throwable th7) {
                th = th7;
                fileOutputStream = null;
                file = null;
            }
        } catch (Exception unused3) {
            fileOutputStream = null;
            file = null;
        } catch (Throwable th8) {
            th = th8;
            fileOutputStream = null;
            file = null;
        }
        if (file.exists()) {
            try {
                fileInputStream.close();
            } catch (IOException unused4) {
            }
            if ("".compareToIgnoreCase(str4) != 0) {
                file.delete();
                return;
            }
            return;
        }
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        file.createNewFile();
        fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i16 = fileInputStream.read(bArr);
                if (i16 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i16);
                messageDigest.update(bArr, 0, i16);
            }
            hexString = toHexString(messageDigest.digest());
            fileOutputStream.flush();
            try {
                fileInputStream.close();
                fileOutputStream.close();
            } catch (IOException unused5) {
            }
            if (hexString.compareToIgnoreCase(str4) == 0) {
                return;
            }
        } catch (Exception unused6) {
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused7) {
                    if (hexString.compareToIgnoreCase(str4) != 0 || file == null) {
                        return;
                    }
                    file.delete();
                }
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            if (hexString.compareToIgnoreCase(str4) != 0) {
                return;
            } else {
                return;
            }
        } catch (Throwable th9) {
            th = th9;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused8) {
                    if (hexString.compareToIgnoreCase(str4) == 0 || file == null) {
                        throw th;
                    }
                    file.delete();
                    throw th;
                }
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            if (hexString.compareToIgnoreCase(str4) == 0) {
                throw th;
            }
            throw th;
        }
        file.delete();
    }

    public static void deleteBKPlugin(Context context) {
        APLog.i("APPluginUtils", "deleteUpdatePlugin");
        deleteFiles(APPluginConfig.getPluginBackUpPath(context));
    }

    public static void deleteDex(Context context) {
        APLog.i("APPluginUtils", "deleteDex");
        deleteFiles(APPluginConfig.getOptimizedDexPath(context));
    }

    public static void deleteFiles(File file) {
        if (file == null) {
            return;
        }
        if (!file.isDirectory()) {
            file.delete();
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2 != null && file2.exists()) {
                file2.delete();
            }
        }
        file.delete();
    }

    public static void deleteLibs(Context context) {
        APLog.i("APPluginUtils", "deleteLibs");
        deleteFiles(APPluginConfig.getLibPath(context));
    }

    public static void deletePlugin(Context context) {
        APLog.i("APPluginUtils", "deletePlugin");
        deleteFiles(APPluginConfig.getPluginPath(context));
    }

    public static void deletePluginOat(Context context) {
        File[] fileArrListFiles;
        APLog.i("APPluginUtils", "delete oat Plugin");
        File pluginDexOfOat = APPluginConfig.getPluginDexOfOat(context);
        if (pluginDexOfOat == null) {
            return;
        }
        try {
            if (!pluginDexOfOat.isDirectory() || (fileArrListFiles = pluginDexOfOat.listFiles()) == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    File[] fileArrListFiles2 = file.listFiles();
                    if (fileArrListFiles2 == null) {
                        return;
                    }
                    for (File file2 : fileArrListFiles2) {
                        if (file2 != null && file2.exists()) {
                            APLog.i("APPluginUtils", "delete oat file=" + file2.getName());
                            file2.delete();
                        }
                    }
                    file.delete();
                }
            }
            pluginDexOfOat.delete();
        } catch (Throwable unused) {
        }
    }

    public static void deleteUpdatePlugin(Context context) {
        APLog.d(TAG, "Calling into deleteUpdatePlugin " + Thread.currentThread().getStackTrace()[3].toString());
        deleteFiles(APPluginConfig.getPluginUpdatePath(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0125 A[Catch: IOException -> 0x0169, PHI: r6
  0x0125: PHI (r6v9 com.tencent.midas.api.IMidasSoCallback) = (r6v7 com.tencent.midas.api.IMidasSoCallback), (r6v11 com.tencent.midas.api.IMidasSoCallback) binds: [B:188:0x0166, B:169:0x0123] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {IOException -> 0x0169, blocks: (B:168:0x011b, B:170:0x0125, B:184:0x015c, B:186:0x0161, B:187:0x0164), top: B:209:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0186 A[EDGE_INSN: B:229:0x0186->B:203:0x0186 BREAK  A[LOOP:0: B:138:0x006d->B:230:0x006d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x006d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int extractLibs(java.lang.String r14, java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.plugin.APPluginUtils.extractLibs(java.lang.String, java.lang.String):int");
    }

    private static String[] getAssetFileList(Context context) {
        try {
            if (fileList == null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                fileList = context.getAssets().list("");
                APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_GET_FILELIST_FROM_ASSETS, jCurrentTimeMillis);
            }
        } catch (IOException e16) {
            APLog.w("APPLuginUtils", "getPluginNameFromAssets e:" + e16.getMessage());
        }
        return fileList;
    }

    public static int getAssetsVersionCode(Context context) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open("MidasPay.zip");
                int zipVersionCodeWtihStream = getZipVersionCodeWtihStream(context, inputStreamOpen);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                    }
                }
                return zipVersionCodeWtihStream;
            } catch (Exception e16) {
                installErrMsg = getFullExceptionStacktrace(e16);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused2) {
                    }
                }
                APLog.i("assets \u76ee\u5f55\u4e0b\u5185\u6838\u7248\u672c\u53f7\uff1a", "versionCode:0");
                return 0;
            }
        } catch (Throwable th6) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused3) {
                }
            }
            throw th6;
        }
    }

    public static File getDataZipFile(Context context) {
        String path = APMidasPayAPI.getPath();
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        APLog.i("APPluginUtils", "getDataZipFile sPath:" + path);
        File file = new File(path);
        if (file.getName().startsWith("MidasPay") && file.getName().endsWith(".zip")) {
            return file;
        }
        return null;
    }

    public static String getExceptionInfo(Throwable th6) {
        while (th6.getCause() != null) {
            th6 = th6.getCause();
        }
        StringWriter stringWriter = new StringWriter();
        th6.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        return stringWriter.getBuffer().toString();
    }

    public static String getFullExceptionStacktrace(Throwable th6) throws Throwable {
        PrintWriter printWriter;
        StringWriter stringWriter;
        StringWriter stringWriter2 = null;
        try {
            stringWriter = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter);
            } catch (Throwable th7) {
                th = th7;
                printWriter = null;
            }
        } catch (Throwable th8) {
            th = th8;
            printWriter = null;
        }
        try {
            th6.printStackTrace(printWriter);
            String string = stringWriter.toString();
            try {
                stringWriter.close();
                printWriter.close();
            } catch (IOException unused) {
            }
            return string;
        } catch (Throwable th9) {
            th = th9;
            stringWriter2 = stringWriter;
            if (stringWriter2 != null) {
                try {
                    stringWriter2.close();
                } catch (IOException unused2) {
                    throw th;
                }
            }
            if (printWriter != null) {
                printWriter.close();
            }
            throw th;
        }
    }

    public static String getInitErrorMsg() {
        return installErrMsg;
    }

    public static File getInstallPath(Context context, String str) {
        return APPluginInstallerAndUpdater.getInstallPath(context, str);
    }

    public static String getInstallPathString(Context context, String str) {
        return APPluginInstallerAndUpdater.getInstallPathString(context, str);
    }

    public static File getLibPath(Context context) {
        return APPluginConfig.getLibPath(context);
    }

    public static String getMD5FromPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(".apk");
        int iLastIndexOf2 = str.lastIndexOf("_");
        if (iLastIndexOf == -1 || iLastIndexOf2 == -1) {
            return "";
        }
        try {
            return str.substring(iLastIndexOf2 + 1, iLastIndexOf);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x001e, code lost:
    
        r0 = r3.getCanonicalPath();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getMidasCoreVersionName(android.content.Context r6) throws java.io.IOException {
        /*
            java.io.File r0 = com.tencent.midas.plugin.APPluginConfig.getPluginPath(r6)
            java.lang.String r1 = ""
            if (r0 == 0) goto L26
            java.io.File[] r0 = r0.listFiles()
            r2 = 0
        Ld:
            int r3 = r0.length
            if (r2 >= r3) goto L26
            r3 = r0[r2]
            java.lang.String r4 = r3.getName()
            java.lang.String r5 = "MidasCore"
            boolean r4 = r4.startsWith(r5)
            if (r4 == 0) goto L23
            java.lang.String r0 = r3.getCanonicalPath()     // Catch: java.io.IOException -> L26
            goto L27
        L23:
            int r2 = r2 + 1
            goto Ld
        L26:
            r0 = r1
        L27:
            android.content.pm.PackageInfo r6 = getPackageInfo(r6, r0)
            if (r6 == 0) goto L2f
            java.lang.String r1 = r6.versionName
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.plugin.APPluginUtils.getMidasCoreVersionName(android.content.Context):java.lang.String");
    }

    public static ArrayList<String> getMidasEmptyPaht(Context context) throws IOException {
        if (emptyResList == null) {
            emptyResList = new ArrayList<>();
            File pluginEmptyResPath = APPluginConfig.getPluginEmptyResPath(context);
            if (pluginEmptyResPath != null) {
                for (File file : pluginEmptyResPath.listFiles()) {
                    if (file.getName().startsWith("MidasEmptyRes") && file.getName().endsWith(".apk")) {
                        try {
                            emptyResList.add(file.getCanonicalPath());
                        } catch (IOException unused) {
                        }
                    }
                }
            }
        }
        return emptyResList;
    }

    public static PackageInfo getPackageInfo(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        PackageInfo packageArchiveInfo = APPluginInstallerAndUpdater.sPackageInfoMap.get(str);
        if (packageArchiveInfo == null && (packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 128)) != null) {
            APPluginInstallerAndUpdater.sPackageInfoMap.put(str, packageArchiveInfo);
        }
        return packageArchiveInfo;
    }

    public static String getProcessName(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    public static int getZipVersionCodeWtihFileName(Context context, String str) throws Throwable {
        APLog.i("getAssetsVersionCodeWtihFileName", "sUnzipMidasPayFile:" + str);
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    int zipVersionCodeWtihStream = getZipVersionCodeWtihStream(context, fileInputStream2);
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return zipVersionCodeWtihStream;
                } catch (Exception e16) {
                    e = e16;
                    fileInputStream = fileInputStream2;
                    installErrMsg = getFullExceptionStacktrace(e);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    APLog.i("special data direct", "versionCode:0");
                    return 0;
                } catch (Throwable th6) {
                    th = th6;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e17) {
            e = e17;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0058, code lost:
    
        r2 = java.lang.Integer.parseInt(r1.substring(0, r1.lastIndexOf(com.tencent.tinker.loader.shareutil.ShareConstants.JAR_SUFFIX)).split("_")[2]);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int getZipVersionCodeWtihStream(android.content.Context r6, java.io.InputStream r7) throws java.lang.Throwable {
        /*
            java.lang.String r6 = ".jar"
            java.lang.String r0 = "getAssetsVersionCodeWtihFileName"
            java.lang.String r1 = "zipEntry:"
            r2 = 0
            r3 = 0
            java.util.zip.ZipInputStream r4 = new java.util.zip.ZipInputStream     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L85
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L85
            java.util.zip.ZipEntry r7 = r4.getNextEntry()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            r3.append(r7)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            com.tencent.midas.comm.APLog.i(r0, r1)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
        L21:
            if (r7 == 0) goto L79
            java.lang.String r1 = r7.getName()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            r3.<init>()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            java.lang.String r5 = "fileName:"
            r3.append(r5)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            r3.append(r1)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            com.tencent.midas.comm.APLog.i(r0, r3)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            boolean r7 = r7.isDirectory()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            if (r7 != 0) goto L74
            java.lang.String r7 = "../"
            boolean r7 = r1.contains(r7)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            if (r7 == 0) goto L4a
            goto L74
        L4a:
            java.lang.String r7 = "MidasCore"
            boolean r7 = r1.startsWith(r7)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            if (r7 == 0) goto L6f
            boolean r7 = r1.endsWith(r6)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            if (r7 == 0) goto L6f
            int r6 = r1.lastIndexOf(r6)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            java.lang.String r6 = r1.substring(r2, r6)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            java.lang.String r7 = "_"
            java.lang.String[] r6 = r6.split(r7)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            r7 = 2
            r6 = r6[r7]     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            r2 = r6
            goto L79
        L6f:
            java.util.zip.ZipEntry r7 = r4.getNextEntry()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            goto L21
        L74:
            java.util.zip.ZipEntry r7 = r4.getNextEntry()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            goto L21
        L79:
            r4.close()     // Catch: java.lang.Exception -> L91
            goto L91
        L7d:
            r6 = move-exception
            r3 = r4
            goto La6
        L80:
            r6 = move-exception
            r3 = r4
            goto L86
        L83:
            r6 = move-exception
            goto La6
        L85:
            r6 = move-exception
        L86:
            java.lang.String r6 = getFullExceptionStacktrace(r6)     // Catch: java.lang.Throwable -> L83
            com.tencent.midas.plugin.APPluginUtils.installErrMsg = r6     // Catch: java.lang.Throwable -> L83
            if (r3 == 0) goto L91
            r3.close()     // Catch: java.lang.Exception -> L91
        L91:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "versionCode:"
            r6.<init>(r7)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "special data direct"
            com.tencent.midas.comm.APLog.i(r7, r6)
            return r2
        La6:
            if (r3 == 0) goto Lab
            r3.close()     // Catch: java.lang.Exception -> Lab
        Lab:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.plugin.APPluginUtils.getZipVersionCodeWtihStream(android.content.Context, java.io.InputStream):int");
    }

    private static boolean isHasBSL() throws NoSuchMethodException, SecurityException {
        boolean z16;
        try {
            Class.forName("com.tencent.theme.SkinEngine").getMethod("getInstances", new Class[0]);
            z16 = true;
        } catch (Exception e16) {
            APLog.w("APPluginContext", " is not has com.tencent.theme.SkinEngine e:" + e16.toString());
            z16 = false;
        }
        if (z16) {
            return z16;
        }
        try {
            Class.forName("com.tencent.component.theme.SkinEngine").getMethod("getInstances", new Class[0]);
            return true;
        } catch (Exception e17) {
            APLog.w("APPluginContext", " is not has com.tencent.component.theme.SkinEngine e:" + e17.toString());
            return false;
        }
    }

    public static boolean isInNewProcess(Context context) {
        String processName = getProcessName(context);
        String packageName = context.getApplicationContext().getPackageName();
        if (TextUtils.isEmpty(processName)) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(packageName);
        sb6.append(":");
        return processName.startsWith(sb6.toString()) || !processName.equals(packageName);
    }

    public static void readSingInfo(HashMap<String, String> map, File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file.getCanonicalPath()));
            APMidasRSATools aPMidasRSATools = new APMidasRSATools();
            for (String line = bufferedReader.readLine(); line != null && !TextUtils.isEmpty(line); line = bufferedReader.readLine()) {
                String[] strArrSplit = line.split("\\:");
                map.put(strArrSplit[0].split("\\_")[0], aPMidasRSATools.deCodeKey(strArrSplit[1]).substring(r1.length() - 32));
            }
            bufferedReader.close();
        } catch (FileNotFoundException | IOException unused) {
        }
    }

    public static void readSingInfoItems(HashMap<String, APSignIniItem> map, File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file.getCanonicalPath()));
            APMidasRSATools aPMidasRSATools = new APMidasRSATools();
            for (String line = bufferedReader.readLine(); line != null && !TextUtils.isEmpty(line); line = bufferedReader.readLine()) {
                String[] strArrSplit = line.split("\\:");
                String str = strArrSplit[0];
                String strSubstring = aPMidasRSATools.deCodeKey(strArrSplit[1]).substring(r4.length() - 32);
                String str2 = str.split("\\_")[0];
                APSignIniItem aPSignIniItem = new APSignIniItem();
                aPSignIniItem.name = str2;
                aPSignIniItem.f34556md5 = strSubstring;
                aPSignIniItem.fullName = strArrSplit[0];
                map.put(str2, aPSignIniItem);
            }
            bufferedReader.close();
        } catch (FileNotFoundException | IOException unused) {
        }
    }

    public static void release() {
        APPluginInstallerAndUpdater.sInstallPathMap.clear();
        APPluginInstallerAndUpdater.sPackageInfoMap.clear();
    }

    public static void showLaunchPluginFail(Context context, String str, boolean z16) {
        APLog.d(TAG, "Calling into showLaunchPluginFail, needToPureH5Pay = " + z16 + " caller = " + Thread.currentThread().getStackTrace()[3].toString());
        if (!TextUtils.isEmpty(str)) {
            APPluginReportManager.getInstance().reportImmediatelyOneRecord(APMidasPluginInfo.LAUNCH_INTERFACE_LAUNCHPAY, APPluginReportManager.MIDASPLUGIN_NAME_LAUNCH_ERROR, str);
        }
        if (!z16 || APWebJSBridgeActivity.startPureH5Pay(context, str, "showLaunchPluginFail")) {
            return;
        }
        if (str != null && (str.contains("\u7a7a\u95f4") || str.contains("Space"))) {
            Toast.makeText(context, "\u7cfb\u7edf\u53ef\u7528\u5185\u5b58\u4e0d\u8db3\uff0c\u8bf7\u9000\u51fa\u91cd\u8bd5", 0).show();
        } else if (TextUtils.isEmpty(str) || !(str.contains("webview") || str.contains("Webview"))) {
            Toast.makeText(context, "\u7cfb\u7edf\u7e41\u5fd9\uff0c\u8bf7\u9000\u51fa\u91cd\u8bd5", 0).show();
        } else {
            Toast.makeText(context, "\u7cfb\u7edf\u7ec4\u4ef6\u7f3a\u5931\uff0c\u8bf7\u9000\u51fa\u91cd\u8bd5", 0).show();
        }
        callbackInMidasPluginWithoutCaringAboutNewProcess(context, 100, "Unexpected error!");
    }

    public static String toHexString(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder(bArr.length * 2);
        for (int i16 = 0; i16 < bArr.length; i16++) {
            char[] cArr = HEX_DIGITS;
            sb6.append(cArr[(bArr[i16] & 240) >>> 4]);
            sb6.append(cArr[bArr[i16] & 15]);
        }
        return sb6.toString();
    }

    public static void unInstallPlugin(Context context) {
        APLog.d(TAG, "unInstallPlugin " + Thread.currentThread().getStackTrace()[3].toString());
        APPluginInstallerAndUpdater.unInstallPlugin(context);
    }

    public static void updateLibExtendNum() {
        APPluginConfig.libExtend++;
        APLog.i("APPluginUtils", "updateLibExtendNum libExtend:" + APPluginConfig.libExtend);
    }

    public static HashMap<String, String> url2Map(String str) {
        HashMap<String, String> map = new HashMap<>();
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit == null) {
            return null;
        }
        if (strArrSplit.length == 1) {
            str = strArrSplit[0];
        } else if (strArrSplit.length == 2) {
            str = strArrSplit[1];
        }
        try {
            if (TextUtils.isEmpty(str)) {
                APLog.i("url2Map", "url\u540e\u53c2\u6570\u4e3a\u7a7a");
            } else {
                String[] strArrSplit2 = str.split("\\&");
                String str2 = "";
                String str3 = "";
                for (int i16 = 0; i16 < strArrSplit2.length; i16++) {
                    try {
                        str2 = strArrSplit2[i16].split("\\=")[0];
                        str3 = strArrSplit2[i16].split("\\=")[1];
                    } catch (Exception unused) {
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        map.put(str2, str3);
                    }
                }
            }
        } catch (Exception e16) {
            APLog.w("url2Map", e16.toString());
        }
        return map;
    }

    public static boolean copyFile(String str, String str2, String str3) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdir();
                }
                File file2 = new File(str2, str3);
                if (file2.exists()) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return false;
                }
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i16 = fileInputStream2.read(bArr);
                        if (i16 != -1) {
                            fileOutputStream.write(bArr, 0, i16);
                        } else {
                            fileOutputStream.flush();
                            try {
                                fileInputStream2.close();
                                fileOutputStream.close();
                                return true;
                            } catch (IOException unused2) {
                                return true;
                            }
                        }
                    }
                } catch (Exception unused3) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused4) {
                            return false;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return false;
                } catch (Throwable th6) {
                    th = th6;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused5) {
                            throw th;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Exception unused6) {
                fileOutputStream = null;
            } catch (Throwable th7) {
                th = th7;
                fileOutputStream = null;
            }
        } catch (Exception unused7) {
            fileOutputStream = null;
        } catch (Throwable th8) {
            th = th8;
            fileOutputStream = null;
        }
    }
}
