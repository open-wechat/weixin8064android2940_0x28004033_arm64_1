package com.tencent.thumbplayer.core.common;

/* loaded from: classes11.dex */
public final class TPDrm {
    private static final String TAG = "TPDrm";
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

    public static int[] getDRMCapabilities() throws TPNativeLibraryException {
        if (!isLibLoaded()) {
            throw new TPNativeLibraryException("Failed to load native library.");
        }
        try {
            int[] iArrNative_getDRMCapabilities = native_getDRMCapabilities();
            return iArrNative_getDRMCapabilities == null ? new int[0] : iArrNative_getDRMCapabilities;
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.toString());
            throw new TPNativeLibraryException("Failed to call native func.");
        }
    }

    private static boolean isLibLoaded() {
        return mIsLibLoaded;
    }

    public static native int[] native_getDRMCapabilities();
}
