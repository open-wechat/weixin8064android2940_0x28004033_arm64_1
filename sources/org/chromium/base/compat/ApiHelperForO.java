package org.chromium.base.compat;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Notification;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.autofill.AutofillManager;
import org.chromium.base.StrictModeContext;

/* loaded from: classes11.dex */
public final class ApiHelperForO {
    private ApiHelperForO() {
    }

    public static void addItem(ClipData clipData, ContentResolver contentResolver, ClipData.Item item) {
        clipData.addItem(contentResolver, item);
    }

    public static boolean areAnimatorsEnabled() {
        return ValueAnimator.areAnimatorsEnabled();
    }

    public static void cancelAutofillSession(Activity activity) {
        AutofillManager autofillManager = (AutofillManager) activity.getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            autofillManager.cancel();
        }
    }

    public static Context createContextForSplit(Context context, String str) {
        StrictModeContext strictModeContextAllowDiskReads = StrictModeContext.allowDiskReads();
        try {
            Context contextCreateContextForSplit = context.createContextForSplit(str);
            if (strictModeContextAllowDiskReads != null) {
                strictModeContextAllowDiskReads.close();
            }
            return contextCreateContextForSplit;
        } catch (Throwable th6) {
            if (strictModeContextAllowDiskReads != null) {
                try {
                    strictModeContextAllowDiskReads.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static String getNotificationChannelId(Notification notification) {
        return notification.getChannelId();
    }

    public static long getTimestamp(ClipDescription clipDescription) {
        return clipDescription.getTimestamp();
    }

    public static boolean isInstantApp(PackageManager packageManager) {
        return packageManager.isInstantApp();
    }

    public static boolean isScreenWideColorGamut(Configuration configuration) {
        return configuration.isScreenWideColorGamut();
    }

    public static boolean isWideColorGamut(Display display) {
        return display.isWideColorGamut();
    }

    public static void notifyValueChangedForAutofill(View view) {
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            autofillManager.notifyValueChanged(view);
        }
    }

    public static void registerDefaultNetworkCallback(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback, Handler handler) {
        connectivityManager.registerDefaultNetworkCallback(networkCallback, handler);
    }

    public static Intent registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i16) {
        return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i16);
    }

    public static Notification.Builder setChannelId(Notification.Builder builder, String str) {
        return builder.setChannelId(str);
    }

    public static void setColorMode(Window window, int i16) {
        window.setColorMode(i16);
    }

    public static void setDefaultFocusHighlightEnabled(View view, boolean z16) {
        view.setDefaultFocusHighlightEnabled(z16);
    }

    public static Notification.Builder setTimeoutAfter(Notification.Builder builder, long j16) {
        return builder.setTimeoutAfter(j16);
    }
}
