package com.tencent.thumbplayer.core.common;

import android.content.Context;
import com.tencent.thumbplayer.core.common.TPCodecCapability;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class TPPlayerDecoderCapability {
    private static String TAG = "TPPlayerDecoderCapability";
    private static boolean mIsLibLoaded;
    private long mNativeContext = 0;

    static {
        try {
            TPNativeLibraryLoader.loadLibIfNeeded(null);
            mIsLibLoaded = true;
        } catch (UnsupportedOperationException e16) {
            TPNativeLog.printLog(4, e16.getMessage());
            mIsLibLoaded = false;
        }
    }

    private static native boolean _addACodecBlacklist(int i16, int i17, TPCodecCapability.TPACodecPropertyRange tPACodecPropertyRange);

    private static native boolean _addACodecWhitelist(int i16, int i17, TPCodecCapability.TPACodecPropertyRange tPACodecPropertyRange);

    private static native boolean _addVCodecBlacklist(int i16, int i17, TPCodecCapability.TPVCodecPropertyRange tPVCodecPropertyRange);

    private static native boolean _addVCodecWhitelist(int i16, int i17, TPCodecCapability.TPVCodecPropertyRange tPVCodecPropertyRange);

    private static native HashMap<Integer, TPCodecCapability.TPCodecMaxCapability> _getDecoderMaxCapabilityMap(int i16);

    private static native boolean _isACodecCapabilitySupport(int i16, int i17, int i18, int i19, int i26, int i27, int i28);

    private static native boolean _isVCodecCapabilitySupport(int i16, int i17, int i18, int i19, int i26, int i27, int i28);

    public static boolean addACodecBlacklist(int i16, int i17, TPCodecCapability.TPACodecPropertyRange tPACodecPropertyRange) throws TPNativeLibraryException {
        if (!isLibLoaded()) {
            throw new TPNativeLibraryException("addACodecBlacklist: Failed to load native library.");
        }
        try {
            return _addACodecBlacklist(i16, i17, tPACodecPropertyRange);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            throw new TPNativeLibraryException("Failed to call _addACodecBlacklist.");
        }
    }

    public static boolean addACodecWhitelist(int i16, int i17, TPCodecCapability.TPACodecPropertyRange tPACodecPropertyRange) throws TPNativeLibraryException {
        if (!isLibLoaded()) {
            throw new TPNativeLibraryException("addACodecWhitelist: Failed to load native library.");
        }
        try {
            return _addACodecWhitelist(i16, i17, tPACodecPropertyRange);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            throw new TPNativeLibraryException("Failed to call _addVCodecWhitelist.");
        }
    }

    public static boolean addDRMLevel1Blacklist(int i16) {
        return TPCodecUtils.addDRMLevel1Blacklist(i16);
    }

    public static boolean addHDRBlackList(int i16, TPCodecCapability.TPHdrSupportVersionRange tPHdrSupportVersionRange) {
        return TPCodecUtils.addHDRBlackList(i16, TPSystemInfo.getDeviceName(), tPHdrSupportVersionRange);
    }

    public static boolean addHDRVideoDecoderTypeWhiteList(int i16, int i17, TPCodecCapability.TPHdrSupportVersionRange tPHdrSupportVersionRange) {
        return TPCodecUtils.addHDRVideoDecoderTypeWhiteList(i16, i17, tPHdrSupportVersionRange);
    }

    public static boolean addHDRWhiteList(int i16, TPCodecCapability.TPHdrSupportVersionRange tPHdrSupportVersionRange) {
        return TPCodecUtils.addHDRWhiteList(i16, TPSystemInfo.getDeviceName(), tPHdrSupportVersionRange);
    }

    public static boolean addVCodecBlacklist(int i16, int i17, TPCodecCapability.TPVCodecPropertyRange tPVCodecPropertyRange) throws TPNativeLibraryException {
        if (!isLibLoaded()) {
            throw new TPNativeLibraryException("addVCodecBlacklist: Failed to load native library.");
        }
        try {
            return _addVCodecBlacklist(i16, i17, tPVCodecPropertyRange);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            throw new TPNativeLibraryException("Failed to call _addVCodecBlacklist.");
        }
    }

    public static boolean addVCodecWhitelist(int i16, int i17, TPCodecCapability.TPVCodecPropertyRange tPVCodecPropertyRange) throws TPNativeLibraryException {
        if (!isLibLoaded()) {
            throw new TPNativeLibraryException("addVCodecWhitelist :Failed to load native library.");
        }
        try {
            return _addVCodecWhitelist(i16, i17, tPVCodecPropertyRange);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            throw new TPNativeLibraryException("Failed to call _addVCodecWhitelist.");
        }
    }

    public static HashMap<Integer, TPCodecCapability.TPCodecMaxCapability> getVCodecDecoderMaxCapabilityMap(int i16) throws TPNativeLibraryException {
        if (!isLibLoaded()) {
            throw new TPNativeLibraryException("Failed to load native library.");
        }
        try {
            return _getDecoderMaxCapabilityMap(i16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            throw new TPNativeLibraryException("Failed to call _getDecoderMaxCapabilityMap.");
        }
    }

    public static synchronized void init(Context context, boolean z16) {
        TPCodecUtils.init(context, z16);
    }

    public static boolean isACodecCapabilitySupport(int i16, int i17, int i18, int i19, int i26, int i27, int i28) throws TPNativeLibraryException {
        String str;
        if (2 == i16) {
            if (i17 == 5012) {
                str = MimeTypes.AUDIO_FLAC;
            } else if (i17 != 5040) {
                switch (i17) {
                    case 5002:
                        str = "audio/aac";
                        break;
                    case 5003:
                        str = MimeTypes.AUDIO_AC3;
                        break;
                    case 5004:
                        str = "audio/dts";
                        break;
                    default:
                        str = "";
                        break;
                }
            } else {
                str = MimeTypes.AUDIO_E_AC3;
            }
            if (TPCodecUtils.isInMediaCodecWhiteList(str)) {
                return true;
            }
            if (TPCodecUtils.isAMediaCodecBlackListModel() || TPCodecUtils.isBlackListType(str)) {
                return false;
            }
        }
        if (!isLibLoaded()) {
            throw new TPNativeLibraryException("Failed to load native library.");
        }
        try {
            return _isACodecCapabilitySupport(i16, i17, i18, i19, i26, i27, i28);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            throw new TPNativeLibraryException("Failed to call _isACodecCapabilitySupport.");
        }
    }

    public static boolean isDDPlusSupported() {
        return TPCodecUtils.isMediaCodecDDPlusSupported();
    }

    public static boolean isDolbyDSSupported() {
        return TPCodecUtils.isMediaCodecDolbyDSSupported();
    }

    public static boolean isHDRsupport(int i16, int i17, int i18) {
        return TPCodecUtils.isHDRsupport(i16, i17, i18);
    }

    private static boolean isLibLoaded() {
        return mIsLibLoaded;
    }

    public static boolean isVCodecCapabilitySupport(int i16, int i17, int i18, int i19, int i26, int i27, int i28) throws TPNativeLibraryException {
        if (102 == i16) {
            String str = i17 != 26 ? i17 != 138 ? i17 != 166 ? i17 != 172 ? i17 != 193 ? i17 != 1029 ? "" : "video/av01" : "video/vvc" : "video/hevc" : "video/x-vnd.on2.vp9" : "video/x-vnd.on2.vp8" : "video/avc";
            if (TPCodecUtils.isInMediaCodecWhiteList(str)) {
                return true;
            }
            if (TPCodecUtils.isVMediaCodecBlackListModel() || TPCodecUtils.isBlackListType(str)) {
                return false;
            }
        }
        if (!isLibLoaded()) {
            throw new TPNativeLibraryException("Failed to load native library.");
        }
        try {
            return _isVCodecCapabilitySupport(i16, i17, i18, i19, i26, i27, i28);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            throw new TPNativeLibraryException("Failed to call _isVCodecCapabilitySupport.");
        }
    }

    public static void setMediaCodecPreferredSoftwareComponent(boolean z16) {
        TPCodecUtils.setMediaCodecPreferredSoftwareComponent(z16);
    }
}
