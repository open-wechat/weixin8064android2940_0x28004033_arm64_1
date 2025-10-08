package com.tencent.tavkit.composition.builder;

import com.tencent.tav.asset.CompositionTrack;
import com.tencent.tav.asset.CompositionTrackSegment;
import com.tencent.tavkit.composition.model.TAVTransitionableAudio;

/* loaded from: classes13.dex */
class AudioInfo {
    TAVTransitionableAudio audio;
    CompositionTrack compositionTrack;

    public AudioInfo(CompositionTrack compositionTrack, TAVTransitionableAudio tAVTransitionableAudio) {
        this.compositionTrack = compositionTrack;
        this.audio = tAVTransitionableAudio;
    }

    public CompositionTrackSegment getCurrentSegmentBy() {
        for (int i16 = 0; i16 < this.compositionTrack.getSegments().size(); i16++) {
            CompositionTrackSegment compositionTrackSegment = this.compositionTrack.getSegments().get(i16);
            if (compositionTrackSegment.getTimeMapping().getTarget().equals(this.audio.getTimeRange())) {
                return compositionTrackSegment;
            }
        }
        return null;
    }
}
