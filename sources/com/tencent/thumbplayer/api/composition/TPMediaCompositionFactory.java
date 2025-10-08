package com.tencent.thumbplayer.api.composition;

import com.tencent.thumbplayer.api.TPCommonEnum;
import com.tencent.thumbplayer.composition.TPEmptyTrackClip;
import com.tencent.thumbplayer.composition.TPMediaAssetExtraParam;
import com.tencent.thumbplayer.composition.TPMediaAssetOrderedMap;
import com.tencent.thumbplayer.composition.TPMediaComposition;
import com.tencent.thumbplayer.composition.TPMediaCompositionTrack;
import com.tencent.thumbplayer.composition.TPMediaCompositionTrackClip;
import com.tencent.thumbplayer.composition.TPMediaDRMAsset;
import com.tencent.thumbplayer.composition.TPMediaRtcAsset;
import com.tencent.thumbplayer.composition.TPMediaUrlAsset;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class TPMediaCompositionFactory {
    public static ITPMediaTrackClip createEmptyTrackClip(int i16, long j16, long j17) {
        TPEmptyTrackClip tPEmptyTrackClip = new TPEmptyTrackClip(i16);
        tPEmptyTrackClip.setCutTimeRange(j16, j17);
        return tPEmptyTrackClip;
    }

    public static ITPMediaAssetExtraParam createMediaAssetExtraParam() {
        return new TPMediaAssetExtraParam();
    }

    public static ITPMediaAssetOrderedMap createMediaAssetOrderedMap() {
        return new TPMediaAssetOrderedMap();
    }

    public static ITPMediaComposition createMediaComposition() {
        return new TPMediaComposition();
    }

    public static ITPMediaDRMAsset createMediaDRMAsset(@TPCommonEnum.TP_DRM_TYPE int i16, String str) {
        return new TPMediaDRMAsset(i16, str);
    }

    public static ITPMediaAsset createMediaRTCAsset(String str, String str2) {
        return new TPMediaRtcAsset(str, str2);
    }

    public static ITPMediaTrack createMediaTrack(int i16) {
        return new TPMediaCompositionTrack(i16);
    }

    public static ITPMediaTrackClip createMediaTrackClip(String str, int i16) {
        return new TPMediaCompositionTrackClip(str, i16);
    }

    public static ITPMediaUrlAsset createMediaUrlAsset(String str) {
        return new TPMediaUrlAsset(str);
    }

    public static ITPMediaAsset createMediaRTCAsset(String str, String str2, int i16) {
        return new TPMediaRtcAsset(str, str2, i16);
    }

    public static ITPMediaTrack createMediaTrack(int i16, ITPMediaTrackClip... iTPMediaTrackClipArr) {
        TPMediaCompositionTrack tPMediaCompositionTrack = new TPMediaCompositionTrack(i16);
        for (ITPMediaTrackClip iTPMediaTrackClip : iTPMediaTrackClipArr) {
            tPMediaCompositionTrack.addTrackClip(iTPMediaTrackClip);
        }
        return tPMediaCompositionTrack;
    }

    public static ITPMediaTrackClip createMediaTrackClip(String str, int i16, long j16, long j17) {
        return new TPMediaCompositionTrackClip(str, i16, j16, j17);
    }

    public static ITPMediaTrack createMediaTrack(int i16, List<ITPMediaTrackClip> list) {
        TPMediaCompositionTrack tPMediaCompositionTrack = new TPMediaCompositionTrack(i16);
        Iterator<ITPMediaTrackClip> it = list.iterator();
        while (it.hasNext()) {
            tPMediaCompositionTrack.addTrackClip(it.next());
        }
        return tPMediaCompositionTrack;
    }
}
