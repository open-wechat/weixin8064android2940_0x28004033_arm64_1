package org.chromium.base.compat;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.net.ConnectivityManager;
import android.os.Process;
import android.security.NetworkSecurityPolicy;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;

/* loaded from: classes12.dex */
public final class ApiHelperForN {
    private ApiHelperForN() {
    }

    public static int getRestrictBackgroundStatus(ConnectivityManager connectivityManager) {
        return connectivityManager.getRestrictBackgroundStatus();
    }

    public static long getStartUptimeMillis() {
        return Process.getStartUptimeMillis();
    }

    public static boolean isCleartextTrafficPermitted(String str) {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    public static PointerIcon onResolvePointerIcon(View view, MotionEvent motionEvent, int i16) {
        return view.onResolvePointerIcon(motionEvent, i16);
    }

    public static void setCryptoInfoPattern(MediaCodec.CryptoInfo cryptoInfo, int i16, int i17) {
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(i16, i17));
    }

    public static void setVrModeEnabled(Activity activity, boolean z16, ComponentName componentName) throws PackageManager.NameNotFoundException {
        activity.setVrModeEnabled(z16, componentName);
    }

    public static boolean startDragAndDrop(View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, Object obj, int i16) {
        return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i16);
    }
}
