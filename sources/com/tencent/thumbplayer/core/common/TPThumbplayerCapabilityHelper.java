package com.tencent.thumbplayer.core.common;

import android.content.Context;
import com.tencent.thumbplayer.core.common.TPCodecCapability;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class TPThumbplayerCapabilityHelper {
    public static boolean addACodecBlacklist(int i16, int i17, TPCodecCapability.TPACodecPropertyRange tPACodecPropertyRange) {
        return TPPlayerDecoderCapability.addACodecBlacklist(i16, i17, tPACodecPropertyRange);
    }

    public static boolean addACodecWhitelist(int i16, int i17, TPCodecCapability.TPACodecPropertyRange tPACodecPropertyRange) {
        return TPPlayerDecoderCapability.addACodecWhitelist(i16, i17, tPACodecPropertyRange);
    }

    public static boolean addDRMLevel1Blacklist(int i16) {
        return TPPlayerDecoderCapability.addDRMLevel1Blacklist(i16);
    }

    public static boolean addHDRBlackList(int i16, TPCodecCapability.TPHdrSupportVersionRange tPHdrSupportVersionRange) {
        return TPPlayerDecoderCapability.addHDRBlackList(i16, tPHdrSupportVersionRange);
    }

    public static boolean addHDRVideoDecoderTypeWhiteList(int i16, int i17, TPCodecCapability.TPHdrSupportVersionRange tPHdrSupportVersionRange) {
        return TPPlayerDecoderCapability.addHDRVideoDecoderTypeWhiteList(i16, i17, tPHdrSupportVersionRange);
    }

    public static boolean addHDRWhiteList(int i16, TPCodecCapability.TPHdrSupportVersionRange tPHdrSupportVersionRange) {
        return TPPlayerDecoderCapability.addHDRWhiteList(i16, tPHdrSupportVersionRange);
    }

    public static boolean addVCodecBlacklist(int i16, int i17, TPCodecCapability.TPVCodecPropertyRange tPVCodecPropertyRange) {
        return TPPlayerDecoderCapability.addVCodecBlacklist(i16, i17, tPVCodecPropertyRange);
    }

    public static boolean addVCodecWhitelist(int i16, int i17, TPCodecCapability.TPVCodecPropertyRange tPVCodecPropertyRange) {
        return TPPlayerDecoderCapability.addVCodecWhitelist(i16, i17, tPVCodecPropertyRange);
    }

    public static int[] getDRMCapabilities() {
        return TPDrm.getDRMCapabilities();
    }

    public static HashMap<Integer, TPCodecCapability.TPCodecMaxCapability> getVCodecDecoderMaxCapabilityMap(int i16) {
        return TPPlayerDecoderCapability.getVCodecDecoderMaxCapabilityMap(i16);
    }

    public static TPCodecCapability.TPCodecMaxCapability getVCodecMaxCapability(int i16) throws TPNativeLibraryException {
        TPCodecCapability.TPCodecMaxCapability tPCodecMaxCapability;
        TPCodecCapability.TPCodecMaxCapability tPCodecMaxCapability2;
        TPCodecCapability.TPCodecMaxCapability tPCodecMaxCapability3 = new TPCodecCapability.TPCodecMaxCapability(0, 0, 0, 30);
        HashMap<Integer, TPCodecCapability.TPCodecMaxCapability> vCodecDecoderMaxCapabilityMap = TPPlayerDecoderCapability.getVCodecDecoderMaxCapabilityMap(102);
        HashMap<Integer, TPCodecCapability.TPCodecMaxCapability> vCodecDecoderMaxCapabilityMap2 = TPPlayerDecoderCapability.getVCodecDecoderMaxCapabilityMap(101);
        if (vCodecDecoderMaxCapabilityMap != null && (tPCodecMaxCapability2 = vCodecDecoderMaxCapabilityMap.get(Integer.valueOf(i16))) != null) {
            tPCodecMaxCapability3 = tPCodecMaxCapability2;
        }
        return (vCodecDecoderMaxCapabilityMap2 == null || (tPCodecMaxCapability = vCodecDecoderMaxCapabilityMap2.get(Integer.valueOf(i16))) == null || tPCodecMaxCapability.maxLumaSamples <= tPCodecMaxCapability3.maxLumaSamples) ? tPCodecMaxCapability3 : tPCodecMaxCapability;
    }

    public static synchronized void init(Context context, boolean z16) {
        TPPlayerDecoderCapability.init(context, z16);
    }

    public static boolean isACodecCapabilityCanSupport(int i16, int i17, int i18, int i19, int i26, int i27) {
        if (isACodecCapabilitySupport(1, i16, i17, i18, i19, i26, i27)) {
            return true;
        }
        return isACodecCapabilitySupport(102, i16, i17, i18, i19, i26, i27);
    }

    public static boolean isACodecCapabilitySupport(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        return TPPlayerDecoderCapability.isACodecCapabilitySupport(i16, i17, i18, i19, i26, i27, i28);
    }

    public static boolean isDDPlusSupported() {
        return TPPlayerDecoderCapability.isDDPlusSupported();
    }

    public static boolean isDDSupported() {
        return TPPlayerDecoderCapability.isDDPlusSupported();
    }

    public static boolean isDRMsupport(int i16) {
        int[] dRMCapabilities = getDRMCapabilities();
        if (dRMCapabilities.length == 0) {
            return false;
        }
        for (int i17 : dRMCapabilities) {
            if (i16 == i17) {
                return true;
            }
        }
        return false;
    }

    public static boolean isDolbyDSSupported() {
        return TPPlayerDecoderCapability.isDolbyDSSupported();
    }

    public static boolean isFeatureSupport(int i16) {
        return TPFeatureCapability.isFeatureSupport(i16);
    }

    public static boolean isHDRsupport(int i16, int i17, int i18) {
        return TPPlayerDecoderCapability.isHDRsupport(i16, i17, i18);
    }

    public static boolean isSupportMediaCodecRotateInternal() {
        return true;
    }

    public static boolean isSupportNativeMediaCodec() {
        return true;
    }

    public static boolean isSupportSetOutputSurfaceApi() {
        return true;
    }

    @Deprecated
    public static boolean isVCodecCapabilityCanSupport(int i16, int i17, int i18, int i19, int i26) {
        return isVCodecCapabilityCanSupport(i16, i17, i18, i19, i26, 30);
    }

    @Deprecated
    public static boolean isVCodecCapabilitySupport(int i16, int i17, int i18, int i19, int i26, int i27) {
        return isVCodecCapabilitySupport(i16, i17, i18, i19, i26, i27, 30);
    }

    public static void setMediaCodecPreferredSoftwareComponent(boolean z16) {
        TPPlayerDecoderCapability.setMediaCodecPreferredSoftwareComponent(z16);
    }

    public static boolean isVCodecCapabilityCanSupport(int i16, int i17, int i18, int i19, int i26, int i27) {
        if (isVCodecCapabilitySupport(101, i16, i17, i18, i19, i26, i27)) {
            return true;
        }
        return isVCodecCapabilitySupport(102, i16, i17, i18, i19, i26, i27);
    }

    public static boolean isVCodecCapabilitySupport(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        return TPPlayerDecoderCapability.isVCodecCapabilitySupport(i16, i17, i18, i19, i26, i27, i28);
    }
}
