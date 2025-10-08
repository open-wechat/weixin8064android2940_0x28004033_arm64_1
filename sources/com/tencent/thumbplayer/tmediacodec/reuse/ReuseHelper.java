package com.tencent.thumbplayer.tmediacodec.reuse;

import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.thumbplayer.core.common.TPSystemInfo;
import com.tencent.thumbplayer.tmediacodec.TCodecManager;
import com.tencent.thumbplayer.tmediacodec.codec.AudioCodecWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.FormatWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.ReuseCodecWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.VideoCodecWrapper;
import com.tencent.thumbplayer.tmediacodec.util.LogUtils;
import com.tencent.thumbplayer.tmediacodec.util.TUtils;

/* loaded from: classes13.dex */
public final class ReuseHelper {
    public static final String TAG = "ReuseHelper";

    public enum AdaptationWorkaroundMode {
        ADAPTATION_WORKAROUND_MODE_NEVER,
        ADAPTATION_WORKAROUND_MODE_SAME_RESOLUTION,
        ADAPTATION_WORKAROUND_MODE_ALWAYS
    }

    public enum ReuseType {
        KEEP_CODEC_RESULT_NO,
        KEEP_CODEC_RESULT_YES_WITH_FLUSH,
        KEEP_CODEC_RESULT_YES_WITH_RECONFIGURATION,
        KEEP_CODEC_RESULT_YES_WITHOUT_RECONFIGURATION
    }

    private ReuseHelper() {
    }

    public static AdaptationWorkaroundMode codecAdaptationWorkaroundMode(String str) {
        return (Build.VERSION.SDK_INT <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (TPSystemInfo.getDeviceName().startsWith("SM-T585") || TPSystemInfo.getDeviceName().startsWith("SM-A510") || TPSystemInfo.getDeviceName().startsWith("SM-A520") || TPSystemInfo.getDeviceName().startsWith("SM-J700"))) ? AdaptationWorkaroundMode.ADAPTATION_WORKAROUND_MODE_ALWAYS : AdaptationWorkaroundMode.ADAPTATION_WORKAROUND_MODE_NEVER;
    }

    public static void initFormatWrapper(FormatWrapper formatWrapper, MediaFormat mediaFormat) {
        ReusePolicy reusePolicy = TCodecManager.getInstance().getReusePolicy();
        int iMax = Math.max(reusePolicy.initWidth, formatWrapper.width);
        int iMax2 = Math.max(reusePolicy.initHeight, formatWrapper.height);
        if (reusePolicy.reConfigByRealFormat) {
            reusePolicy.initWidth = iMax;
            reusePolicy.initHeight = iMax2;
        }
        int iMax3 = Math.max(0, TUtils.getCodecMaxInputSize(formatWrapper.sampleMimeType, iMax, iMax2, false));
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "initFormatWrapper initWidth:" + iMax + " initHeight:" + iMax2 + " initMaxInputSize:" + iMax3 + " reusePolicy:" + reusePolicy);
        }
        formatWrapper.maxWidth = iMax;
        formatWrapper.maxHeight = iMax2;
        formatWrapper.maxInputSize = iMax3;
        mediaFormat.setInteger("max-input-size", Math.max(iMax3, 0));
        if (formatWrapper.isVideo()) {
            mediaFormat.setInteger("max-width", iMax);
            mediaFormat.setInteger("max-height", iMax2);
        }
    }

    public static boolean isSeamlessAdaptationSupported(ReuseCodecWrapper reuseCodecWrapper, FormatWrapper formatWrapper) {
        return isSeamlessAdaptationSupported(reuseCodecWrapper, formatWrapper, false);
    }

    public static boolean isSeamlessAdaptationSupported(ReuseCodecWrapper reuseCodecWrapper, FormatWrapper formatWrapper, boolean z16) {
        FormatWrapper formatWrapper2 = reuseCodecWrapper.mFormat;
        if (reuseCodecWrapper instanceof VideoCodecWrapper) {
            if (TextUtils.equals(formatWrapper2.sampleMimeType, formatWrapper.sampleMimeType) && formatWrapper2.rotationDegrees == formatWrapper.rotationDegrees) {
                return reuseCodecWrapper.mAdaptive || (formatWrapper2.width == formatWrapper.width && formatWrapper2.height == formatWrapper.height);
            }
            return false;
        }
        if (!(reuseCodecWrapper instanceof AudioCodecWrapper)) {
            return true;
        }
        if (TextUtils.equals("audio/mp4a-latm", formatWrapper2.sampleMimeType)) {
            TextUtils.equals(formatWrapper2.sampleMimeType, formatWrapper.sampleMimeType);
        }
        return false;
    }
}
