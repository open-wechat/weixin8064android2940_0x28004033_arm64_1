package com.tencent.thumbplayer.core.richmedia;

/* loaded from: classes15.dex */
public interface ITPNativeRichMediaProcessor {
    void deselectFeatureAsync(int i16);

    TPNativeRichMediaFeatureData getCurrentPositionMsFeatureData(long j16, int[] iArr);

    TPNativeRichMediaFeature[] getFeatures();

    void prepareAsync();

    void release();

    void reset();

    void seek(long j16);

    void selectFeatureAsync(int i16, TPNativeRichMediaRequestExtraInfo tPNativeRichMediaRequestExtraInfo);

    void setInnerProcessorCallback(ITPNativeRichMediaInnerProcessorCallback iTPNativeRichMediaInnerProcessorCallback);

    void setPlaybackRate(float f16);

    void setProcessorCallback(ITPNativeRichMediaProcessorCallback iTPNativeRichMediaProcessorCallback);

    void setRichMediaSource(String str);
}
