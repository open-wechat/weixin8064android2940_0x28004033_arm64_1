package com.tencent.tav;

import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import com.tencent.tav.decoder.logger.Logger;

/* loaded from: classes11.dex */
public class ResourceLoadUtil {
    public static final String TAG = "ResourceLoadUtil";
    private static boolean success;

    public static boolean isLoaded() {
        return success;
    }

    public static boolean loadSoSync(String str) {
        boolean z16 = success;
        if (z16) {
            return z16;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                success = false;
                Logger.e(TAG, "load so path is empty.");
                return success;
            }
            try {
                try {
                    CsoLoader.g(str);
                    success = true;
                    Logger.d(TAG, "load " + str + ": " + success);
                    return success;
                } catch (RuntimeException e16) {
                    success = false;
                    String str2 = TAG;
                    Logger.e(str2, "loadSoSync: load soPath = " + str, e16);
                    Logger.d(str2, "load " + str + ": " + success);
                    return success;
                } catch (Exception e17) {
                    success = false;
                    String str3 = TAG;
                    Logger.e(str3, "loadSoSync: load soPath = " + str, e17);
                    Logger.d(str3, "load " + str + ": " + success);
                    return success;
                }
            } catch (UnsatisfiedLinkError e18) {
                success = false;
                String str4 = TAG;
                Logger.e(str4, "loadSoSync: load soPath = " + str, e18);
                Logger.d(str4, "load " + str + ": " + success);
                return success;
            }
        } catch (Throwable unused) {
            Logger.d(TAG, "load " + str + ": " + success);
            return success;
        }
    }

    public static void setLoaded(boolean z16) {
        success = z16;
    }
}
