package com.tencent.thumbplayer.tmediacodec.codec;

import android.media.MediaFormat;
import com.tencent.thumbplayer.tmediacodec.util.LogUtils;
import com.tencent.thumbplayer.tmediacodec.util.TUtils;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class FormatWrapper {
    public static final int NO_VALUE = -1;
    public static final String TAG = "FormatWrapper";
    public int channelCount;
    private boolean isVideo;
    private boolean isVideoFieldInit;
    public int rotationDegrees;
    public final String sampleMimeType;
    public int sampleRate;
    public ArrayList<byte[]> initializationData = new ArrayList<>();
    public int width = -1;
    public int height = -1;
    public int maxWidth = -1;
    public int maxHeight = -1;
    public int maxInputSize = -1;

    public FormatWrapper(String str) {
        this.sampleMimeType = str;
    }

    private static String configCsdArray(String str, byte[] bArr) {
        StringBuilder sb6 = new StringBuilder(str);
        sb6.append(", length:");
        sb6.append(bArr.length);
        sb6.append("  [");
        for (int i16 = 0; i16 < Math.min(bArr.length, 20); i16++) {
            if (i16 != 0) {
                sb6.append(" ,");
            }
            sb6.append((int) bArr[i16]);
        }
        sb6.append("]");
        return sb6.toString();
    }

    public static FormatWrapper create(MediaFormat mediaFormat) {
        FormatWrapper formatWrapper = new FormatWrapper(mediaFormat.getString("mime"));
        try {
            formatWrapper.sampleRate = getInteger(mediaFormat, "sample-rate");
            formatWrapper.maxInputSize = getInteger(mediaFormat, "max-input-size");
            formatWrapper.initializationData = TUtils.getCsdBuffers(mediaFormat);
            if (formatWrapper.isVideo()) {
                formatWrapper.rotationDegrees = getInteger(mediaFormat, "rotation-degrees");
                formatWrapper.width = getInteger(mediaFormat, "width");
                formatWrapper.height = getInteger(mediaFormat, "height");
                formatWrapper.maxWidth = getInteger(mediaFormat, "max-width");
                formatWrapper.maxHeight = getInteger(mediaFormat, "max-height");
            } else {
                formatWrapper.channelCount = getInteger(mediaFormat, "channel-count");
            }
        } catch (Throwable th6) {
            LogUtils.e(TAG, "create format error", th6);
        }
        return formatWrapper;
    }

    public static void dumpCsdArray(ArrayList<byte[]> arrayList) {
        if (arrayList != null && LogUtils.isLogEnable()) {
            StringBuilder sb6 = new StringBuilder();
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                sb6.append(configCsdArray(TUtils.CSD_INDEX_ARRAY[i16], arrayList.get(i16)));
                sb6.append("\n");
            }
            LogUtils.d(TAG, "csdData size:" + arrayList.size() + "    " + sb6.toString());
        }
    }

    public static int getInteger(MediaFormat mediaFormat, String str) {
        return getInteger(mediaFormat, str, -1);
    }

    public final boolean initializationDataEquals(FormatWrapper formatWrapper) {
        if (this.initializationData.size() != formatWrapper.initializationData.size()) {
            return false;
        }
        for (int i16 = 0; i16 < this.initializationData.size(); i16++) {
            if (!this.initializationData.get(i16).equals(formatWrapper.initializationData.get(i16))) {
                return false;
            }
        }
        return true;
    }

    public final boolean isVideo() {
        if (!this.isVideoFieldInit) {
            this.isVideoFieldInit = true;
            this.isVideo = TUtils.isVideo(this.sampleMimeType);
        }
        return this.isVideo;
    }

    public static int getInteger(MediaFormat mediaFormat, String str, int i16) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i16;
    }
}
