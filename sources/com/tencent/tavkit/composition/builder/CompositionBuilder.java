package com.tencent.tavkit.composition.builder;

import com.tencent.tav.asset.CompositionTrack;
import com.tencent.tav.asset.MutableComposition;
import com.tencent.tavkit.composition.audio.TAVAudioTransition;
import com.tencent.tavkit.composition.model.TAVAudio;
import com.tencent.tavkit.composition.model.TAVTransitionableAudio;
import com.tencent.tavkit.composition.model.TAVTransitionableVideo;
import com.tencent.tavkit.composition.model.TAVVideo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes13.dex */
class CompositionBuilder {
    private BuilderModel builderModel;
    private MutableComposition composition = new MutableComposition();
    private boolean isAudioTracksMerge;
    private boolean isVideoTracksMerge;

    public CompositionBuilder(BuilderModel builderModel, boolean z16, boolean z17) {
        this.builderModel = builderModel;
        this.isVideoTracksMerge = z16;
        this.isAudioTracksMerge = z17;
    }

    private AudioTransitionInfo getAudioTransitionInfo(List<? extends TAVTransitionableAudio> list, TAVAudioTransition tAVAudioTransition, TAVTransitionableAudio tAVTransitionableAudio, int i16) {
        return (i16 != 0 || list.size() <= 1) ? i16 == list.size() - 1 ? new AudioTransitionInfo(tAVAudioTransition, null) : new AudioTransitionInfo(tAVAudioTransition, tAVTransitionableAudio.getAudioTransition()) : new AudioTransitionInfo(null, tAVTransitionableAudio.getAudioTransition());
    }

    private void initCompositionWithAudioChannels() {
        for (List<? extends TAVTransitionableAudio> list : this.builderModel.getAudioChannels()) {
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            TAVAudioTransition audioTransition = null;
            for (int i16 = 0; i16 < list.size(); i16++) {
                TAVTransitionableAudio tAVTransitionableAudio = list.get(i16);
                for (int i17 = 0; i17 < tAVTransitionableAudio.numberOfAudioTracks(); i17++) {
                    CompositionTrack compositionTrackAudioCompositionTrackForComposition = tAVTransitionableAudio.audioCompositionTrackForComposition(this.composition, i17, this.isAudioTracksMerge);
                    if (compositionTrackAudioCompositionTrackForComposition != null) {
                        arrayList.add(new AudioInfo(compositionTrackAudioCompositionTrackForComposition, tAVTransitionableAudio));
                    }
                }
                map.put(String.valueOf(i16), getAudioTransitionInfo(list, audioTransition, tAVTransitionableAudio, i16));
                audioTransition = tAVTransitionableAudio.getAudioTransition();
            }
            this.builderModel.addMainAudioTrackInfo(new AudioParamsInfo(arrayList, map));
        }
    }

    private void initCompositionWithMixAudios(List<? extends TAVAudio> list) {
        if (list == null) {
            return;
        }
        for (TAVAudio tAVAudio : list) {
            for (int i16 = 0; i16 < tAVAudio.numberOfAudioTracks(); i16++) {
                CompositionTrack compositionTrackAudioCompositionTrackForComposition = tAVAudio.audioCompositionTrackForComposition(this.composition, i16, this.isAudioTracksMerge);
                if (compositionTrackAudioCompositionTrackForComposition != null) {
                    this.builderModel.addAudioTrackInfo(new AudioMixInfo(compositionTrackAudioCompositionTrackForComposition, tAVAudio));
                }
            }
        }
    }

    private void initCompositionWithOverlays(List<? extends TAVVideo> list) {
        if (list == null) {
            return;
        }
        for (TAVVideo tAVVideo : list) {
            for (int i16 = 0; i16 < tAVVideo.numberOfVideoTracks(); i16++) {
                CompositionTrack compositionTrackVideoCompositionTrackForComposition = tAVVideo.videoCompositionTrackForComposition(this.composition, i16, this.isVideoTracksMerge);
                if (compositionTrackVideoCompositionTrackForComposition != null) {
                    this.builderModel.addOverlayTrackInfo(new VideoOverlayInfo(compositionTrackVideoCompositionTrackForComposition, tAVVideo));
                }
            }
        }
    }

    private void initCompositionWithVideoChannels() {
        for (List<? extends TAVTransitionableVideo> list : this.builderModel.getVideoChannels()) {
            ArrayList arrayList = new ArrayList();
            for (TAVTransitionableVideo tAVTransitionableVideo : list) {
                for (int i16 = 0; i16 < tAVTransitionableVideo.numberOfVideoTracks(); i16++) {
                    CompositionTrack compositionTrackVideoCompositionTrackForComposition = tAVTransitionableVideo.videoCompositionTrackForComposition(this.composition, i16, this.isVideoTracksMerge);
                    if (compositionTrackVideoCompositionTrackForComposition != null) {
                        arrayList.add(new VideoInfo(compositionTrackVideoCompositionTrackForComposition, tAVTransitionableVideo));
                    }
                }
            }
            this.builderModel.addMainVideoTrackInfo(arrayList);
        }
    }

    public MutableComposition build() {
        initCompositionWithVideoChannels();
        initCompositionWithAudioChannels();
        initCompositionWithOverlays(this.builderModel.getOverlays());
        initCompositionWithMixAudios(this.builderModel.getMixAudios());
        return this.composition;
    }
}
