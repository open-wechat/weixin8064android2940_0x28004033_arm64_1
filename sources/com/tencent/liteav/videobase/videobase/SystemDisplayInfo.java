package com.tencent.liteav.videobase.videobase;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.k;
import com.tencent.tavkit.component.TAVExporter;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
public class SystemDisplayInfo {
    private static final String TAG = "SystemDisplayInfo";

    private static Display getDefaultDisplayByWindowManager() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            LiteavLog.e(TAG, "context is null.");
            return null;
        }
        try {
            return ((WindowManager) applicationContext.getSystemService("window")).getDefaultDisplay();
        } catch (Throwable th6) {
            LiteavLog.e(TAG, "error getting display from window service.", th6);
            return null;
        }
    }

    public static Display getDisplay() {
        if (nativeGetDisplayRotationObtainMethod() == 0) {
            Display displayByDisplayManager = getDisplayByDisplayManager();
            return displayByDisplayManager != null ? displayByDisplayManager : getDefaultDisplayByWindowManager();
        }
        Display defaultDisplayByWindowManager = getDefaultDisplayByWindowManager();
        return defaultDisplayByWindowManager != null ? defaultDisplayByWindowManager : getDisplayByDisplayManager();
    }

    private static Display getDisplayByDisplayManager() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 32) {
            return null;
        }
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            LiteavLog.e(TAG, "context is null.");
            return null;
        }
        try {
            return ((DisplayManager) applicationContext.getSystemService("display")).getDisplay(0);
        } catch (Throwable th6) {
            LiteavLog.e(TAG, "error getting display from display service.", th6);
            return null;
        }
    }

    public static k getDisplayRotation() {
        k displayRotationCorrection = getDisplayRotationCorrection();
        if (displayRotationCorrection != null) {
            return displayRotationCorrection;
        }
        try {
            Display display = getDisplay();
            if (display != null) {
                return surfaceRotationEnumToRotation(display.getRotation());
            }
        } catch (Exception e16) {
            LiteavLog.e(TAG, "error getting display rotation.", e16);
        }
        return k.NORMAL;
    }

    private static k getDisplayRotationCorrection() {
        int iNativeGetDisplayRotationCorrection = nativeGetDisplayRotationCorrection();
        if (k.b(iNativeGetDisplayRotationCorrection)) {
            return k.a(iNativeGetDisplayRotationCorrection);
        }
        return null;
    }

    public static int getDisplayRotationDegree() {
        return getDisplayRotation().mValue;
    }

    public static Size getDisplaySize() {
        try {
            Display display = getDisplay();
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getRealMetrics(displayMetrics);
                return new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
        } catch (Exception e16) {
            LiteavLog.e(TAG, "error getting display size.", e16);
        }
        return new Size(TAVExporter.VIDEO_EXPORT_WIDTH, 1280);
    }

    private static native synchronized int nativeGetDisplayRotationCorrection();

    private static native synchronized int nativeGetDisplayRotationObtainMethod();

    private static k surfaceRotationEnumToRotation(int i16) {
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? k.NORMAL : k.ROTATION_270 : k.ROTATION_180 : k.ROTATION_90;
    }
}
