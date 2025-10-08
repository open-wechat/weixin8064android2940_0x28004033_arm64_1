package com.tencent.thumbplayer.api.composition;

/* loaded from: classes14.dex */
public interface ITPMediaTrackClip extends ITPMediaAsset {
    ITPMediaTrackClip clone(int i16);

    int getClipId();

    long getEndTimeMs();

    String getFilePath();

    long getOriginalDurationMs();

    long getStartPositionMs();

    long getStartTimeMs();

    void setCutTimeRange(long j16, long j17);

    void setOriginalDurationMs(long j16);

    void setStartPositionMs(long j16);
}
