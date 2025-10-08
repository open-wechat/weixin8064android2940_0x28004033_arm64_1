package com.tencent.midas.plugin;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.midas.comm.APLog;
import java.io.File;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class APPluginChecker {
    private static final String TAG = "APPluginChecker";

    private static boolean isAllPluginValid(File file) {
        File file2;
        if (file == null) {
            APLog.e(TAG, "Cannot check all plugin valid, pluginPath is null!");
            return false;
        }
        APLog.d(TAG, "Check all plugin valid, parameter ok!");
        try {
            file2 = new File(file.getCanonicalPath() + File.separator + APPluginConfig.SIGN_FILE_NAME);
        } catch (Exception unused) {
        }
        if (!file2.exists()) {
            APLog.e(TAG, "Check all plugin valid, sign file is not found");
            return false;
        }
        APLog.d(TAG, "Check all plugin valid, sign file exist!");
        HashMap map = new HashMap();
        APPluginUtils.readSingInfo(map, file2);
        int i16 = 0;
        for (File file3 : file.listFiles()) {
            String name = file3.getName();
            APLog.d(TAG, "Check all plugin valid, current check file = " + name);
            if (name.startsWith("MidasSign") || !name.startsWith("Midas")) {
                APLog.d(TAG, "Check all plugin valid, ignore = " + name);
            } else {
                String str = (String) map.get(name.split("\\_")[0]);
                if (!TextUtils.isEmpty(str)) {
                    if (APPluginUtils.checkFileMD5(file3.getCanonicalPath(), str)) {
                        i16++;
                        APLog.d(TAG, "Check all plugin valid, current check file = " + name + ", MD5 OK");
                    } else {
                        APLog.d(TAG, "Check all plugin valid, current check file = " + name + ", MD5 not OK");
                        file3.delete();
                    }
                }
            }
        }
        if (i16 != map.size() || i16 < 2) {
            APLog.e(TAG, "Check all plugin valid, all valid file num = " + i16 + ", but sign file size = " + map.size() + ", check fail!");
            return false;
        }
        APLog.d(TAG, "Check all plugin valid, all valid file num = " + i16 + ", sign file size = " + map.size() + ", check success!");
        return true;
    }

    public static boolean isPluginExists(Context context) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(APPluginConfig.getPluginPath(context));
        sb6.append(File.separator);
        sb6.append(APPluginConfig.SIGN_FILE_NAME);
        return new File(sb6.toString()).exists();
    }

    public static boolean isPluginValid(Context context) {
        APLog.d(TAG, "Calling into isPluginValid " + Thread.currentThread().getStackTrace()[3].toString());
        return isAllPluginValid(APPluginConfig.getPluginPath(context));
    }

    public static boolean isPluginValid(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            APLog.e(TAG, "Cannot check plugin valid, pluginPath is null!");
            return false;
        }
        APLog.d(TAG, "Check plugin valid, parameter ok!");
        if (!APPluginUtils.checkFileMD5(str, str2)) {
            return false;
        }
        File file = new File(new File(str.substring(0, str.lastIndexOf("/"))).getCanonicalPath() + File.separator + APPluginConfig.SIGN_FILE_NAME);
        if (!file.exists()) {
            APLog.e(TAG, "Check plugin valid, sign file is not found");
            return false;
        }
        APLog.d(TAG, "Check plugin valid, sign file exist!");
        HashMap map = new HashMap();
        APPluginUtils.readSingInfo(map, file);
        String name = new File(str).getName();
        APLog.d(TAG, "Check plugin valid, current check file = " + name);
        if (str2.equals((String) map.get(name.split("\\_")[0]))) {
            APLog.d(TAG, "Check plugin valid, current check file = " + name + ", MD5 OK");
            return true;
        }
        APLog.d(TAG, "Check plugin valid, current check file = " + name + ", MD5 not OK");
        return false;
    }
}
