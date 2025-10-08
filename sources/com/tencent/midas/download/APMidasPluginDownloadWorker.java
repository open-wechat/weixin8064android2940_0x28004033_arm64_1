package com.tencent.midas.download;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.plugin.APPluginConfig;
import com.tencent.midas.plugin.APPluginUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
class APMidasPluginDownloadWorker implements Runnable {
    private static final String TAG = "PluginDownloadWorker";
    private final Context context;
    private final ArrayList<APMidasPluginDownInfo> downInfos;
    private final IAPMidasPluginDownListener downListener;
    private final File saveDir;

    public APMidasPluginDownloadWorker(Context context, ArrayList<APMidasPluginDownInfo> arrayList, File file, IAPMidasPluginDownListener iAPMidasPluginDownListener) {
        this.downInfos = arrayList;
        this.saveDir = file;
        this.downListener = iAPMidasPluginDownListener;
        this.context = context;
    }

    private static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private boolean downloadSingleDownInfo(APMidasPluginDownInfo aPMidasPluginDownInfo) throws Throwable {
        String str;
        FileOutputStream fileOutputStream;
        if (aPMidasPluginDownInfo == null) {
            APLog.e(TAG, "Cannot download down info, info is null!");
            return false;
        }
        if (TextUtils.isEmpty(aPMidasPluginDownInfo.full_url)) {
            APLog.e(TAG, "Cannot download down info, info's url is empty!");
            return false;
        }
        if (TextUtils.isEmpty(aPMidasPluginDownInfo.name)) {
            APLog.e(TAG, "Cannot download down info, info's name is empty!");
            return false;
        }
        if (aPMidasPluginDownInfo.name.endsWith(".apk") || aPMidasPluginDownInfo.name.endsWith(".Apk") || aPMidasPluginDownInfo.name.endsWith(".APK")) {
            str = aPMidasPluginDownInfo.name;
        } else {
            str = aPMidasPluginDownInfo.name + ".apk";
        }
        if (isPluginAlreadyExist(this.context, str, aPMidasPluginDownInfo.new_md5_decode, this.saveDir.getAbsolutePath())) {
            APLog.d(TAG, "plugin already test, no need to download! name = " + str);
            return true;
        }
        String str2 = aPMidasPluginDownInfo.full_url;
        APLog.d(TAG, "download single down info! Start to down url = " + str2);
        APLog.d(TAG, "download single down info! Start to down file name = " + str);
        File file = new File(this.saveDir, str);
        if (file.exists()) {
            if (!file.delete()) {
                APLog.e(TAG, "File already exist test, cannot delete old file, file = " + file.getAbsolutePath());
                return false;
            }
            APLog.w(TAG, "download single down info! file name already exist, delete it successfully = " + file.getAbsolutePath());
        }
        InputStream inputStream = null;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            httpURLConnection.setConnectTimeout(45000);
            httpURLConnection.setReadTimeout(45000);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                APLog.e(TAG, "Cannot download file, http code not 200! Code = " + responseCode);
                closeQuietly(null);
                closeQuietly(null);
                return false;
            }
            if (!file.createNewFile()) {
                APLog.e(TAG, "Cannot download file, fail to create file! File = " + file.getAbsolutePath());
                closeQuietly(null);
                closeQuietly(null);
                return false;
            }
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    inputStream = httpURLConnection.getInputStream();
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i16 = inputStream.read(bArr);
                        if (i16 == -1) {
                            fileOutputStream.flush();
                            closeQuietly(inputStream);
                            closeQuietly(fileOutputStream);
                            APLog.d(TAG, "download single down info success! File name = " + str + " About to copy to sdcard!");
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i16);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    closeQuietly(inputStream);
                    closeQuietly(fileOutputStream);
                    throw th;
                }
            } catch (Exception unused) {
                APLog.e(TAG, "download single down info fail! File name = " + str);
                closeQuietly(inputStream);
                closeQuietly(fileOutputStream);
                return false;
            }
        } catch (Exception unused2) {
            fileOutputStream = null;
        } catch (Throwable th7) {
            th = th7;
            fileOutputStream = null;
            closeQuietly(inputStream);
            closeQuietly(fileOutputStream);
            throw th;
        }
    }

    private static boolean isPluginAlreadyExist(Context context, String str, String str2, String str3) {
        APLog.d(TAG, "plugin already exist in midasplugins test, file name = " + str);
        APLog.d(TAG, "plugin already exist in midasplugins test, md5 = " + str2);
        if (TextUtils.isEmpty(str)) {
            APLog.e(TAG, "plugin already exist in midasplugins test error, empty file name!");
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            APLog.e(TAG, "plugin already exist in midasplugins test error, empty md5!");
            return false;
        }
        if (context == null) {
            APLog.e(TAG, "plugin already exist in midasplugins test error, null context!");
            return false;
        }
        if (TextUtils.isEmpty(str3)) {
            APLog.e(TAG, "plugin already exist in midasplugins test error, empty saveDir!");
            return false;
        }
        File pluginPath = APPluginConfig.getPluginPath(context);
        if (pluginPath == null) {
            APLog.e(TAG, "plugin already exist in midasplugins error, cannot get plugin path!");
            return false;
        }
        File file = new File(pluginPath, str);
        if (!file.exists()) {
            APLog.d(TAG, "plugin already exist in midasplugins test, plugin not exist! Name = " + str);
            return false;
        }
        try {
            if (APPluginUtils.checkFileMD5(file.getCanonicalPath(), str2)) {
                APLog.d(TAG, "plugin already exist in midasplugins test, plugin exist & md5 correct!");
                if (APPluginUtils.copyFile(file.getCanonicalPath(), str3, str)) {
                    APLog.d(TAG, "plugin already exist in midasplugins test, plugin exist & md5 correct & copy success!");
                    return true;
                }
                APLog.e(TAG, "plugin already exist in midasplugins test, plugin exist & md5 correct & copy fail!");
            } else {
                APLog.d(TAG, "plugin already exist in midasplugins test, plugin exist & md5 not correct!");
            }
        } catch (IOException e16) {
            APLog.d(TAG, "plugin already exist in midasplugins test error, exception = " + e16);
        }
        APLog.e(TAG, "plugin already exist in midasplugins test, final false!");
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        APLog.d(TAG, "About to enter critical region\uff01");
        synchronized (APMidasPluginDownloadWorker.class) {
            APLog.d(TAG, "Enter critical region\uff01");
            if (this.downListener == null) {
                APLog.e(TAG, "Cannot start plugin down worker, null downListener!");
                return;
            }
            ArrayList<APMidasPluginDownInfo> arrayList = this.downInfos;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (this.context == null) {
                    APLog.e(TAG, "Cannot start plugin down worker, null context!");
                    this.downListener.onDownloadFail(-8);
                    return;
                }
                File file = this.saveDir;
                if (file == null) {
                    APLog.e(TAG, "Cannot start plugin down worker, null save dir!");
                    this.downListener.onDownloadFail(-6);
                    return;
                }
                if (!file.isDirectory()) {
                    APLog.e(TAG, "Cannot start plugin down worker, save dir not directory!");
                    this.downListener.onDownloadFail(-7);
                    return;
                }
                if (APMidasPluginDownloadUtils.checkIniFileExist(this.saveDir)) {
                    APLog.d(TAG, "MidasSign.ini already exists, no need to download again!");
                    this.downListener.onDownloadFail(-2);
                    return;
                }
                APLog.d(TAG, "MidasSign.ini not exists, start to download again!");
                APPluginUtils.clearDirContent(this.saveDir);
                if (!this.saveDir.exists() && !this.saveDir.mkdirs()) {
                    APLog.e(TAG, "Cannot start plugin down worker, save dir not exist and cannot create it!");
                    this.downListener.onDownloadFail(-3);
                    return;
                }
                Iterator<APMidasPluginDownInfo> it = this.downInfos.iterator();
                while (it.hasNext()) {
                    APMidasPluginDownInfo next = it.next();
                    if (!downloadSingleDownInfo(next)) {
                        this.downListener.onDownloadFail(-4);
                        APLog.d(TAG, "File name = " + next.name + " download fail, about to clear download dir!");
                        APPluginUtils.clearDirContent(this.saveDir);
                        return;
                    }
                }
                this.downListener.onDownloadSuccess();
                APLog.d(TAG, "About to leave critical region");
                APLog.d(TAG, "Leave critical region");
                return;
            }
            APLog.e(TAG, "Cannot start plugin down worker, empty down list!");
            this.downListener.onDownloadFail(-5);
        }
    }
}
