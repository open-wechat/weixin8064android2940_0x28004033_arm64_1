package com.tencent.midas.plugin;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.tencent.midas.comm.APLog;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class APPluginProxyBroadcastReceiver extends BroadcastReceiver {
    public static void sendBroadcastReceiver(Context context, String str, String str2, Intent intent) {
        intent.putExtra(APPluginStatic.PARAM_PLUGIN_NAME, str);
        intent.putExtra(APPluginStatic.PARAM_PLUGIN_RECEIVER_CLASS_NAME, str2);
        try {
            context.sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    private IAPPluginBroadcastReceiver startPluginIfNeccessary(Context context, Intent intent) throws IOException {
        String canonicalPath;
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra(APPluginStatic.PARAM_PLUGIN_NAME);
        String stringExtra2 = intent.getStringExtra(APPluginStatic.PARAM_PLUGIN_RECEIVER_CLASS_NAME);
        if (TextUtils.isEmpty(null)) {
            try {
                canonicalPath = APPluginInstallerAndUpdater.getInstallPath(context, stringExtra).getCanonicalPath();
            } catch (IOException unused) {
            }
        } else {
            canonicalPath = null;
        }
        APLog.i("APPLuginProxyBroadcastReciver", "startPluginIfNeccessary Params:" + stringExtra + ", " + stringExtra2);
        if (stringExtra == null || stringExtra.length() <= 0) {
            return null;
        }
        File file = new File(canonicalPath);
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        ConcurrentHashMap<String, PackageInfo> concurrentHashMap = APPluginStatic.sPackageInfoMap;
        PackageInfo packageInfo = concurrentHashMap.get(canonicalPath);
        if (packageInfo == null) {
            packageInfo = APApkFileParser.getPackageInfo(context, canonicalPath, 1);
            concurrentHashMap.put(canonicalPath, packageInfo);
        }
        PackageInfo packageInfo2 = packageInfo;
        try {
            DexClassLoader orCreateClassLoaderByPath = APPluginLoader.getOrCreateClassLoaderByPath(context, stringExtra, canonicalPath);
            IAPPluginBroadcastReceiver iAPPluginBroadcastReceiver = (IAPPluginBroadcastReceiver) orCreateClassLoaderByPath.loadClass(stringExtra2).newInstance();
            try {
                iAPPluginBroadcastReceiver.IInit(stringExtra, canonicalPath, this, orCreateClassLoaderByPath, packageInfo2, false);
            } catch (Exception unused2) {
            }
            return iAPPluginBroadcastReceiver;
        } catch (Exception unused3) {
            return null;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws IOException {
        IAPPluginBroadcastReceiver iAPPluginBroadcastReceiverStartPluginIfNeccessary = startPluginIfNeccessary(context, intent);
        APLog.i("APPLuginProxyBroadcastReciver", "onReceive startPluginIfNeccessary: " + iAPPluginBroadcastReceiverStartPluginIfNeccessary);
        if (iAPPluginBroadcastReceiverStartPluginIfNeccessary != null) {
            iAPPluginBroadcastReceiverStartPluginIfNeccessary.IOnReceive(context, intent);
        }
    }
}
