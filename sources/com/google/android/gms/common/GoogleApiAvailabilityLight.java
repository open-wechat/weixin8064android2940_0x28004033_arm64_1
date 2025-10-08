package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.common.internal.GmsIntents;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;

/* loaded from: classes11.dex */
public class GoogleApiAvailabilityLight {
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
    public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    private static final GoogleApiAvailabilityLight zzaw = new GoogleApiAvailabilityLight();

    public static GoogleApiAvailabilityLight getInstance() {
        return zzaw;
    }

    private static String zza(Context context, String str) {
        StringBuilder sb6 = new StringBuilder("gcore_");
        sb6.append(GOOGLE_PLAY_SERVICES_VERSION_CODE);
        sb6.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb6.append(str);
        }
        sb6.append("-");
        if (context != null) {
            sb6.append(context.getPackageName());
        }
        sb6.append("-");
        if (context != null) {
            try {
                sb6.append(Wrappers.packageManager(context).getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return sb6.toString();
    }

    public void cancelAvailabilityErrorNotifications(Context context) {
        GooglePlayServicesUtilLight.cancelAvailabilityErrorNotifications(context);
    }

    public int getApkVersion(Context context) {
        return GooglePlayServicesUtilLight.getApkVersion(context);
    }

    public int getClientVersion(Context context) {
        return GooglePlayServicesUtilLight.getClientVersion(context);
    }

    @Deprecated
    public Intent getErrorResolutionIntent(int i16) {
        return getErrorResolutionIntent(null, i16, null);
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context, int i16, int i17) {
        return getErrorResolutionPendingIntent(context, i16, i17, null);
    }

    public String getErrorString(int i16) {
        return GooglePlayServicesUtilLight.getErrorString(i16);
    }

    public int isGooglePlayServicesAvailable(Context context) {
        return isGooglePlayServicesAvailable(context, GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    public boolean isPlayServicesPossiblyUpdating(Context context, int i16) {
        return GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(context, i16);
    }

    public boolean isPlayStorePossiblyUpdating(Context context, int i16) {
        return GooglePlayServicesUtilLight.isPlayStorePossiblyUpdating(context, i16);
    }

    public boolean isUninstalledAppPossiblyUpdating(Context context, String str) {
        return GooglePlayServicesUtilLight.isUninstalledAppPossiblyUpdating(context, str);
    }

    public boolean isUserResolvableError(int i16) {
        return GooglePlayServicesUtilLight.isUserRecoverableError(i16);
    }

    public void verifyGooglePlayServicesIsAvailable(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        GooglePlayServicesUtilLight.ensurePlayServicesAvailable(context);
    }

    public Intent getErrorResolutionIntent(Context context, int i16, String str) {
        if (i16 == 1 || i16 == 2) {
            return (context == null || !DeviceProperties.isWearableWithoutPlayStore(context)) ? GmsIntents.createPlayStoreIntent("com.google.android.gms", zza(context, str)) : GmsIntents.createAndroidWearUpdateIntent();
        }
        if (i16 != 3) {
            return null;
        }
        return GmsIntents.createSettingsIntent("com.google.android.gms");
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context, int i16, int i17, String str) {
        Intent errorResolutionIntent = getErrorResolutionIntent(context, i16, str);
        if (errorResolutionIntent == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i17, errorResolutionIntent, 134217728);
    }

    public int isGooglePlayServicesAvailable(Context context, int i16) {
        int iIsGooglePlayServicesAvailable = GooglePlayServicesUtilLight.isGooglePlayServicesAvailable(context, i16);
        if (GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(context, iIsGooglePlayServicesAvailable)) {
            return 18;
        }
        return iIsGooglePlayServicesAvailable;
    }

    public void verifyGooglePlayServicesIsAvailable(Context context, int i16) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        GooglePlayServicesUtilLight.ensurePlayServicesAvailable(context, i16);
    }
}
