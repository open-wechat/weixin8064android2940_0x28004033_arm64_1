package com.tencent.thumbplayer.richmedia;

import com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer;
import com.tencent.thumbplayer.api.richmedia.TPRichMediaFeatureData;

/* loaded from: classes14.dex */
public interface ITPInnerRichMediaSynchronizer extends ITPRichMediaSynchronizer {

    public interface ITPRichMediaInnerSynchronizerListener {
        long onGetCurrentPositionMs(ITPRichMediaSynchronizer iTPRichMediaSynchronizer);
    }

    TPRichMediaFeatureData getCurrentPositionMsFeatureData(long j16, int[] iArr);

    void seek(long j16);

    void setInnerListener(ITPRichMediaInnerSynchronizerListener iTPRichMediaInnerSynchronizerListener);

    void setPlaybackRate(float f16);
}
