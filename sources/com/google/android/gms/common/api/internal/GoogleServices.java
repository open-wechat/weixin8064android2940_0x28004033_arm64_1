package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.R;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.MetadataValueReader;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;

@Deprecated
/* loaded from: classes11.dex */
public final class GoogleServices {
    private static final Object sLock = new Object();
    private static GoogleServices zzku;
    private final String zzkv;
    private final Status zzkw;
    private final boolean zzkx;
    private final boolean zzky;

    public GoogleServices(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
        boolean z16 = true;
        if (identifier != 0) {
            boolean z17 = resources.getInteger(identifier) != 0;
            this.zzky = !z17;
            z16 = z17;
        } else {
            this.zzky = false;
        }
        this.zzkx = z16;
        String googleAppId = MetadataValueReader.getGoogleAppId(context);
        googleAppId = googleAppId == null ? new StringResourceValueReader(context).getString("google_app_id") : googleAppId;
        if (TextUtils.isEmpty(googleAppId)) {
            this.zzkw = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
            this.zzkv = null;
        } else {
            this.zzkv = googleAppId;
            this.zzkw = Status.RESULT_SUCCESS;
        }
    }

    private static GoogleServices checkInitialized(String str) {
        GoogleServices googleServices;
        synchronized (sLock) {
            googleServices = zzku;
            if (googleServices == null) {
                StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 34);
                sb6.append("Initialize must be called before ");
                sb6.append(str);
                sb6.append(".");
                throw new IllegalStateException(sb6.toString());
            }
        }
        return googleServices;
    }

    public static void clearInstanceForTest() {
        synchronized (sLock) {
            zzku = null;
        }
    }

    public static String getGoogleAppId() {
        return checkInitialized("getGoogleAppId").zzkv;
    }

    public static Status initialize(Context context) {
        Status status;
        Preconditions.checkNotNull(context, "Context must not be null.");
        synchronized (sLock) {
            if (zzku == null) {
                zzku = new GoogleServices(context);
            }
            status = zzku.zzkw;
        }
        return status;
    }

    public static boolean isMeasurementEnabled() {
        GoogleServices googleServicesCheckInitialized = checkInitialized("isMeasurementEnabled");
        return googleServicesCheckInitialized.zzkw.isSuccess() && googleServicesCheckInitialized.zzkx;
    }

    public static boolean isMeasurementExplicitlyDisabled() {
        return checkInitialized("isMeasurementExplicitlyDisabled").zzky;
    }

    public final Status checkGoogleAppId(String str) {
        String str2 = this.zzkv;
        if (str2 == null || str2.equals(str)) {
            return Status.RESULT_SUCCESS;
        }
        String str3 = this.zzkv;
        StringBuilder sb6 = new StringBuilder(String.valueOf(str3).length() + 97);
        sb6.append("Initialize was called with two different Google App IDs.  Only the first app ID will be used: '");
        sb6.append(str3);
        sb6.append("'.");
        return new Status(10, sb6.toString());
    }

    public GoogleServices(String str, boolean z16) {
        this.zzkv = str;
        this.zzkw = Status.RESULT_SUCCESS;
        this.zzkx = z16;
        this.zzky = !z16;
    }

    public static Status initialize(Context context, String str, boolean z16) {
        Preconditions.checkNotNull(context, "Context must not be null.");
        Preconditions.checkNotEmpty(str, "App ID must be nonempty.");
        synchronized (sLock) {
            GoogleServices googleServices = zzku;
            if (googleServices != null) {
                return googleServices.checkGoogleAppId(str);
            }
            GoogleServices googleServices2 = new GoogleServices(str, z16);
            zzku = googleServices2;
            return googleServices2.zzkw;
        }
    }
}
