package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.base.R;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import t0.n;

/* loaded from: classes11.dex */
public final class ConnectionErrorMessages {
    private static final n zzse = new n();

    private ConnectionErrorMessages() {
    }

    public static String getAppName(Context context) {
        String packageName = context.getPackageName();
        try {
            return Wrappers.packageManager(context).getApplicationLabel(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String getDefaultNotificationChannelName(Context context) {
        return context.getResources().getString(R.string.common_google_play_services_notification_channel_name);
    }

    public static String getErrorDialogButtonMessage(Context context, int i16) {
        return context.getResources().getString(i16 != 1 ? i16 != 2 ? i16 != 3 ? android.R.string.ok : R.string.common_google_play_services_enable_button : R.string.common_google_play_services_update_button : R.string.common_google_play_services_install_button);
    }

    public static String getErrorMessage(Context context, int i16) {
        Resources resources = context.getResources();
        String appName = getAppName(context);
        if (i16 == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, appName);
        }
        if (i16 == 2) {
            return DeviceProperties.isWearableWithoutPlayStore(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, appName);
        }
        if (i16 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, appName);
        }
        if (i16 == 5) {
            return zza(context, "common_google_play_services_invalid_account_text", appName);
        }
        if (i16 == 7) {
            return zza(context, "common_google_play_services_network_error_text", appName);
        }
        if (i16 == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, appName);
        }
        if (i16 == 20) {
            return zza(context, "common_google_play_services_restricted_profile_text", appName);
        }
        switch (i16) {
            case 16:
                return zza(context, "common_google_play_services_api_unavailable_text", appName);
            case 17:
                return zza(context, "common_google_play_services_sign_in_failed_text", appName);
            case 18:
                return resources.getString(R.string.common_google_play_services_updating_text, appName);
            default:
                return resources.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue, appName);
        }
    }

    public static String getErrorNotificationMessage(Context context, int i16) {
        return i16 == 6 ? zza(context, "common_google_play_services_resolution_required_text", getAppName(context)) : getErrorMessage(context, i16);
    }

    public static String getErrorNotificationTitle(Context context, int i16) {
        String strZzb = i16 == 6 ? zzb(context, "common_google_play_services_resolution_required_title") : getErrorTitle(context, i16);
        return strZzb == null ? context.getResources().getString(R.string.common_google_play_services_notification_ticker) : strZzb;
    }

    public static String getErrorTitle(Context context, int i16) {
        Resources resources = context.getResources();
        if (i16 == 1) {
            return resources.getString(R.string.common_google_play_services_install_title);
        }
        if (i16 == 2) {
            return resources.getString(R.string.common_google_play_services_update_title);
        }
        if (i16 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_title);
        }
        if (i16 == 5) {
            return zzb(context, "common_google_play_services_invalid_account_title");
        }
        if (i16 == 7) {
            return zzb(context, "common_google_play_services_network_error_title");
        }
        if (i16 == 17) {
            return zzb(context, "common_google_play_services_sign_in_failed_title");
        }
        if (i16 != 20) {
            return null;
        }
        return zzb(context, "common_google_play_services_restricted_profile_title");
    }

    private static String zza(Context context, String str, String str2) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        String strZzb = zzb(context, str);
        if (strZzb == null) {
            strZzb = resources.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strZzb, str2);
    }

    private static String zzb(Context context, String str) {
        n nVar = zzse;
        synchronized (nVar) {
            String str2 = (String) nVar.getOrDefault(str, null);
            if (str2 != null) {
                return str2;
            }
            Resources remoteResource = GooglePlayServicesUtil.getRemoteResource(context);
            if (remoteResource == null) {
                return null;
            }
            int identifier = remoteResource.getIdentifier(str, "string", "com.google.android.gms");
            if (identifier == 0) {
                String strValueOf = String.valueOf(str);
                if (strValueOf.length() != 0) {
                    "Missing resource: ".concat(strValueOf);
                }
                return null;
            }
            String string = remoteResource.getString(identifier);
            if (!TextUtils.isEmpty(string)) {
                nVar.put(str, string);
                return string;
            }
            String strValueOf2 = String.valueOf(str);
            if (strValueOf2.length() != 0) {
                "Got empty resource: ".concat(strValueOf2);
            }
            return null;
        }
    }
}
