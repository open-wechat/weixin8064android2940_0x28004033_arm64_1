package com.tencent.thumbplayer.composition;

import android.text.TextUtils;
import com.tencent.thumbplayer.api.composition.ITPMediaTrackClip;
import java.io.Serializable;

/* loaded from: classes14.dex */
public class TPMediaCompositionTrackClip extends TPMediaCommonAsset implements ITPMediaTrackClip, Serializable {
    private int mClipId;
    private String mClipPath;
    private int mClipType;
    private long mEndTime;
    private long mOriginalDuration;
    private long mStartPosition;
    private long mStartTime;

    private TPMediaCompositionTrackClip() {
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrackClip
    public ITPMediaTrackClip clone(int i16) {
        if (i16 != 3 && i16 != 2 && i16 != 1) {
            return null;
        }
        TPMediaCompositionTrackClip tPMediaCompositionTrackClip = new TPMediaCompositionTrackClip();
        tPMediaCompositionTrackClip.mClipType = i16;
        tPMediaCompositionTrackClip.mClipId = TPMediaCompositionHelper.generateTrackClipId(this.mClipType);
        tPMediaCompositionTrackClip.mStartTime = this.mStartTime;
        tPMediaCompositionTrackClip.mEndTime = this.mEndTime;
        tPMediaCompositionTrackClip.mClipPath = this.mClipPath;
        return tPMediaCompositionTrackClip;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof TPMediaCompositionTrackClip)) {
            return false;
        }
        TPMediaCompositionTrackClip tPMediaCompositionTrackClip = (TPMediaCompositionTrackClip) obj;
        return this.mClipId == tPMediaCompositionTrackClip.getClipId() && this.mClipType == tPMediaCompositionTrackClip.getMediaType();
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrackClip
    public int getClipId() {
        return this.mClipId;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrackClip
    public long getEndTimeMs() {
        return this.mEndTime;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrackClip
    public String getFilePath() {
        return this.mClipPath;
    }

    @Override // com.tencent.thumbplayer.composition.TPMediaCommonAsset, com.tencent.thumbplayer.api.composition.ITPMediaAsset
    public int getMediaType() {
        return this.mClipType;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrackClip
    public long getOriginalDurationMs() {
        return this.mOriginalDuration;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrackClip
    public long getStartPositionMs() {
        return this.mStartPosition;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrackClip
    public long getStartTimeMs() {
        return this.mStartTime;
    }

    @Override // com.tencent.thumbplayer.composition.TPMediaCommonAsset, com.tencent.thumbplayer.api.composition.ITPMediaAsset
    public String getUrl() {
        return this.mClipPath;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrackClip
    public void setCutTimeRange(long j16, long j17) {
        if (j16 >= getOriginalDurationMs()) {
            throw new IllegalArgumentException("setCutTimeRange: Start time is greater than duration");
        }
        if (j17 > getOriginalDurationMs()) {
            throw new IllegalArgumentException("setCutTimeRange: Start time is greater than duration");
        }
        if (j16 < 0) {
            j16 = 0;
        }
        if (j17 <= 0) {
            j17 = getOriginalDurationMs();
        }
        if (j16 >= j17) {
            throw new IllegalArgumentException("setCutTimeRange: Start time is greater than end time");
        }
        this.mStartTime = j16;
        this.mEndTime = j17;
    }

    public void setFilePath(String str) {
        this.mClipPath = str;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrackClip
    public void setOriginalDurationMs(long j16) {
        this.mOriginalDuration = j16;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrackClip
    public void setStartPositionMs(long j16) {
        this.mStartPosition = j16;
    }

    public TPMediaCompositionTrackClip(String str, int i16) {
        this(str, i16, 0L, -1L);
    }

    public TPMediaCompositionTrackClip(String str, int i16, long j16, long j17) {
        if (!TextUtils.isEmpty(str)) {
            this.mClipType = i16;
            this.mClipPath = str;
            this.mStartTime = j16;
            this.mEndTime = j17;
            if (j16 < 0) {
                this.mStartTime = 0L;
            }
            if (j17 <= 0) {
                this.mEndTime = getOriginalDurationMs();
            }
            this.mClipId = TPMediaCompositionHelper.generateTrackClipId(this.mClipType);
            return;
        }
        throw new IllegalArgumentException("TPMediaCompositionTrackClip : clipPath empty");
    }
}
