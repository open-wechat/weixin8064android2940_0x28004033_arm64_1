package org.chromium.base;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import kotlin.jvm.internal.o;
import org.chromium.base.compat.ApiHelperForP;
import org.chromium.build.BuildConfig;

/* loaded from: classes11.dex */
public class BuildInfo {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_FINGERPRINT_LENGTH = 128;
    private static final String TAG = "BuildInfo";
    private static ApplicationInfo sBrowserApplicationInfo;
    private static PackageInfo sBrowserPackageInfo;
    private static boolean sInitialized;
    public final String abiString;
    public final String androidBuildFingerprint;
    public final String customThemes;
    public final String gmsVersionCode;
    public final String hostPackageLabel;
    public final String hostPackageName;
    public final long hostVersionCode;
    public final String installerPackageName;
    public final boolean isAutomotive;
    public final boolean isTV;
    public final String packageName;
    public final String resourcesVersion;
    public final long versionCode;
    public final String versionName;
    public final int vulkanDeqpLevel;

    public static class Holder {
        private static final BuildInfo INSTANCE = new BuildInfo();

        private Holder() {
        }
    }

    private static String[] getAll() {
        return getInstance().getAllProperties();
    }

    private String[] getAllProperties() {
        String[] strArr = new String[31];
        strArr[0] = Build.BRAND;
        strArr[1] = Build.DEVICE;
        strArr[2] = Build.ID;
        strArr[3] = Build.MANUFACTURER;
        strArr[4] = Build.MODEL;
        int i16 = Build.VERSION.SDK_INT;
        strArr[5] = String.valueOf(i16);
        strArr[6] = Build.TYPE;
        strArr[7] = Build.BOARD;
        strArr[8] = this.hostPackageName;
        strArr[9] = String.valueOf(this.hostVersionCode);
        strArr[10] = this.hostPackageLabel;
        strArr[11] = this.packageName;
        strArr[12] = String.valueOf(this.versionCode);
        strArr[13] = this.versionName;
        strArr[14] = this.androidBuildFingerprint;
        strArr[15] = this.gmsVersionCode;
        strArr[16] = this.installerPackageName;
        strArr[17] = this.abiString;
        strArr[18] = this.customThemes;
        strArr[19] = this.resourcesVersion;
        strArr[20] = String.valueOf(ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion);
        strArr[21] = isDebugAndroid() ? "1" : "0";
        strArr[22] = this.isTV ? "1" : "0";
        strArr[23] = Build.VERSION.INCREMENTAL;
        strArr[24] = Build.HARDWARE;
        strArr[25] = isAtLeastT() ? "1" : "0";
        strArr[26] = this.isAutomotive ? "1" : "0";
        strArr[27] = i16 >= 34 ? "1" : "0";
        strArr[28] = targetsAtLeastU() ? "1" : "0";
        strArr[29] = Build.VERSION.CODENAME;
        strArr[30] = String.valueOf(this.vulkanDeqpLevel);
        return strArr;
    }

    public static BuildInfo getInstance() {
        return BuildConfig.IS_FOR_TEST ? new BuildInfo() : Holder.INSTANCE;
    }

    @Deprecated
    public static boolean isAtLeastT() {
        int i16 = c4.b.f19470a;
        int i17 = Build.VERSION.SDK_INT;
        if (i17 < 33) {
            if (i17 >= 32) {
                String CODENAME = Build.VERSION.CODENAME;
                o.f(CODENAME, "CODENAME");
                if (c4.b.a("Tiramisu", CODENAME)) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean isDebugAndroid() {
        String str = Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }

    public static boolean isDebugAndroidOrApp() {
        return isDebugAndroid() || isDebugApp();
    }

    public static boolean isDebugApp() {
        return (ContextUtils.getApplicationContext().getApplicationInfo().flags & 2) != 0;
    }

    private static String nullToEmpty(CharSequence charSequence) {
        return charSequence == null ? "" : charSequence.toString();
    }

    public static long packageVersionCode(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? ApiHelperForP.getLongVersionCode(packageInfo) : packageInfo.versionCode;
    }

    public static void setBrowserPackageInfo(PackageInfo packageInfo) {
        sBrowserPackageInfo = packageInfo;
    }

    @Deprecated
    public static boolean targetsAtLeastT() {
        return ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion >= 33;
    }

    public static boolean targetsAtLeastU() {
        return ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion >= 34;
    }

    public ApplicationInfo getBrowserApplicationInfo() {
        return sBrowserApplicationInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private BuildInfo() {
        /*
            Method dump skipped, instructions count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.base.BuildInfo.<init>():void");
    }
}
