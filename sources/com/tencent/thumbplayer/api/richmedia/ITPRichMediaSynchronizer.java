package com.tencent.thumbplayer.api.richmedia;

/* loaded from: classes15.dex */
public interface ITPRichMediaSynchronizer {
    void deselectFeatureAsync(int i16);

    TPRichMediaFeature[] getFeatures();

    void prepareAsync();

    void release();

    void reset();

    void selectFeatureAsync(int i16, TPRichMediaRequestExtraInfo tPRichMediaRequestExtraInfo);

    void setListener(ITPRichMediaSynchronizerListener iTPRichMediaSynchronizerListener);

    void setRichMediaSource(String str);
}
