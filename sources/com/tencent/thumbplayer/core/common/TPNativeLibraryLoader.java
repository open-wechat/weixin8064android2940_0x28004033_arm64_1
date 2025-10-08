package com.tencent.thumbplayer.core.common;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class TPNativeLibraryLoader {
    private static final String DEFAULT_LIB_PLAYER_CORE_VERSION = "2.33.0.1025.wechat";
    private static final String MAIN_PLAYER_CORE_VERSION = "2.33.0";
    private static boolean mIsLibLoaded = false;
    private static Object mIsLibLoadedLock = new Object();
    private static final boolean mIsNeedLoadThirdPartiesAndFFmpeg = true;
    private static final String mLibFFmpegPrefix = "xffmpeg";
    private static ITPNativeLibraryExternalLoader mLibLoader = null;
    private static final boolean mLibNameHasArchSuffix = false;
    private static final String mLibPlayerCorePrefix = "TPCore-master";
    private static final String mLibThirdPartiesPrefix = "TPThirdParties-master";
    private static final boolean mLibXFFmpegEnabled = true;
    private static final int mPlayerCoreSupportMinAndroidAPILevel = 14;
    private byte _hellAccFlag_;

    private static native String _getPlayerCoreVersion();

    public static String getLibVersion() {
        return getPlayerCoreVersion();
    }

    public static String getPlayerCoreVersion() {
        try {
            return _getPlayerCoreVersion();
        } catch (Throwable unused) {
            TPNativeLog.printLog(2, "getPlayerCoreVersion: *.so is not loaded yet, return the hard-coded version number:2.33.0.1025.wechat");
            return DEFAULT_LIB_PLAYER_CORE_VERSION;
        }
    }

    public static boolean isLibLoaded() {
        return mIsLibLoaded;
    }

    public static boolean isLibLoadedAndTryToLoad() {
        boolean z16;
        try {
            loadLibIfNeeded(null);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, "TPNativeLibraryLoader isLibLoaded error:" + th6.getMessage());
        }
        synchronized (mIsLibLoadedLock) {
            z16 = mIsLibLoaded;
        }
        return z16;
    }

    private static boolean isMatchJavaAndPlayerCore(String str, String str2) {
        TPNativeLog.printLog(2, "javaVersion:" + str + ", coreVersion:" + str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        if (strArrSplit.length < 3 || strArrSplit2.length < 3) {
            return false;
        }
        for (int i16 = 0; i16 < 3; i16++) {
            if (!strArrSplit[i16].matches(strArrSplit2[i16])) {
                return false;
            }
        }
        return true;
    }

    private static boolean loadLib(Context context) {
        TPNativeLog.printLog(2, "loadLib cpu arch:" + TPSystemInfo.getCpuArchitecture());
        if (TPSystemInfo.getApiLevel() < 14) {
            TPNativeLog.printLog(3, "so load failed, current api level " + TPSystemInfo.getApiLevel() + " is less than 14");
            return false;
        }
        if (TPSystemInfo.getCpuArchitecture() == 3 || TPSystemInfo.getCpuArchitecture() == 4 || TPSystemInfo.getCpuArchitecture() == 0) {
            return false;
        }
        ITPNativeLibraryExternalLoader iTPNativeLibraryExternalLoader = mLibLoader;
        if (!(iTPNativeLibraryExternalLoader != null ? iTPNativeLibraryExternalLoader.loadLib(mLibThirdPartiesPrefix, DEFAULT_LIB_PLAYER_CORE_VERSION) : loadLibDefault(mLibThirdPartiesPrefix, context))) {
            TPNativeLog.printLog(4, "Failed to load TPThirdParties-master");
            return false;
        }
        ITPNativeLibraryExternalLoader iTPNativeLibraryExternalLoader2 = mLibLoader;
        if (!(iTPNativeLibraryExternalLoader2 != null ? iTPNativeLibraryExternalLoader2.loadLib(mLibFFmpegPrefix, DEFAULT_LIB_PLAYER_CORE_VERSION) : loadLibDefault(mLibFFmpegPrefix, context))) {
            TPNativeLog.printLog(4, "Failed to load xffmpeg");
            return false;
        }
        ITPNativeLibraryExternalLoader iTPNativeLibraryExternalLoader3 = mLibLoader;
        boolean zLoadLib = iTPNativeLibraryExternalLoader3 != null ? iTPNativeLibraryExternalLoader3.loadLib(mLibPlayerCorePrefix, DEFAULT_LIB_PLAYER_CORE_VERSION) : loadLibDefault(mLibPlayerCorePrefix, context);
        if (zLoadLib) {
            String playerCoreVersion = getPlayerCoreVersion();
            boolean zIsMatchJavaAndPlayerCore = isMatchJavaAndPlayerCore(MAIN_PLAYER_CORE_VERSION, playerCoreVersion);
            if (!zIsMatchJavaAndPlayerCore) {
                TPNativeLog.printLog(4, "nativePlayerCoreVer(" + playerCoreVersion + ") doesn't match javaPlayerCoreVer:(2.33.0)");
            }
            zLoadLib = zIsMatchJavaAndPlayerCore;
        }
        if (zLoadLib) {
            TPNativeLog.printLog(2, "Native libs loaded successfully");
        } else {
            TPNativeLog.printLog(4, "Failed to load native libs");
        }
        return zLoadLib;
    }

    private static boolean loadLibDefault(String str, Context context) {
        boolean zLoad = false;
        try {
            TPNativeLog.printLog(2, "loadLibDefault loading " + str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/thumbplayer/core/common/TPNativeLibraryLoader", "loadLibDefault", "(Ljava/lang/String;Landroid/content/Context;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            a.f(obj, "com/tencent/thumbplayer/core/common/TPNativeLibraryLoader", "loadLibDefault", "(Ljava/lang/String;Landroid/content/Context;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            zLoad = true;
            TPNativeLog.printLog(2, "loadLibDefault " + str + " loaded successfully");
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, "loadLibDefault failed to load " + str + "," + th6.getMessage());
        }
        if (!zLoad && context != null && TPSystemInfo.getCpuArchitecture() >= 6) {
            try {
                TPNativeLog.printLog(2, "loadLibDefault try to load " + str + " from APK");
                zLoad = TPLoadLibFromApk.load(str, TPNativeLibraryLoader.class.getClassLoader(), context);
                if (zLoad) {
                    TPNativeLog.printLog(2, "loadLibDefault loaded " + str + " from APK successfully");
                } else {
                    TPNativeLog.printLog(4, "loadLibDefault loaded " + str + " from APK failed");
                }
            } catch (Throwable th7) {
                TPNativeLog.printLog(4, "loadLibDefault loaded " + str + " from APK failed," + th7.getMessage());
            }
        }
        return zLoad;
    }

    public static void loadLibIfNeeded(Context context) {
        synchronized (mIsLibLoadedLock) {
            if (!mIsLibLoaded) {
                boolean zLoadLib = loadLib(context);
                mIsLibLoaded = zLoadLib;
                if (zLoadLib) {
                    TPNativeLog.printLog(2, "TPNativeLibraryLoader load lib successfully");
                } else {
                    TPNativeLog.printLog(2, "TPNativeLibraryLoader load lib failed");
                }
            }
            if (!mIsLibLoaded) {
                throw new UnsupportedOperationException("Failed to load native library");
            }
        }
    }

    public static void setLibLoader(ITPNativeLibraryExternalLoader iTPNativeLibraryExternalLoader) {
        mLibLoader = iTPNativeLibraryExternalLoader;
    }
}
