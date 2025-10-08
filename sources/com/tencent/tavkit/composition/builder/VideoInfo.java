package com.tencent.tavkit.composition.builder;

import com.tencent.tav.asset.CompositionTrack;
import com.tencent.tavkit.composition.model.TAVTransitionableVideo;

/* loaded from: classes13.dex */
class VideoInfo {
    TAVTransitionableVideo clip;
    CompositionTrack compositionTrack;

    public VideoInfo(CompositionTrack compositionTrack, TAVTransitionableVideo tAVTransitionableVideo) {
        this.compositionTrack = compositionTrack;
        this.clip = tAVTransitionableVideo;
    }
}
