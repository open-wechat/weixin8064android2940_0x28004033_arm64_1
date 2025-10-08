package com.tencent.liteav.base.system;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.Debug;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.r;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@JNINamespace("liteav")
/* loaded from: classes14.dex */
public class LiteavSystemInfo {
    private static final int APP_SYSTEM_METHOD_DEFAULT_GET_INTERVAL_MS = 1000;
    private static final String EXT_KEY_APP_BACKGROUND = "isAppBackground";
    private static final String EXT_KEY_APP_NAME = "appName";
    private static final String EXT_KEY_APP_PACKAGE_NAME = "appPackageName";
    private static final String EXT_KEY_APP_VERSION = "appVersion";
    private static final String EXT_KEY_BUILD_BOARD = "buildBoard";
    private static final String EXT_KEY_BUILD_BRAND = "buildBrand";
    private static final String EXT_KEY_BUILD_HARDWARE = "buildHardware";
    private static final String EXT_KEY_BUILD_MANUFACTURER = "buildManufacturer";
    private static final String EXT_KEY_BUILD_MODEL = "buildModel";
    private static final String EXT_KEY_BUILD_VERSION = "buildVersion";
    private static final String EXT_KEY_BUILD_VERSION_INT = "buildVersionInt";
    private static final int GET_APP_MEMORY_INTERVAL_MS = 15000;
    private static final int NETWORK_TYPE_2G = 4;
    private static final int NETWORK_TYPE_3G = 3;
    private static final int NETWORK_TYPE_4G = 2;
    private static final int NETWORK_TYPE_5G = 6;
    private static final int NETWORK_TYPE_UNKNOWN = 0;
    private static final int NETWORK_TYPE_WIFI = 1;
    private static final int NETWORK_TYPE_WIRED = 5;
    private static final String TAG = "LiteavBaseSystemInfo";
    private static final r<String> sModel = new r<>(j.a());
    private static final r<String> sBrand = new r<>(k.a());
    private static final r<String> sManufacturer = new r<>(l.a());
    private static final r<String> sHardware = new r<>(m.a());
    private static final r<String> sSystemOSVersion = new r<>(n.a());
    private static final r<Integer> sSystemOSVersionInt = new r<>(o.a());
    private static final r<String> sBoard = new r<>(p.a());
    private static final r<String> sAppPackageName = new r<>(d.a());
    private static final r<String> sAppName = new r<>(e.a());
    private static final r<String> sAppVersion = new r<>(f.a());
    private static final r<String> sUUID = new r<>(g.a());
    private static final r<String[]> sCpuABIs = new r<>(h.a());
    private static AtomicBoolean sIsGettingMemoryUsage = new AtomicBoolean(false);
    private static AtomicInteger sLastMemoryUsage = new AtomicInteger(0);
    private static final com.tencent.liteav.base.b.a sMemoryUsageThrottler = new com.tencent.liteav.base.b.a(15000);
    private static int sLastNetworkType = 0;
    private static final com.tencent.liteav.base.b.a sNetworkTypeThrottler = new com.tencent.liteav.base.b.a(1000);
    private static int sLastGateway = 0;
    private static final com.tencent.liteav.base.b.a sGatewayThrottler = new com.tencent.liteav.base.b.a(1000);
    private static boolean sLastMicPermission = false;
    private static final com.tencent.liteav.base.b.a sMicPermissionThrottler = new com.tencent.liteav.base.b.a(1000);

    public static synchronized int getAppBackgroundState() {
        return com.tencent.liteav.base.util.i.a().b() ? 1 : 0;
    }

    public static synchronized int getAppMemoryUsage() {
        if (sMemoryUsageThrottler.a()) {
            getAppMemoryUsageFromSystem();
        }
        return sLastMemoryUsage.get();
    }

    private static void getAppMemoryUsageFromSystem() {
        if (sIsGettingMemoryUsage.get()) {
            return;
        }
        sIsGettingMemoryUsage.set(true);
        AsyncTask.execute(c.a());
    }

    public static String getAppName() {
        return sAppName.a();
    }

    public static String getAppPackageName() {
        return sAppPackageName.a();
    }

    public static synchronized int getAppThreadSize() {
        ThreadGroup threadGroup;
        threadGroup = Thread.currentThread().getThreadGroup();
        while (threadGroup.getParent() != null) {
            threadGroup = threadGroup.getParent();
        }
        return threadGroup.activeCount();
    }

    public static String getAppVersion() {
        return sAppVersion.a();
    }

    public static synchronized boolean getAudioRecordPermission() {
        if (sMicPermissionThrottler.a()) {
            sLastMicPermission = getAudioRecordPermissionFromSystem();
        }
        return sLastMicPermission;
    }

    private static boolean getAudioRecordPermissionFromSystem() {
        Context applicationContext = ContextUtils.getApplicationContext();
        return applicationContext != null && applicationContext.checkPermission("android.permission.RECORD_AUDIO", Process.myPid(), Process.myUid()) == 0;
    }

    public static String getBoard() {
        return sBoard.a();
    }

    public static String getBrand() {
        return sBrand.a();
    }

    public static String getDeviceUuid() {
        return sUUID.a();
    }

    public static synchronized int getGateway() {
        if (sGatewayThrottler.a()) {
            sLastGateway = getGatewayFromSystem();
        }
        return sLastGateway;
    }

    private static int getGatewayFromSystem() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return 0;
        }
        try {
            return ((WifiManager) applicationContext.getSystemService("wifi")).getDhcpInfo().gateway;
        } catch (Throwable th6) {
            Log.e(TAG, "getGateway error " + th6.getMessage(), new Object[0]);
            return 0;
        }
    }

    public static String getHardware() {
        return sHardware.a();
    }

    public static String getManufacturer() {
        return sManufacturer.a();
    }

    public static String getModel() {
        return sModel.a();
    }

    public static synchronized int getNetworkType() {
        if (sNetworkTypeThrottler.a()) {
            sLastNetworkType = getNetworkTypeFromSystem();
        }
        return sLastNetworkType;
    }

    private static int getNetworkTypeFromSystem() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null || (connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity")) == null) {
            return 0;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return 0;
        }
        if (activeNetworkInfo.getType() == 9) {
            return 5;
        }
        if (activeNetworkInfo.getType() == 1) {
            return 1;
        }
        if (activeNetworkInfo.getType() != 0) {
            return 0;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone");
            if (telephonyManager == null) {
                return 0;
            }
            int networkType = telephonyManager.getNetworkType();
            switch (networkType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    break;
                case 13:
                    break;
                default:
                    if (getSystemOSVersionInt() < 29 || networkType != 20) {
                    }
                    break;
            }
            return 0;
        } catch (Exception unused2) {
        }
        return 2;
    }

    public static synchronized String getProperty(String str) {
        String property;
        try {
            property = System.getProperty(str);
        } catch (Throwable th6) {
            th = th6;
            property = null;
        }
        try {
            Log.i(TAG, "Get " + str + " property is " + property, new Object[0]);
        } catch (Throwable th7) {
            th = th7;
            Log.e(TAG, "Get property failed. ".concat(String.valueOf(th)), new Object[0]);
            return property;
        }
        return property;
    }

    public static int[] getScreenSizeInPixels() {
        int[] iArr = {0, 0};
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            Log.e(TAG, "Context is null.", new Object[0]);
            return iArr;
        }
        try {
            WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
            if (windowManager == null) {
                Log.e(TAG, "WindowManager is null.", new Object[0]);
                return iArr;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            iArr[0] = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            iArr[1] = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            return iArr;
        } catch (Throwable th6) {
            Log.e(TAG, "Get display from window service failed. ".concat(String.valueOf(th6)), new Object[0]);
            return iArr;
        }
    }

    public static String[] getSupportABIs() {
        return sCpuABIs.a();
    }

    public static String getSystemOSVersion() {
        return sSystemOSVersion.a();
    }

    public static int getSystemOSVersionInt() {
        return sSystemOSVersionInt.a().intValue();
    }

    public static synchronized String getSystemProperty(String str) {
        String str2;
        str2 = null;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (objInvoke != null) {
                String str3 = (String) objInvoke;
                try {
                    Log.i(TAG, "Get " + str + " property is " + str3, new Object[0]);
                    str2 = str3;
                } catch (Throwable th6) {
                    th = th6;
                    str2 = str3;
                    Log.e(TAG, "Get system property failed. ".concat(String.valueOf(th)), new Object[0]);
                    return str2;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
        return str2;
    }

    public static /* synthetic */ void lambda$getAppMemoryUsageFromSystem$9() {
        int totalPss;
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            totalPss = memoryInfo.getTotalPss();
        } catch (Exception e16) {
            Log.e(TAG, "Get App memory usage failed." + e16.getMessage(), new Object[0]);
            totalPss = 0;
        }
        sLastMemoryUsage.set(totalPss / 1024);
        sIsGettingMemoryUsage.set(false);
    }

    public static synchronized void listenAppBackgroundState() {
        com.tencent.liteav.base.util.i.a().a(i.a());
    }

    private static native void nativeOnAppBackgroundStateChanged(int i16);

    public static void onAppBackgroundStateChanged(boolean z16) {
        nativeOnAppBackgroundStateChanged(z16 ? 1 : 0);
    }

    public static boolean setExtID(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            str.getClass();
            switch (str) {
                case "isAppBackground":
                    try {
                        com.tencent.liteav.base.util.i.a(Integer.parseInt(str2) == 1);
                        return true;
                    } catch (Exception e16) {
                        Log.e(TAG, "set app background state failed. ".concat(String.valueOf(e16)), new Object[0]);
                        break;
                    }
                case "buildVersion":
                    sSystemOSVersion.a(str2);
                    return true;
                case "appName":
                    sAppName.a(str2);
                    return true;
                case "buildManufacturer":
                    sManufacturer.a(str2);
                    return true;
                case "buildBoard":
                    sBoard.a(str2);
                    return true;
                case "buildBrand":
                    sBrand.a(str2);
                    return true;
                case "buildModel":
                    sModel.a(str2);
                    return true;
                case "appPackageName":
                    sAppPackageName.a(str2);
                    return true;
                case "buildHardware":
                    sHardware.a(str2);
                    return true;
                case "buildVersionInt":
                    try {
                        sSystemOSVersionInt.a(Integer.valueOf(Integer.parseInt(str2)));
                    } catch (Exception unused) {
                    }
                    return true;
                case "appVersion":
                    sAppVersion.a(str2);
                    return true;
                default:
                    return false;
            }
        }
        return false;
    }
}
