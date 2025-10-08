package com.tencent.midas.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.widget.Toast;
import com.tencent.midas.comm.APLog;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes11.dex */
public class APPluginInstallerAndUpdater {
    private static final int BUFFER_LENGTH = 8192;
    private static final int INSTALL_ERR_LOSTZIPFILE = -2;
    private static final int INSTALL_ERR_MD5CHECKFAIL = -3;
    static final int INSTALL_ERR_SYSTEM = -1;
    static final int INSTALL_FROM_ASSETS = 1;
    static final int INSTALL_FROM_LOCAL = 2;
    private static final int INSTALL_SUCC = 0;
    private static final String TAG = "APPluginInstallerAndUpdater";
    static Map<String, File> sInstallPathMap = new ConcurrentHashMap();
    static Map<String, PackageInfo> sPackageInfoMap = new ConcurrentHashMap();

    /* renamed from: com.tencent.midas.plugin.APPluginInstallerAndUpdater$1 */
    public static class AnonymousClass1 implements Runnable {
        final /* synthetic */ Activity val$activity;

        public AnonymousClass1(Activity activity) {
            activity = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(activity, "\u5185\u6838\u7248\u672c\u4e0d\u4e00\u81f4\uff01\u8bf7\u68c0\u67e5Assets\u76ee\u5f55\u4e0bMidasPay.zip\u662f\u5426\u66f4\u65b0\u3002", 1).show();
        }
    }

    public static File getInstallPath(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = sInstallPathMap.get(str);
        if (file == null) {
            File pluginPath = APPluginConfig.getPluginPath(context);
            if (pluginPath == null) {
                return null;
            }
            for (File file2 : pluginPath.listFiles()) {
                if (file2.getName().startsWith(str)) {
                    sInstallPathMap.put(str, file2);
                    return file2;
                }
            }
        }
        return file;
    }

    public static String getInstallPathString(Context context, String str) {
        try {
            File installPath = getInstallPath(context, str);
            return installPath != null ? installPath.getCanonicalPath() : "";
        } catch (IOException unused) {
            return "";
        }
    }

    private static int installFromAssets(Context context) throws IOException {
        APPluginUtils.copyEmtpyResAPKFromAssets(context);
        if (TextUtils.isEmpty("MidasPay.zip")) {
            return -2;
        }
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open("MidasPay.zip");
            installFromZipStream(context, inputStreamOpen);
            if (inputStreamOpen == null) {
                return 0;
            }
            try {
                inputStreamOpen.close();
                return 0;
            } catch (IOException unused) {
                return 0;
            }
        } catch (IOException unused2) {
            if (inputStreamOpen == null) {
                return -1;
            }
            try {
                inputStreamOpen.close();
                return -1;
            } catch (IOException unused3) {
                return -1;
            }
        } catch (Throwable th6) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused4) {
                }
            }
            throw th6;
        }
    }

    private static int installFromData(Context context) throws Throwable {
        FileInputStream fileInputStream;
        APPluginUtils.copyEmtpyResAPKFromAssets(context);
        File dataZipFile = APPluginUtils.getDataZipFile(context);
        APLog.i("APPluginUtils", "installFromData zipFile:" + dataZipFile);
        if (dataZipFile == null) {
            return -2;
        }
        FileInputStream fileInputStream2 = null;
        try {
            APLog.i("APPluginUtils", "installFromData filePath:" + dataZipFile.getCanonicalPath());
            fileInputStream = new FileInputStream(dataZipFile);
        } catch (IOException unused) {
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            installFromZipStream(context, fileInputStream);
            try {
                fileInputStream.close();
                return 0;
            } catch (IOException unused2) {
                return 0;
            }
        } catch (IOException unused3) {
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 == null) {
                return -1;
            }
            try {
                fileInputStream2.close();
                return -1;
            } catch (IOException unused4) {
                return -1;
            }
        } catch (Throwable th7) {
            th = th7;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    public static int installFromLocal(Context context) {
        int iInstallFromLocalByPath;
        APLog.d(TAG, "Calling into installFromLocal " + Thread.currentThread().getStackTrace()[3].toString());
        APPluginUtils.deleteBKPlugin(context);
        APPluginUtils.copyDirect(context, APPluginConfig.getPluginUpdatePath(context), APPluginConfig.getPluginBackUpPath(context));
        try {
            File pluginUpdatePath = APPluginConfig.getPluginUpdatePath(context);
            iInstallFromLocalByPath = installFromLocalByPath(context, pluginUpdatePath);
            APLog.d(TAG, "Calling into installFromLocal, installFromLocalByPath result state = " + iInstallFromLocalByPath + " install src = " + pluginUpdatePath);
        } catch (Exception unused) {
            iInstallFromLocalByPath = -1;
        }
        if (iInstallFromLocalByPath != 0) {
            unInstallPlugin(context);
            iInstallFromLocalByPath = installFromLocalByPath(context, APPluginConfig.getPluginBackUpPath(context));
            if (iInstallFromLocalByPath != 0) {
                unInstallPlugin(context);
            }
        } else {
            APPluginUtils.deleteUpdatePlugin(context);
        }
        APLog.i("APPluginUtils", "installFromLocal state:" + iInstallFromLocalByPath);
        return iInstallFromLocalByPath;
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0050 A[Catch: IOException -> 0x0058, Exception -> 0x01a9, TryCatch #1 {Exception -> 0x01a9, blocks: (B:165:0x000f, B:166:0x001c, B:173:0x004b, B:175:0x0050, B:177:0x0055), top: B:273:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0055 A[Catch: IOException -> 0x0058, Exception -> 0x01a9, TRY_LEAVE, TryCatch #1 {Exception -> 0x01a9, blocks: (B:165:0x000f, B:166:0x001c, B:173:0x004b, B:175:0x0050, B:177:0x0055), top: B:273:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0067 A[Catch: all -> 0x0172, IOException -> 0x0186, TRY_ENTER, TRY_LEAVE, TryCatch #25 {IOException -> 0x0186, all -> 0x0172, blocks: (B:168:0x001f, B:182:0x0067), top: B:296:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x017d A[Catch: IOException -> 0x0185, Exception -> 0x0192, TryCatch #6 {IOException -> 0x0185, blocks: (B:244:0x0178, B:246:0x017d, B:248:0x0182), top: B:277:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0182 A[Catch: IOException -> 0x0185, Exception -> 0x0192, TRY_LEAVE, TryCatch #6 {IOException -> 0x0185, blocks: (B:244:0x0178, B:246:0x017d, B:248:0x0182), top: B:277:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0196 A[Catch: Exception -> 0x0192, IOException -> 0x019e, TryCatch #19 {Exception -> 0x0192, blocks: (B:244:0x0178, B:246:0x017d, B:248:0x0182, B:249:0x0185, B:253:0x018e, B:257:0x0196, B:259:0x019b, B:221:0x013a), top: B:289:0x018e }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x019b A[Catch: Exception -> 0x0192, IOException -> 0x019e, TRY_LEAVE, TryCatch #19 {Exception -> 0x0192, blocks: (B:244:0x0178, B:246:0x017d, B:248:0x0182, B:249:0x0185, B:253:0x018e, B:257:0x0196, B:259:0x019b, B:221:0x013a), top: B:289:0x018e }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x019e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0136 A[EDGE_INSN: B:313:0x0136->B:220:0x0136 BREAK  A[LOOP:1: B:215:0x012a->B:314:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int installFromLocalByPath(android.content.Context r18, java.io.File r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.plugin.APPluginInstallerAndUpdater.installFromLocalByPath(android.content.Context, java.io.File):int");
    }

    public static int installFromZipStream(Context context, InputStream inputStream) throws Throwable {
        String str;
        FileOutputStream fileOutputStream;
        APPluginUtils.copyEmtpyResAPKFromAssets(context);
        if (inputStream == null) {
            return -2;
        }
        ZipInputStream zipInputStream = null;
        bufferedOutputStream = null;
        bufferedOutputStream = null;
        bufferedOutputStream = null;
        BufferedOutputStream bufferedOutputStream = null;
        zipInputStream = null;
        try {
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(inputStream);
                try {
                    ZipEntry nextEntry = zipInputStream2.getNextEntry();
                    String absolutePath = APPluginConfig.getPluginPath(context).getAbsolutePath();
                    while (nextEntry != null) {
                        String name = nextEntry.getName();
                        if (nextEntry.isDirectory() || name.contains("../")) {
                            nextEntry = zipInputStream2.getNextEntry();
                        } else {
                            if (name.endsWith(ShareConstants.JAR_SUFFIX)) {
                                int iLastIndexOf = name.lastIndexOf(ShareConstants.JAR_SUFFIX);
                                if (iLastIndexOf != -1) {
                                    name = name.substring(0, iLastIndexOf);
                                }
                                String str2 = name.split("_")[3];
                                str = absolutePath + File.separator + name + ".apk";
                            } else {
                                str = absolutePath + File.separator + name;
                            }
                            try {
                                fileOutputStream = new FileOutputStream(new File(str));
                                try {
                                    try {
                                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                                        try {
                                            byte[] bArr = new byte[8192];
                                            while (true) {
                                                int i16 = zipInputStream2.read(bArr);
                                                if (i16 == -1) {
                                                    break;
                                                }
                                                bufferedOutputStream2.write(bArr, 0, i16);
                                            }
                                            bufferedOutputStream2.flush();
                                            ZipEntry nextEntry2 = zipInputStream2.getNextEntry();
                                            try {
                                                bufferedOutputStream2.close();
                                                fileOutputStream.close();
                                            } catch (IOException unused) {
                                            }
                                            nextEntry = nextEntry2;
                                        } catch (Exception e16) {
                                            e = e16;
                                            bufferedOutputStream = bufferedOutputStream2;
                                            APPluginUtils.installErrMsg = APPluginUtils.getFullExceptionStacktrace(e);
                                            if (bufferedOutputStream != null) {
                                                try {
                                                    bufferedOutputStream.close();
                                                } catch (IOException unused2) {
                                                    zipInputStream2.close();
                                                    return -1;
                                                }
                                            }
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                            try {
                                                zipInputStream2.close();
                                            } catch (IOException unused3) {
                                            }
                                            return -1;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            bufferedOutputStream = bufferedOutputStream2;
                                            if (bufferedOutputStream != null) {
                                                try {
                                                    bufferedOutputStream.close();
                                                } catch (IOException unused4) {
                                                    throw th;
                                                }
                                            }
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                    }
                                } catch (Exception e17) {
                                    e = e17;
                                }
                            } catch (Exception e18) {
                                e = e18;
                                fileOutputStream = null;
                            } catch (Throwable th8) {
                                th = th8;
                                fileOutputStream = null;
                            }
                        }
                    }
                    try {
                        zipInputStream2.close();
                    } catch (IOException unused5) {
                    }
                    return 0;
                } catch (Exception e19) {
                    e = e19;
                    zipInputStream = zipInputStream2;
                    APPluginUtils.installErrMsg = APPluginUtils.getFullExceptionStacktrace(e);
                    if (zipInputStream != null) {
                        try {
                            zipInputStream.close();
                        } catch (IOException unused6) {
                        }
                    }
                    return -1;
                } catch (Throwable th9) {
                    th = th9;
                    zipInputStream = zipInputStream2;
                    if (zipInputStream != null) {
                        try {
                            zipInputStream.close();
                        } catch (IOException unused7) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e26) {
                e = e26;
            }
        } catch (Throwable th10) {
            th = th10;
        }
    }

    public static int installPlugin(Context context, int i16) {
        APLog.d(TAG, "installPlugin from = " + i16);
        int iInstallFromData = 0;
        try {
            unInstallPlugin(context);
            if (i16 == 1) {
                iInstallFromData = installFromAssets(context);
            } else if (i16 == 2) {
                iInstallFromData = installFromData(context);
            }
            if (iInstallFromData != 0) {
                unInstallPlugin(context);
            }
        } catch (Exception e16) {
            APLog.w("APPluginUtils", "installPlugin Exception:" + e16.toString());
            APPluginUtils.installErrMsg = APPluginUtils.getFullExceptionStacktrace(e16);
        }
        return iInstallFromData;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int isNeedUpdateFromAssets(android.content.Context r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "MidasCore"
            java.io.File r0 = getInstallPath(r5, r0)     // Catch: java.lang.Exception -> Lb
            java.lang.String r0 = r0.getCanonicalPath()     // Catch: java.lang.Exception -> Lb
            goto Ld
        Lb:
            java.lang.String r0 = ""
        Ld:
            r1 = 0
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L21
            if (r2 != 0) goto L1b
            android.content.pm.PackageInfo r0 = com.tencent.midas.plugin.APPluginUtils.getPackageInfo(r5, r0)     // Catch: java.lang.Exception -> L21
            int r0 = r0.versionCode     // Catch: java.lang.Exception -> L21
            goto L1c
        L1b:
            r0 = r1
        L1c:
            int r2 = com.tencent.midas.plugin.APPluginUtils.getAssetsVersionCode(r5)     // Catch: java.lang.Exception -> L22
            goto L23
        L21:
            r0 = r1
        L22:
            r2 = r1
        L23:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "isNeedUpdateFromAssets coreVC:"
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r4 = " assetsVC:"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "APPluginUtils"
            com.tencent.midas.comm.APLog.i(r4, r3)
            java.lang.String r3 = "release"
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L5c
            r6 = 199009(0x30961, float:2.78871E-40)
            if (r6 == r2) goto L5c
            if (r5 == 0) goto L5c
            boolean r6 = r5 instanceof android.app.Activity
            if (r6 == 0) goto L5c
            r6 = r5
            android.app.Activity r6 = (android.app.Activity) r6
            com.tencent.midas.plugin.APPluginInstallerAndUpdater$1 r3 = new com.tencent.midas.plugin.APPluginInstallerAndUpdater$1
            r3.<init>()
            r6.runOnUiThread(r3)
        L5c:
            if (r2 <= r0) goto L60
            r5 = 1
            return r5
        L60:
            java.io.File r6 = com.tencent.midas.plugin.APPluginUtils.getDataZipFile(r5)
            if (r6 == 0) goto L83
            java.lang.String r6 = r6.getAbsolutePath()
            int r5 = com.tencent.midas.plugin.APPluginUtils.getZipVersionCodeWtihFileName(r5, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "isNeedUpdateFromAssets dataVC:"
            r6.<init>(r2)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.midas.comm.APLog.i(r4, r6)
            if (r5 <= r0) goto L83
            r5 = 2
            return r5
        L83:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.plugin.APPluginInstallerAndUpdater.isNeedUpdateFromAssets(android.content.Context, java.lang.String):int");
    }

    public static boolean isNeedUpdateFromLocal(Context context) {
        APLog.d(TAG, "isNeedUpdateFromLocal");
        File pluginUpdatePath = APPluginConfig.getPluginUpdatePath(context);
        try {
            File file = new File(pluginUpdatePath, APPluginConfig.SIGN_FILE_NAME);
            if (!file.exists()) {
                APLog.d(TAG, "isNeedUpdateFromLocal, sign file not exist, return false!");
                return false;
            }
            APLog.d(TAG, "isNeedUpdateFromLocal, sign file exist!");
            HashMap map = new HashMap();
            APPluginUtils.readSingInfoItems(map, file);
            File[] fileArrListFiles = pluginUpdatePath.listFiles();
            if (fileArrListFiles == null) {
                APLog.d(TAG, "isNeedUpdateFromLocal, cannot get local file list, return false!");
                return false;
            }
            if (fileArrListFiles.length == 0) {
                APLog.d(TAG, "isNeedUpdateFromLocal, empty local file list, return false!");
                return false;
            }
            boolean z16 = false;
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                APLog.d(TAG, "isNeedUpdateFromLocal, iterating update dir file list, current = " + name);
                if (name.startsWith("MidasCore")) {
                    z16 = true;
                }
                if (name.endsWith(".apk")) {
                    boolean zCheckFileMD5 = APPluginUtils.checkFileMD5(file2.getCanonicalPath(), ((APSignIniItem) map.get(name.split("\\_")[0])).f34556md5);
                    APLog.d(TAG, "isNeedUpdateFromLocal, iterating update dir file list, current = " + name + " valid = " + zCheckFileMD5);
                    if (!zCheckFileMD5) {
                        APPluginUtils.clearDirContent(pluginUpdatePath);
                        return false;
                    }
                    map.remove(name.split("\\_")[0]);
                } else {
                    APLog.d(TAG, "isNeedUpdateFromLocal, iterating update dir file list, current = " + name + ", not apk file, continue!");
                }
            }
            if (map.size() > 0) {
                APLog.d(TAG, "isNeedUpdateFromLocal, update dir file list iterate finish! sigMap size = " + map.size());
                File pluginPath = APPluginConfig.getPluginPath(context);
                for (APSignIniItem aPSignIniItem : map.values()) {
                    APLog.d(TAG, "isNeedUpdateFromLocal, iterating sigMap left, current = " + aPSignIniItem.fullName);
                    if (!new File(pluginPath, aPSignIniItem.fullName).exists()) {
                        APLog.e(TAG, "isNeedUpdateFromLocal, iterating sigMap left, current = " + aPSignIniItem.fullName + " missing in midasplugins!");
                        APPluginUtils.clearDirContent(pluginUpdatePath);
                        return false;
                    }
                    APLog.d(TAG, "isNeedUpdateFromLocal, iterating sigMap left, current = " + aPSignIniItem.fullName + " exist in midasplugins!");
                }
            } else {
                APLog.d(TAG, "isNeedUpdateFromLocal, update dir file list iterate finish! sigMap size is 0");
            }
            if (!z16) {
                APLog.d(TAG, "isNeedUpdateFromLocal, hasMidasCoreFile == false!");
                return false;
            }
            APLog.d(TAG, "isNeedUpdateFromLocal, hasMidasCoreFile == true!");
            APLog.e(TAG, "isNeedUpdateFromLocal, return true!");
            return true;
        } catch (Exception e16) {
            APLog.e(TAG, "isNeedUpdateFromLocal, got exception = " + e16);
            return false;
        }
    }

    public static void unInstallPlugin(Context context) {
        APLog.d(TAG, "unInstallPlugin " + Thread.currentThread().getStackTrace()[3].toString());
        APPluginUtils.deletePlugin(context);
        APPluginUtils.deleteDex(context);
        APPluginUtils.deleteLibs(context);
        sInstallPathMap.clear();
        sPackageInfoMap.clear();
        APPluginStatic.release();
        APPluginConfig.libExtend++;
    }
}
