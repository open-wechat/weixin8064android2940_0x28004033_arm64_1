package com.tencent.thumbplayer.core.common;

/* loaded from: classes11.dex */
public class TPFeatureCapability {
    private static String TAG = "TPFeatureCapability";
    private static boolean mIsLibLoaded;

    static {
        try {
            TPNativeLibraryLoader.loadLibIfNeeded(null);
            mIsLibLoaded = true;
        } catch (UnsupportedOperationException e16) {
            TPNativeLog.printLog(4, e16.getMessage());
            mIsLibLoaded = false;
        }
    }

    private static native boolean _isFeatureSupport(int i16);

    public static boolean isFeatureSupport(int i16) throws TPNativeLibraryException {
        if (!isLibLoaded()) {
            throw new TPNativeLibraryException("isFeatureSupport: Failed to load native library.");
        }
        try {
            return _isFeatureSupport(i16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            throw new TPNativeLibraryException("Failed to call _isFeatureSupport.");
        }
    }

    private static boolean isLibLoaded() {
        return mIsLibLoaded;
    }
}
