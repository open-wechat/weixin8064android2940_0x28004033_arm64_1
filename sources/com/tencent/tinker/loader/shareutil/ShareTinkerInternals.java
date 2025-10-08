package com.tencent.tinker.loader.shareutil;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Process;
import com.eclipsesource.mmv8.Platform;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public class ShareTinkerInternals {
    private static final String PATCH_PROCESS_NAME = ":patch";
    private static final String SAFEMODE_COUNT_REC_PREFIX = "safemode_count_rec_";
    private static final String TAG = "Tinker.TinkerInternals";
    private static final boolean VM_IS_ART = isVmArt(System.getProperty("java.vm.version"));
    private static final boolean VM_IS_JIT = isVmJitInternal();
    private static Boolean isPatchProcess = null;
    private static Boolean isARKHotRunning = null;
    private static final String[] processName = {null};
    private static String tinkerID = null;
    private static String currentInstructionSet = null;

    public static ShareDexDiffPatchInfo changeTestDexToClassN(ShareDexDiffPatchInfo shareDexDiffPatchInfo, int i16) {
        String str;
        if (!shareDexDiffPatchInfo.rawName.startsWith(ShareConstants.TEST_DEX_NAME)) {
            return null;
        }
        if (i16 != 1) {
            str = "classes" + i16 + ShareConstants.DEX_SUFFIX;
        } else {
            str = ShareConstants.DEX_IN_JAR;
        }
        return new ShareDexDiffPatchInfo(str, shareDexDiffPatchInfo.path, shareDexDiffPatchInfo.destMd5InDvm, shareDexDiffPatchInfo.destMd5InArt, shareDexDiffPatchInfo.dexDiffMd5, shareDexDiffPatchInfo.oldDexCrC, shareDexDiffPatchInfo.newOrPatchedDexCrC, shareDexDiffPatchInfo.dexMode);
    }

    public static int checkPackageAndTinkerFlag(ShareSecurityCheck shareSecurityCheck, int i16) {
        if (isTinkerEnabledAll(i16)) {
            return 0;
        }
        HashMap<String, String> metaContentMap = shareSecurityCheck.getMetaContentMap();
        if (!isTinkerEnabledForDex(i16) && metaContentMap.containsKey(ShareConstants.DEX_META_FILE)) {
            return -9;
        }
        if (isTinkerEnabledForNativeLib(i16) || !metaContentMap.containsKey(ShareConstants.SO_META_FILE)) {
            return (isTinkerEnabledForResource(i16) || !metaContentMap.containsKey(ShareConstants.RES_META_FILE)) ? 0 : -9;
        }
        return -9;
    }

    public static int checkSignatureAndTinkerID(Context context, File file, ShareSecurityCheck shareSecurityCheck) {
        if (!shareSecurityCheck.verifyPatchMetaSignature(file)) {
            return -1;
        }
        String manifestTinkerID = getManifestTinkerID(context);
        if (manifestTinkerID == null) {
            return -5;
        }
        HashMap<String, String> packagePropertiesIfPresent = shareSecurityCheck.getPackagePropertiesIfPresent();
        if (packagePropertiesIfPresent == null) {
            return -2;
        }
        String str = packagePropertiesIfPresent.get(ShareConstants.TINKER_ID);
        if (str == null) {
            return -6;
        }
        if (manifestTinkerID.equals(str)) {
            return 0;
        }
        ShareTinkerLog.e(TAG, "tinkerId in patch is not matched with the one in base pack, base: %s, patch: %s.", manifestTinkerID, str);
        return -7;
    }

    public static int checkTinkerPackage(Context context, int i16, File file, ShareSecurityCheck shareSecurityCheck) {
        int iCheckSignatureAndTinkerID = checkSignatureAndTinkerID(context, file, shareSecurityCheck);
        return iCheckSignatureAndTinkerID == 0 ? checkPackageAndTinkerFlag(shareSecurityCheck, i16) : iCheckSignatureAndTinkerID;
    }

    public static void cleanPatch(Context context) throws IOException {
        if (context == null) {
            throw new TinkerRuntimeException("context is null");
        }
        File patchDirectory = SharePatchFileUtil.getPatchDirectory(context);
        if (!patchDirectory.exists()) {
            ShareTinkerLog.printErrStackTrace(TAG, new Throwable(), "try to clean patch while there're not any applied patches.", new Object[0]);
            return;
        }
        File patchInfoFile = SharePatchFileUtil.getPatchInfoFile(patchDirectory.getAbsolutePath());
        if (!patchInfoFile.exists()) {
            ShareTinkerLog.printErrStackTrace(TAG, new Throwable(), "try to clean patch while patch info file does not exist.", new Object[0]);
            return;
        }
        File patchInfoLockFile = SharePatchFileUtil.getPatchInfoLockFile(patchDirectory.getAbsolutePath());
        SharePatchInfo andCheckPropertyWithLock = SharePatchInfo.readAndCheckPropertyWithLock(patchInfoFile, patchInfoLockFile);
        if (andCheckPropertyWithLock != null) {
            andCheckPropertyWithLock.newVersion = "";
            andCheckPropertyWithLock.versionToRemove = "";
            SharePatchInfo.rewritePatchInfoFileWithLock(patchInfoFile, andCheckPropertyWithLock, patchInfoLockFile);
        } else {
            ShareTinkerLog.printErrStackTrace(TAG, new Throwable(), "fail to get patchInfo.", new Object[0]);
        }
        cleanPatchDirectoryWithGuard(patchDirectory, null);
    }

    public static void cleanPatchDirectoryWithGuard(File file, String str) throws IOException {
        File guardDirectory = SharePatchFileUtil.getGuardDirectory(file.getAbsolutePath());
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if (file2.isDirectory() && name.startsWith(ShareConstants.PATCH_BASE_NAME) && !name.equals(str)) {
                    File file3 = new File(guardDirectory, name);
                    if (!file3.exists()) {
                        ShareTinkerLog.w(TAG, "clean broken patch directory %s", file2.getAbsolutePath());
                        SharePatchFileUtil.deleteDir(file2);
                    }
                    Guard guardAcquireClean = Guard.acquireClean(file3);
                    boolean z16 = guardAcquireClean != null;
                    if (z16) {
                        try {
                            ShareTinkerLog.i(TAG, "clean obsolete patch directory %s", file2.getAbsolutePath());
                            SharePatchFileUtil.deleteDir(file2);
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                if (guardAcquireClean != null) {
                                    try {
                                        guardAcquireClean.close();
                                    } catch (Throwable th8) {
                                        th6.addSuppressed(th8);
                                    }
                                }
                                throw th7;
                            }
                        }
                    }
                    if (guardAcquireClean != null) {
                        guardAcquireClean.close();
                    }
                    if (z16) {
                        file3.delete();
                    } else {
                        ShareTinkerLog.i(TAG, "skip cleaning used patch directory %s", file2.getAbsolutePath());
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    public static Properties fastGetPatchPackageMeta(File file) throws Throwable {
        ZipFile zipFile;
        InputStream inputStream;
        ZipFile zipFile2 = null;
        if (file != null && file.isFile()) {
            ?? r46 = (file.length() > 0L ? 1 : (file.length() == 0L ? 0 : -1));
            try {
                if (r46 != 0) {
                    try {
                        zipFile = new ZipFile(file);
                    } catch (IOException e16) {
                        e = e16;
                        zipFile = null;
                    } catch (Throwable th6) {
                        th = th6;
                        SharePatchFileUtil.closeZip(zipFile2);
                        throw th;
                    }
                    try {
                        ZipEntry entry = zipFile.getEntry(ShareConstants.PACKAGE_META_FILE);
                        if (entry == null) {
                            ShareTinkerLog.e(TAG, "patch meta entry not found", new Object[0]);
                            SharePatchFileUtil.closeZip(zipFile);
                            return null;
                        }
                        try {
                            inputStream = zipFile.getInputStream(entry);
                        } catch (Throwable th7) {
                            th = th7;
                            inputStream = null;
                        }
                        try {
                            Properties properties = new Properties();
                            properties.load(inputStream);
                            SharePatchFileUtil.closeQuietly(inputStream);
                            SharePatchFileUtil.closeZip(zipFile);
                            return properties;
                        } catch (Throwable th8) {
                            th = th8;
                            SharePatchFileUtil.closeQuietly(inputStream);
                            throw th;
                        }
                    } catch (IOException e17) {
                        e = e17;
                        ShareTinkerLog.e(TAG, "fastGetPatchPackageMeta exception:" + e.getMessage(), new Object[0]);
                        SharePatchFileUtil.closeZip(zipFile);
                        return null;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                zipFile2 = r46;
            }
        }
        ShareTinkerLog.e(TAG, "patchFile is illegal", new Object[0]);
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:61:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getCurrentInstructionSet() {
        /*
            java.lang.String r0 = com.tencent.tinker.loader.shareutil.ShareTinkerInternals.currentInstructionSet
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 1
            r1 = 0
            java.lang.String r2 = "dalvik.system.VMRuntime"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.Throwable -> L25
            java.lang.String r3 = "getCurrentInstructionSet"
            java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L25
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r4)     // Catch: java.lang.Throwable -> L25
            r2.setAccessible(r0)     // Catch: java.lang.Throwable -> L25
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L25
            r4 = 0
            java.lang.Object r2 = r2.invoke(r4, r3)     // Catch: java.lang.Throwable -> L25
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L25
            com.tencent.tinker.loader.shareutil.ShareTinkerInternals.currentInstructionSet = r2     // Catch: java.lang.Throwable -> L25
            goto Lac
        L25:
            java.lang.String r2 = android.os.Build.CPU_ABI
            r2.getClass()
            int r3 = r2.hashCode()
            java.lang.String r4 = "mips"
            java.lang.String r5 = "x86"
            java.lang.String r6 = "x86_64"
            java.lang.String r7 = "mips64"
            r8 = -1
            switch(r3) {
                case -1073971299: goto L78;
                case -806050265: goto L71;
                case -738963905: goto L66;
                case 117110: goto L5d;
                case 3351711: goto L54;
                case 145444210: goto L49;
                case 1431565292: goto L3e;
                default: goto L3c;
            }
        L3c:
            r0 = r8
            goto L80
        L3e:
            java.lang.String r0 = "arm64-v8a"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L47
            goto L3c
        L47:
            r0 = 6
            goto L80
        L49:
            java.lang.String r0 = "armeabi-v7a"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L52
            goto L3c
        L52:
            r0 = 5
            goto L80
        L54:
            boolean r0 = r2.equals(r4)
            if (r0 != 0) goto L5b
            goto L3c
        L5b:
            r0 = 4
            goto L80
        L5d:
            boolean r0 = r2.equals(r5)
            if (r0 != 0) goto L64
            goto L3c
        L64:
            r0 = 3
            goto L80
        L66:
            java.lang.String r0 = "armeabi"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6f
            goto L3c
        L6f:
            r0 = 2
            goto L80
        L71:
            boolean r3 = r2.equals(r6)
            if (r3 != 0) goto L80
            goto L3c
        L78:
            boolean r0 = r2.equals(r7)
            if (r0 != 0) goto L7f
            goto L3c
        L7f:
            r0 = r1
        L80:
            switch(r0) {
                case 0: goto Laa;
                case 1: goto La7;
                case 2: goto La2;
                case 3: goto L9f;
                case 4: goto L9c;
                case 5: goto La2;
                case 6: goto L97;
                default: goto L83;
            }
        L83:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported abi: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L97:
            java.lang.String r0 = "arm64"
            com.tencent.tinker.loader.shareutil.ShareTinkerInternals.currentInstructionSet = r0
            goto Lac
        L9c:
            com.tencent.tinker.loader.shareutil.ShareTinkerInternals.currentInstructionSet = r4
            goto Lac
        L9f:
            com.tencent.tinker.loader.shareutil.ShareTinkerInternals.currentInstructionSet = r5
            goto Lac
        La2:
            java.lang.String r0 = "arm"
            com.tencent.tinker.loader.shareutil.ShareTinkerInternals.currentInstructionSet = r0
            goto Lac
        La7:
            com.tencent.tinker.loader.shareutil.ShareTinkerInternals.currentInstructionSet = r6
            goto Lac
        Laa:
            com.tencent.tinker.loader.shareutil.ShareTinkerInternals.currentInstructionSet = r7
        Lac:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "getCurrentInstructionSet:"
            r0.<init>(r2)
            java.lang.String r2 = com.tencent.tinker.loader.shareutil.ShareTinkerInternals.currentInstructionSet
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "Tinker.TinkerInternals"
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.d(r2, r0, r1)
            java.lang.String r0 = com.tencent.tinker.loader.shareutil.ShareTinkerInternals.currentInstructionSet
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.loader.shareutil.ShareTinkerInternals.getCurrentInstructionSet():java.lang.String");
    }

    public static String getCurrentOatMode(Context context, String str) {
        return str.equals(ShareConstants.CHANING_DEX_OPTIMIZE_PATH) ? isInMainProcess(context) ? "odex" : ShareConstants.INTERPRET_DEX_OPTIMIZE_PATH : str;
    }

    public static String getExceptionCauseString(Throwable th6) {
        if (th6 == null) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(byteArrayOutputStream);
        while (true) {
            try {
                Throwable cause = th6.getCause();
                if (cause == null) {
                    th6.printStackTrace(printStream);
                    return toVisualString(byteArrayOutputStream.toString());
                }
                th6 = cause;
            } finally {
                SharePatchFileUtil.closeQuietly(printStream);
            }
        }
    }

    public static String getManifestTinkerID(Context context) {
        String str = tinkerID;
        if (str != null) {
            return str;
        }
        try {
            Object obj = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(ShareConstants.TINKER_ID);
            if (obj != null) {
                tinkerID = String.valueOf(obj);
            } else {
                tinkerID = null;
            }
            return tinkerID;
        } catch (Exception e16) {
            ShareTinkerLog.e(TAG, "getManifestTinkerID exception:" + e16.getMessage(), new Object[0]);
            return null;
        }
    }

    public static String getProcessName(Context context) {
        String[] strArr = processName;
        if (strArr[0] == null) {
            synchronized (strArr) {
                if (strArr[0] == null) {
                    strArr[0] = getProcessNameInternal(context);
                }
            }
        }
        String str = strArr[0];
        return str != null ? str : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String getProcessNameInternal(android.content.Context r8) {
        /*
            java.lang.String r0 = "getProcessNameInternal parse cmdline exception:"
            r1 = 28
            r2 = 1
            boolean r1 = isNewerOrEqualThanVersion(r1, r2)
            if (r1 == 0) goto L16
            java.lang.String r1 = android.app.Application.getProcessName()
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L16
            return r1
        L16:
            r1 = 18
            boolean r1 = isNewerOrEqualThanVersion(r1, r2)
            java.lang.String r3 = "Tinker.TinkerInternals"
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L5c
            java.lang.String r1 = "android.app.ActivityThread"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L44
            java.lang.String r6 = "currentProcessName"
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L44
            java.lang.reflect.Method r1 = com.tencent.tinker.loader.shareutil.ShareReflectUtil.findMethod(r1, r6, r7)     // Catch: java.lang.Throwable -> L44
            r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L44
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L44
            java.lang.Object r1 = r1.invoke(r4, r2)     // Catch: java.lang.Throwable -> L44
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L44
            if (r1 == 0) goto L5c
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L44
            if (r2 != 0) goto L5c
            return r1
        L44:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "getProcessNameInternal reflect activity thread exception:"
            r2.<init>(r6)
            java.lang.String r1 = r1.getMessage()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.Object[] r2 = new java.lang.Object[r5]
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.e(r3, r1, r2)
        L5c:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L89
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L89
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L89
            java.lang.String r7 = "/proc/self/cmdline"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L89
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.US_ASCII     // Catch: java.lang.Throwable -> L89
            r2.<init>(r6, r7)     // Catch: java.lang.Throwable -> L89
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L89
            java.lang.String r2 = r1.readLine()     // Catch: java.lang.Throwable -> L87
            if (r2 == 0) goto L83
            java.lang.String r2 = r2.trim()     // Catch: java.lang.Throwable -> L87
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> L87
            if (r0 != 0) goto L83
            com.tencent.tinker.loader.shareutil.SharePatchFileUtil.closeQuietly(r1)
            return r2
        L83:
            com.tencent.tinker.loader.shareutil.SharePatchFileUtil.closeQuietly(r1)
            goto La1
        L87:
            r2 = move-exception
            goto L8b
        L89:
            r2 = move-exception
            r1 = r4
        L8b:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lef
            r6.<init>(r0)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> Lef
            r6.append(r0)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> Lef
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lef
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.e(r3, r0, r2)     // Catch: java.lang.Throwable -> Lef
            goto L83
        La1:
            if (r8 == 0) goto Lee
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> Ld6
            int r1 = android.os.Process.myUid()     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r2 = "activity"
            java.lang.Object r8 = r8.getSystemService(r2)     // Catch: java.lang.Throwable -> Ld6
            android.app.ActivityManager r8 = (android.app.ActivityManager) r8     // Catch: java.lang.Throwable -> Ld6
            if (r8 == 0) goto Lee
            java.util.List r8 = r8.getRunningAppProcesses()     // Catch: java.lang.Throwable -> Ld6
            if (r8 == 0) goto Lee
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Ld6
        Lbf:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Throwable -> Ld6
            if (r2 == 0) goto Lee
            java.lang.Object r2 = r8.next()     // Catch: java.lang.Throwable -> Ld6
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2     // Catch: java.lang.Throwable -> Ld6
            int r6 = r2.pid     // Catch: java.lang.Throwable -> Ld6
            if (r6 != r0) goto Lbf
            int r6 = r2.uid     // Catch: java.lang.Throwable -> Ld6
            if (r6 != r1) goto Lbf
            java.lang.String r8 = r2.processName     // Catch: java.lang.Throwable -> Ld6
            return r8
        Ld6:
            r8 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getProcessNameInternal getRunningAppProcesses exception:"
            r0.<init>(r1)
            java.lang.String r8 = r8.getMessage()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[r5]
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.e(r3, r8, r0)
        Lee:
            return r4
        Lef:
            r8 = move-exception
            com.tencent.tinker.loader.shareutil.SharePatchFileUtil.closeQuietly(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.loader.shareutil.ShareTinkerInternals.getProcessNameInternal(android.content.Context):java.lang.String");
    }

    public static int getSafeModeCount(Context context) {
        DataInputStream dataInputStream;
        String str = SAFEMODE_COUNT_REC_PREFIX + getProcessName(context);
        DataInputStream dataInputStream2 = null;
        try {
            dataInputStream = new DataInputStream(new FileInputStream(new File(SharePatchFileUtil.getPatchDirectory(context), str)));
        } catch (Throwable unused) {
        }
        try {
            String utf = dataInputStream.readUTF();
            if (!"safe_mode_count_1.9.15.2".equals(utf)) {
                ShareTinkerLog.w(TAG, "getSafeModeCount: key is not equal, expt: %s, actul: %s, return 0 instead.", "safe_mode_count_1.9.15.2", utf);
                SharePatchFileUtil.closeQuietly(dataInputStream);
                return 0;
            }
            int i16 = dataInputStream.readInt();
            ShareTinkerLog.i(TAG, "getSafeModeCount: count: %s", Integer.valueOf(i16));
            SharePatchFileUtil.closeQuietly(dataInputStream);
            return i16;
        } catch (Throwable unused2) {
            dataInputStream2 = dataInputStream;
            try {
                ShareTinkerLog.w(TAG, "getSafeModeCount: recFileName:" + str + " failed, return 0 instead.", new Object[0]);
                return 0;
            } finally {
                SharePatchFileUtil.closeQuietly(dataInputStream2);
            }
        }
    }

    private static String getTinkerSwitchSPKey(Context context) {
        String manifestTinkerID = getManifestTinkerID(context);
        if (isNullOrNil(manifestTinkerID)) {
            manifestTinkerID = "@@";
        }
        return "tinker_enable_1.9.15.2_" + manifestTinkerID;
    }

    public static String getTypeString(int i16) {
        switch (i16) {
            case 1:
                return "patch_file";
            case 2:
                return "patch_info";
            case 3:
                return ShareConstants.DEX_PATH;
            case 4:
                return "dex_opt";
            case 5:
                return ShareConstants.SO_PATH;
            case 6:
                return "resource";
            default:
                return Platform.UNKNOWN;
        }
    }

    public static boolean is32BitEnv() {
        String currentInstructionSet2 = getCurrentInstructionSet();
        return "arm".equals(currentInstructionSet2) || "x86".equals(currentInstructionSet2) || "mips".equals(currentInstructionSet2);
    }

    public static boolean isAfterAndroidO() {
        return Build.VERSION.SDK_INT > 25;
    }

    public static boolean isArkHotRuning() throws NoSuchMethodException, SecurityException {
        Boolean bool = isARKHotRunning;
        if (bool != null) {
            return bool.booleanValue();
        }
        isARKHotRunning = Boolean.FALSE;
        try {
            Method declaredMethod = ClassLoader.getSystemClassLoader().getParent().loadClass("com.huawei.ark.app.ArkApplicationInfo").getDeclaredMethod("isRunningInArk", new Class[0]);
            declaredMethod.setAccessible(true);
            isARKHotRunning = (Boolean) declaredMethod.invoke(null, new Object[0]);
        } catch (ClassNotFoundException unused) {
            ShareTinkerLog.i(TAG, "class not found exception", new Object[0]);
        } catch (IllegalAccessException unused2) {
            ShareTinkerLog.i(TAG, "illegal access exception", new Object[0]);
        } catch (IllegalArgumentException unused3) {
            ShareTinkerLog.i(TAG, "illegal argument exception", new Object[0]);
        } catch (NoSuchMethodException unused4) {
            ShareTinkerLog.i(TAG, "no such method exception", new Object[0]);
        } catch (SecurityException unused5) {
            ShareTinkerLog.i(TAG, "security exception", new Object[0]);
        } catch (InvocationTargetException unused6) {
            ShareTinkerLog.i(TAG, "invocation target exception", new Object[0]);
        }
        return isARKHotRunning.booleanValue();
    }

    public static boolean isInMainProcess(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = applicationInfo != null ? applicationInfo.processName : null;
        if (isNullOrNil(packageName)) {
            packageName = context.getPackageName();
        }
        String processName2 = getProcessName(context);
        if (processName2 == null || processName2.length() == 0) {
            processName2 = "";
        }
        return packageName.equals(processName2);
    }

    public static boolean isInPatchProcess(Context context) {
        Boolean bool = isPatchProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(getProcessName(context).endsWith(PATCH_PROCESS_NAME));
        isPatchProcess = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static boolean isNewerOrEqualThanVersion(int i16, boolean z16) {
        if (!z16) {
            return Build.VERSION.SDK_INT >= i16;
        }
        int i17 = Build.VERSION.SDK_INT;
        return i17 >= i16 || (i17 == i16 - 1 && Build.VERSION.PREVIEW_SDK_INT > 0);
    }

    public static boolean isNullOrNil(String str) {
        return str == null || str.length() <= 0;
    }

    public static boolean isOlderOrEqualThanVersion(int i16, boolean z16) {
        if (!z16) {
            return Build.VERSION.SDK_INT <= i16;
        }
        int i17 = Build.VERSION.SDK_INT;
        return i17 <= i16 || (i17 == i16 - 1 && Build.VERSION.PREVIEW_SDK_INT > 0);
    }

    public static boolean isSystemOTA(String str) {
        String str2 = Build.FINGERPRINT;
        if (str == null || str.equals("") || str2 == null || str2.equals("")) {
            ShareTinkerLog.d(TAG, "fingerprint empty:" + str + ",current:" + str2, new Object[0]);
            return false;
        }
        if (str.equals(str2)) {
            ShareTinkerLog.d(TAG, "same fingerprint:".concat(str2), new Object[0]);
            return false;
        }
        ShareTinkerLog.d(TAG, "system OTA,fingerprint not equal:" + str + "," + str2, new Object[0]);
        return true;
    }

    public static boolean isTinkerEnableWithSharedPreferences(Context context) {
        if (context == null) {
            return false;
        }
        return context.getSharedPreferences(ShareConstants.TINKER_SHARE_PREFERENCE_CONFIG, 4).getBoolean(getTinkerSwitchSPKey(context), true);
    }

    public static boolean isTinkerEnabled(int i16) {
        return i16 != 0;
    }

    public static boolean isTinkerEnabledAll(int i16) {
        return i16 == 15;
    }

    public static boolean isTinkerEnabledForArkHot(int i16) {
        return (i16 & 8) != 0;
    }

    public static boolean isTinkerEnabledForDex(int i16) {
        return (i16 & 1) != 0;
    }

    public static boolean isTinkerEnabledForNativeLib(int i16) {
        return (i16 & 2) != 0;
    }

    public static boolean isTinkerEnabledForResource(int i16) {
        return (i16 & 4) != 0;
    }

    public static boolean isVersionInRange(int i16, int i17, boolean z16) {
        return isNewerOrEqualThanVersion(i16, z16) && isOlderOrEqualThanVersion(i17, z16);
    }

    public static boolean isVmArt() {
        return true;
    }

    public static boolean isVmJit() {
        return false;
    }

    private static boolean isVmJitInternal() {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class);
            String str = (String) declaredMethod.invoke(null, "dalvik.vm.usejit");
            String str2 = (String) declaredMethod.invoke(null, "dalvik.vm.usejitprofiles");
            if (!isNullOrNil(str) && isNullOrNil(str2)) {
                if (str.equals("true")) {
                    return true;
                }
            }
        } catch (Throwable th6) {
            ShareTinkerLog.e(TAG, "isVmJitInternal ex:" + th6, new Object[0]);
        }
        return false;
    }

    public static void killAllOtherProcess(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.uid == Process.myUid() && runningAppProcessInfo.pid != Process.myPid()) {
                Process.killProcess(runningAppProcessInfo.pid);
            }
        }
    }

    public static void killProcessExceptMain(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.uid == Process.myUid() && !runningAppProcessInfo.processName.equals(context.getPackageName())) {
                Process.killProcess(runningAppProcessInfo.pid);
            }
        }
    }

    public static void setSafeModeCount(Context context, int i16) {
        DataOutputStream dataOutputStream;
        String str = SAFEMODE_COUNT_REC_PREFIX + getProcessName(context);
        File file = new File(SharePatchFileUtil.getPatchDirectory(context), str);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        DataOutputStream dataOutputStream2 = null;
        try {
            dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        } catch (Throwable unused) {
        }
        try {
            dataOutputStream.writeUTF("safe_mode_count_1.9.15.2");
            dataOutputStream.writeInt(i16);
            ShareTinkerLog.i(TAG, "setSafeModeCount: count: %s", Integer.valueOf(i16));
            SharePatchFileUtil.closeQuietly(dataOutputStream);
        } catch (Throwable unused2) {
            dataOutputStream2 = dataOutputStream;
            try {
                ShareTinkerLog.w(TAG, "setSafeModeCount: recFileName:" + str + " failed, return 0 instead.", new Object[0]);
            } finally {
                SharePatchFileUtil.closeQuietly(dataOutputStream2);
            }
        }
    }

    public static void setTinkerDisableWithSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(ShareConstants.TINKER_SHARE_PREFERENCE_CONFIG, 4);
        sharedPreferences.edit().putBoolean(getTinkerSwitchSPKey(context), false).commit();
    }

    public static String toVisualString(String str) {
        char[] charArray;
        boolean z16;
        if (str == null || (charArray = str.toCharArray()) == null) {
            return null;
        }
        int i16 = 0;
        while (true) {
            if (i16 >= charArray.length) {
                z16 = false;
                break;
            }
            if (charArray[i16] > '\u007f') {
                charArray[i16] = 0;
                z16 = true;
                break;
            }
            i16++;
        }
        return z16 ? new String(charArray, 0, i16) : str;
    }

    private static boolean isVmArt(String str) throws NumberFormatException {
        if (str == null) {
            return false;
        }
        Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(str);
        if (!matcher.matches()) {
            return false;
        }
        try {
            int i16 = Integer.parseInt(matcher.group(1));
            return i16 > 2 || (i16 == 2 && Integer.parseInt(matcher.group(2)) >= 1);
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
