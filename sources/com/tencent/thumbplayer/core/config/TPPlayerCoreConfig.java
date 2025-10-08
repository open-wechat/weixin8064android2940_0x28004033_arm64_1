package com.tencent.thumbplayer.core.config;

import com.tencent.thumbplayer.core.common.TPNativeLibraryLoader;
import com.tencent.thumbplayer.core.common.TPNativeLog;

/* loaded from: classes14.dex */
public class TPPlayerCoreConfig {
    private static boolean mCoreEventProcessEnable = false;
    private static boolean mMediaDrmReuseEnable = false;
    private static int mVideoMediaCodecCoexistMaxCnt = 0;
    private static boolean mVideoMediaCodecStuckCheckEnable = true;
    private static String mWidevineProvisioningServerUrl = "";

    private static native void _setMediaDrmReuseEnable(boolean z16);

    private static native void _setWidevineProvisioningServerUrl(String str);

    public static boolean getCoreEventProcessEnable() {
        return mCoreEventProcessEnable;
    }

    public static boolean getMediaDrmReuseEnable() {
        return mMediaDrmReuseEnable;
    }

    public static int getVideoMediaCodecCoexistMaxCnt() {
        return mVideoMediaCodecCoexistMaxCnt;
    }

    public static String getWidevineProvisioningServerUrl() {
        return mWidevineProvisioningServerUrl;
    }

    public static void setCoreEventProcessEnable(boolean z16) {
        mCoreEventProcessEnable = z16;
    }

    public static void setMediaDrmReuseEnable(boolean z16) {
        if (!TPNativeLibraryLoader.isLibLoaded()) {
            TPNativeLog.printLog(3, "setMediaDrmReuseEnable, PlayerCore library has not been loaded");
            return;
        }
        mMediaDrmReuseEnable = z16;
        try {
            _setMediaDrmReuseEnable(z16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.toString());
        }
    }

    public static void setVideoMediaCodecCoexistMaxCnt(int i16) {
        mVideoMediaCodecCoexistMaxCnt = i16;
    }

    public static void setVideoMediaCodecStuckCheckEnable(Boolean bool) {
        TPNativeLog.printLog(2, "setVideoMediaCodecStuckCheckEnable, enable:" + bool);
        mVideoMediaCodecStuckCheckEnable = bool.booleanValue();
    }

    public static void setWidevineProvisioningServerUrl(String str) {
        if (!TPNativeLibraryLoader.isLibLoaded()) {
            TPNativeLog.printLog(3, "setWidevineProvisioningServerUrl,PlayerCore library has not been loaded");
            return;
        }
        mWidevineProvisioningServerUrl = str;
        try {
            _setWidevineProvisioningServerUrl(str);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.toString());
        }
    }
}
