package org.chromium.base;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.TransactionTooLargeException;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public class PackageManagerUtils {
    public static final Intent BROWSER_INTENT = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.fromParts("http", "", null));
    private static final String TAG = "PackageManagerUtils";

    public static boolean canResolveActivity(Intent intent, int i16) {
        return !queryIntentActivities(intent, i16).isEmpty();
    }

    public static Intent getQueryInstalledHomeLaunchersIntent() {
        return new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
    }

    private static void handleExpectedExceptionsOrRethrow(RuntimeException runtimeException, Intent intent) {
        if (!(runtimeException instanceof NullPointerException) && !(runtimeException.getCause() instanceof TransactionTooLargeException)) {
            throw runtimeException;
        }
        Log.e(TAG, "Could not resolve Activity for intent " + intent.toString(), (Throwable) runtimeException);
    }

    public static List<ResolveInfo> queryAllLaunchersInfo() {
        return queryIntentActivities(getQueryInstalledHomeLaunchersIntent(), 131072);
    }

    public static List<ResolveInfo> queryAllWebBrowsersInfo() {
        return queryIntentActivities(BROWSER_INTENT, 983040);
    }

    public static List<ResolveInfo> queryIntentActivities(Intent intent, int i16) {
        try {
            StrictModeContext strictModeContextAllowDiskReads = StrictModeContext.allowDiskReads();
            try {
                List<ResolveInfo> listQueryIntentActivities = ContextUtils.getApplicationContext().getPackageManager().queryIntentActivities(intent, i16);
                if (strictModeContextAllowDiskReads != null) {
                    strictModeContextAllowDiskReads.close();
                }
                return listQueryIntentActivities;
            } finally {
            }
        } catch (RuntimeException e16) {
            handleExpectedExceptionsOrRethrow(e16, intent);
            return Collections.emptyList();
        }
    }

    public static ResolveInfo resolveActivity(Intent intent, int i16) {
        try {
            StrictModeContext strictModeContextAllowDiskWrites = StrictModeContext.allowDiskWrites();
            try {
                ResolveInfo resolveInfoResolveActivity = ContextUtils.getApplicationContext().getPackageManager().resolveActivity(intent, i16);
                if (strictModeContextAllowDiskWrites != null) {
                    strictModeContextAllowDiskWrites.close();
                }
                return resolveInfoResolveActivity;
            } finally {
            }
        } catch (RuntimeException e16) {
            handleExpectedExceptionsOrRethrow(e16, intent);
            return null;
        }
    }

    public static ResolveInfo resolveDefaultWebBrowserActivity() {
        return resolveActivity(BROWSER_INTENT, 65536);
    }

    public static boolean canResolveActivity(Intent intent) {
        return canResolveActivity(intent, 0);
    }
}
