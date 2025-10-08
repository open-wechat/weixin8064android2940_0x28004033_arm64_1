package com.google.android.gms.common;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.internal.DialogRedirect;

/* loaded from: classes11.dex */
public final class GooglePlayServicesUtil extends GooglePlayServicesUtilLight {
    public static final String GMS_ERROR_DIALOG = "GooglePlayServicesErrorDialog";

    @Deprecated
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";

    @Deprecated
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";

    private GooglePlayServicesUtil() {
    }

    @Deprecated
    public static Dialog getErrorDialog(int i16, Activity activity, int i17) {
        return getErrorDialog(i16, activity, i17, null);
    }

    @Deprecated
    public static PendingIntent getErrorPendingIntent(int i16, Context context, int i17) {
        return GooglePlayServicesUtilLight.getErrorPendingIntent(i16, context, i17);
    }

    @Deprecated
    public static String getErrorString(int i16) {
        return GooglePlayServicesUtilLight.getErrorString(i16);
    }

    public static Context getRemoteContext(Context context) {
        return GooglePlayServicesUtilLight.getRemoteContext(context);
    }

    public static Resources getRemoteResource(Context context) {
        return GooglePlayServicesUtilLight.getRemoteResource(context);
    }

    @Deprecated
    public static int isGooglePlayServicesAvailable(Context context) {
        return GooglePlayServicesUtilLight.isGooglePlayServicesAvailable(context);
    }

    @Deprecated
    public static boolean isUserRecoverableError(int i16) {
        return GooglePlayServicesUtilLight.isUserRecoverableError(i16);
    }

    @Deprecated
    public static boolean showErrorDialogFragment(int i16, Activity activity, int i17) {
        return showErrorDialogFragment(i16, activity, i17, null);
    }

    @Deprecated
    public static void showErrorNotification(int i16, Context context) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        if (GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(context, i16) || GooglePlayServicesUtilLight.isPlayStorePossiblyUpdating(context, i16)) {
            googleApiAvailability.zza(context);
        } else {
            googleApiAvailability.showErrorNotification(context, i16);
        }
    }

    @Deprecated
    public static Dialog getErrorDialog(int i16, Activity activity, int i17, DialogInterface.OnCancelListener onCancelListener) {
        if (GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(activity, i16)) {
            i16 = 18;
        }
        return GoogleApiAvailability.getInstance().getErrorDialog(activity, i16, i17, onCancelListener);
    }

    @Deprecated
    public static boolean showErrorDialogFragment(int i16, Activity activity, int i17, DialogInterface.OnCancelListener onCancelListener) {
        return showErrorDialogFragment(i16, activity, null, i17, onCancelListener);
    }

    public static boolean showErrorDialogFragment(int i16, Activity activity, Fragment fragment, int i17, DialogInterface.OnCancelListener onCancelListener) {
        if (GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(activity, i16)) {
            i16 = 18;
        }
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        if (fragment == null) {
            return googleApiAvailability.showErrorDialogFragment(activity, i16, i17, onCancelListener);
        }
        Dialog dialogZza = GoogleApiAvailability.zza(activity, i16, DialogRedirect.getInstance(fragment, GoogleApiAvailability.getInstance().getErrorResolutionIntent(activity, i16, "d"), i17), onCancelListener);
        if (dialogZza == null) {
            return false;
        }
        GoogleApiAvailability.zza(activity, dialogZza, GMS_ERROR_DIALOG, onCancelListener);
        return true;
    }
}
