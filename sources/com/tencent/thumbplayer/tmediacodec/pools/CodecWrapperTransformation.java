package com.tencent.thumbplayer.tmediacodec.pools;

import com.tencent.thumbplayer.tmediacodec.codec.FormatWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.ReuseCodecWrapper;

/* loaded from: classes13.dex */
public interface CodecWrapperTransformation {
    void clearAndReleaseAll();

    ReuseCodecWrapper obtainCodecWrapper(FormatWrapper formatWrapper);

    void removeFromRunning(ReuseCodecWrapper reuseCodecWrapper);

    void transToKeep(ReuseCodecWrapper reuseCodecWrapper);

    void transToRunning(ReuseCodecWrapper reuseCodecWrapper);
}
