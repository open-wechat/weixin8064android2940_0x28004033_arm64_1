package com.tencent.tav.decoder;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.util.Range;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.extractor.AssetExtractor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oa.b;

/* loaded from: classes13.dex */
public class CodecHelper {
    public static int HARD_CODE_PARALLEL_COUNT = -1;
    public static final int MAX_BIT_RATE = 8000000;
    private static final String TAG = "CodecHelper";

    public static boolean checkAudioOutSupported(int i16, int i17, int i18, String str) {
        boolean z16;
        List<MediaCodecInfo> listEncoderCodecInfo = encoderCodecInfo(str);
        if (listEncoderCodecInfo.size() > 0) {
            Iterator<MediaCodecInfo> it = listEncoderCodecInfo.iterator();
            while (it.hasNext()) {
                MediaCodecInfo.AudioCapabilities audioCapabilities = it.next().getCapabilitiesForType(str).getAudioCapabilities();
                boolean zContains = audioCapabilities.getBitrateRange().contains((Range<Integer>) Integer.valueOf(i16));
                boolean z17 = audioCapabilities.getMaxInputChannelCount() >= i17;
                Range<Integer>[] supportedSampleRateRanges = audioCapabilities.getSupportedSampleRateRanges();
                int length = supportedSampleRateRanges.length;
                int i19 = 0;
                while (true) {
                    if (i19 >= length) {
                        z16 = false;
                        break;
                    }
                    if (supportedSampleRateRanges[i19].contains((Range<Integer>) Integer.valueOf(i18))) {
                        z16 = true;
                        break;
                    }
                    i19++;
                }
                if (zContains && z17 && z16) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean checkVideoOutSupported(int i16, int i17, int i18, int i19, String str) {
        List<MediaCodecInfo> listEncoderCodecInfo = encoderCodecInfo(str);
        if (listEncoderCodecInfo.size() <= 0) {
            return false;
        }
        Iterator<MediaCodecInfo> it = listEncoderCodecInfo.iterator();
        while (it.hasNext()) {
            MediaCodecInfo.VideoCapabilities videoCapabilities = it.next().getCapabilitiesForType(str).getVideoCapabilities();
            boolean zContains = videoCapabilities.getBitrateRange().contains((Range<Integer>) Integer.valueOf(i19));
            boolean zContains2 = videoCapabilities.getSupportedFrameRates().contains((Range<Integer>) Integer.valueOf(i18));
            boolean zIsSizeSupported = videoCapabilities.isSizeSupported(i16, i17);
            if (zContains && zContains2 && zIsSizeSupported) {
                return true;
            }
        }
        return false;
    }

    public static int clampHeight(MediaCodecInfo mediaCodecInfo, String str, int i16) {
        return mediaCodecInfo == null ? i16 : ((Integer) mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities().getSupportedHeights().clamp(Integer.valueOf(i16))).intValue();
    }

    public static int clampWidth(MediaCodecInfo mediaCodecInfo, String str, int i16) {
        return mediaCodecInfo == null ? i16 : ((Integer) mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities().getSupportedWidths().clamp(Integer.valueOf(i16))).intValue();
    }

    public static CGSize correctSupportSize(CGSize cGSize, String str) {
        int i16 = (int) cGSize.width;
        int i17 = (int) cGSize.height;
        int codecCount = MediaCodecList.getCodecCount();
        MediaCodecInfo mediaCodecInfo = null;
        for (int i18 = 0; i18 < codecCount && mediaCodecInfo == null; i18++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i18);
            if (codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                boolean z16 = false;
                for (int i19 = 0; i19 < supportedTypes.length && !z16; i19++) {
                    if (supportedTypes[i19].equals(str)) {
                        z16 = true;
                    }
                }
                if (z16) {
                    mediaCodecInfo = codecInfoAt;
                }
            }
        }
        int widthAlignment = getWidthAlignment(mediaCodecInfo, str);
        int heightAlignment = getHeightAlignment(mediaCodecInfo, str);
        float f16 = i16;
        int iCeil = (int) (Math.ceil((f16 * 1.0f) / widthAlignment) * widthAlignment);
        float f17 = i17;
        int iCeil2 = (int) (Math.ceil((f17 * 1.0f) / heightAlignment) * heightAlignment);
        String str2 = TAG;
        Logger.d(str2, "correctSupportSize 1: target = [" + iCeil + ", " + iCeil2 + "]");
        int iClampWidth = clampWidth(mediaCodecInfo, str, i16);
        if (iCeil != iClampWidth) {
            iCeil2 = (int) (iCeil2 * ((iClampWidth * 1.0f) / iCeil));
            iCeil = iClampWidth;
        }
        Logger.d(str2, "correctSupportSize 2: target = [" + iCeil + ", " + iCeil2 + "]");
        int iClampHeight = clampHeight(mediaCodecInfo, str, i17);
        if (iCeil2 != iClampHeight) {
            iCeil = (int) (iCeil * ((iClampHeight * 1.0f) / iCeil2));
            iCeil2 = iClampHeight;
        }
        Logger.d(str2, "correctSupportSize 3: target = [" + iCeil + ", " + iCeil2 + "]");
        if (!isSupported(mediaCodecInfo, str, iCeil, iCeil2)) {
            iCeil = (int) (Math.ceil(f16 / 16.0f) * 16.0d);
            iCeil2 = (int) (Math.ceil(f17 / 16.0f) * 16.0d);
        }
        Logger.i(str2, "correctSupportSize return: target = [" + iCeil + ", " + iCeil2 + "]");
        return new CGSize(iCeil, iCeil2);
    }

    private static List<MediaCodecInfo> decoderCodecInfo(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < codecCount; i16++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i16);
            if (!codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                int length = supportedTypes.length;
                int i17 = 0;
                while (true) {
                    if (i17 >= length) {
                        break;
                    }
                    if (supportedTypes[i17].equals(str)) {
                        arrayList.add(codecInfoAt);
                        break;
                    }
                    i17++;
                }
            }
        }
        return arrayList;
    }

    public static List<MediaCodecInfo> encoderCodecInfo(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < codecCount; i16++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i16);
            if (codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                int length = supportedTypes.length;
                int i17 = 0;
                while (true) {
                    if (i17 >= length) {
                        break;
                    }
                    if (supportedTypes[i17].equals(str)) {
                        arrayList.add(codecInfoAt);
                        break;
                    }
                    i17++;
                }
            }
        }
        return arrayList;
    }

    private static int getHeightAlignment(MediaCodecInfo mediaCodecInfo, String str) {
        if (mediaCodecInfo != null) {
            return mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities().getHeightAlignment();
        }
        return 16;
    }

    public static int getSupportMaxParallelCount(String str) {
        int i16 = HARD_CODE_PARALLEL_COUNT;
        if (i16 >= 0) {
            Logger.i(TAG, "hardcode parallel count %d", Integer.valueOf(i16));
            return HARD_CODE_PARALLEL_COUNT;
        }
        AssetExtractor assetExtractor = new AssetExtractor();
        assetExtractor.setDataSource(str);
        int firstTrackIndex = DecoderUtils.getFirstTrackIndex(assetExtractor, "video/");
        if (firstTrackIndex < 0) {
            return 0;
        }
        assetExtractor.selectTrack(firstTrackIndex);
        MediaFormat trackFormat = assetExtractor.getTrackFormat(firstTrackIndex);
        int integer = trackFormat.containsKey("width") ? trackFormat.getInteger("width") : 0;
        int integer2 = trackFormat.containsKey("height") ? trackFormat.getInteger("height") : 0;
        int integer3 = trackFormat.containsKey("frame-rate") ? trackFormat.getInteger("frame-rate") : 30;
        long integer4 = trackFormat.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) ? trackFormat.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) : 0L;
        String string = trackFormat.getString("mime");
        assetExtractor.dispose();
        return getSupportMaxParallelCount(integer, integer2, integer3, integer4, string);
    }

    private static int getWidthAlignment(MediaCodecInfo mediaCodecInfo, String str) {
        if (mediaCodecInfo != null) {
            return mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities().getWidthAlignment();
        }
        return 16;
    }

    private static boolean isSupported(MediaCodecInfo mediaCodecInfo, String str, int i16, int i17) {
        return mediaCodecInfo != null && mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities().isSizeSupported(i16, i17);
    }

    public static MediaCodecInfo selectCodec(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i16 = 0; i16 < codecCount; i16++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i16);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str)) {
                        return codecInfoAt;
                    }
                }
            }
        }
        return null;
    }

    public static void selectProfileAndLevel(MediaFormat mediaFormat) {
        selectProfileAndLevel(mediaFormat, false);
    }

    public static void selectProfileAndLevel(MediaFormat mediaFormat, boolean z16) {
        int i16;
        int i17;
        MediaCodecInfo mediaCodecInfoSelectCodec = selectCodec("video/avc");
        if (mediaCodecInfoSelectCodec != null) {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoSelectCodec.getCapabilitiesForType("video/avc");
            int i18 = -1;
            if (capabilitiesForType.profileLevels != null) {
                int i19 = 0;
                i16 = -1;
                while (true) {
                    MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
                    if (i19 >= codecProfileLevelArr.length) {
                        break;
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArr[i19];
                    int i26 = codecProfileLevel.profile;
                    if (i26 <= 8) {
                        if (i26 > i18) {
                            i16 = codecProfileLevel.level;
                            i18 = i26;
                        } else if (i26 == i18 && (i17 = codecProfileLevel.level) > i16) {
                            i16 = i17;
                        }
                    }
                    i19++;
                }
            } else {
                i16 = -1;
            }
            if (i18 == 8) {
                if (z16 && i16 >= 65536) {
                    i16 = 65536;
                }
                mediaFormat.setInteger(Scopes.PROFILE, i18);
                mediaFormat.setInteger(b.LEVEL, i16);
                Logger.i(TAG, String.format("selectProfileAndLevel: 0x%x, 0x%x", Integer.valueOf(i18), Integer.valueOf(i16)));
            }
        }
    }

    public static int getSupportMaxParallelCount(int i16, int i17, int i18, long j16, String str) {
        String str2 = TAG;
        Logger.i(str2, "getSupportMaxParallelCount print width:%d height:%d frameRate:%d bitRate:%d bitRate:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(j16), str);
        int i19 = HARD_CODE_PARALLEL_COUNT;
        if (i19 >= 0) {
            Logger.i(str2, "hardcode parallel count %d", Integer.valueOf(i19));
            return HARD_CODE_PARALLEL_COUNT;
        }
        MediaCodecInfo mediaCodecInfoSelectCodec = selectCodec(str);
        if (mediaCodecInfoSelectCodec == null) {
            Logger.e(str2, "CodecHelper.selectCodec null");
            return 0;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfoSelectCodec.getCapabilitiesForType(str).getVideoCapabilities();
        Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
        Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
        if (supportedWidths != null && supportedHeights != null) {
            Logger.i(str2, "getSupportMaxParallelCount widthRange:%s heightRange:%s", supportedWidths, supportedHeights);
            if (!videoCapabilities.isSizeSupported(i16, i17)) {
                Logger.e(str2, "isSizeSupported false1");
                i16 += (videoCapabilities.getWidthAlignment() + i16) % videoCapabilities.getWidthAlignment();
                i17 += (videoCapabilities.getHeightAlignment() + i17) % videoCapabilities.getHeightAlignment();
            }
            if (!videoCapabilities.isSizeSupported(i16, i17)) {
                Logger.e(str2, "isSizeSupported false2");
                return -1;
            }
            Range<Double> supportedFrameRatesFor = videoCapabilities.getSupportedFrameRatesFor(i16, i17);
            Logger.i(str2, "getSupportMaxParallelCount frameRange:%s", supportedFrameRatesFor);
            int iDoubleValue = i18 > 0 ? (int) (((Double) supportedFrameRatesFor.getUpper()).doubleValue() / i18) : 0;
            Logger.i(str2, "getSupportMaxParallelCount BitrateRange:%s", videoCapabilities.getBitrateRange());
            Logger.i(str2, "getSupportMaxParallelCount frameMaxCount:%d bitrateMaxCount:%d", Integer.valueOf(iDoubleValue), Integer.valueOf(j16 <= 0 ? iDoubleValue : (int) (((Integer) r6.getUpper()).intValue() / j16)));
            return iDoubleValue / 2;
        }
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(supportedWidths == null);
        objArr[1] = Boolean.valueOf(supportedHeights == null);
        Logger.e(str2, "getSupportMaxParallelCount size range error.width null[%b] height null[%b]", objArr);
        return 1;
    }
}
