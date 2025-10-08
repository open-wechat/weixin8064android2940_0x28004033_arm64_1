package com.tencent.tavkit.composition.audio;

import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.core.MutableAudioMixInputParameters;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tavkit.composition.model.TAVAudioConfiguration;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class TAVAudioMixInputParameters extends MutableAudioMixInputParameters {
    private static final String TAG = "TAVAudioMixInputParameters";
    private List<TAVAudioConfigurationSegment> audioConfigurationSegmentList;

    public TAVAudioMixInputParameters(AssetTrack assetTrack) {
        super(assetTrack);
        this.audioConfigurationSegmentList = new ArrayList();
    }

    public void addAudioConfiguration(CMTimeRange cMTimeRange, TAVAudioConfiguration tAVAudioConfiguration) {
        this.audioConfigurationSegmentList.add(new TAVAudioConfigurationSegment(cMTimeRange, tAVAudioConfiguration));
    }

    public List<TAVAudioConfigurationSegment> getAudioConfigurationSegmentList() {
        return this.audioConfigurationSegmentList;
    }

    @Override // com.tencent.tav.core.AudioMixInputParameters
    public float getVolumeAtTime(CMTime cMTime) {
        for (TAVAudioConfigurationSegment tAVAudioConfigurationSegment : this.audioConfigurationSegmentList) {
            if (tAVAudioConfigurationSegment != null && tAVAudioConfigurationSegment.compositionTimeRange.containsTime(cMTime)) {
                return (tAVAudioConfigurationSegment.audioConfiguration.getStartVolumeEdge() == null || !tAVAudioConfigurationSegment.compositionTimeRange.getStart().add(tAVAudioConfigurationSegment.audioConfiguration.getStartVolumeEdge().getDuration()).bigThan(cMTime)) ? (tAVAudioConfigurationSegment.audioConfiguration.getEndVolumeEdge() == null || !tAVAudioConfigurationSegment.compositionTimeRange.getEnd().sub(tAVAudioConfigurationSegment.audioConfiguration.getEndVolumeEdge().getDuration()).smallThan(cMTime)) ? tAVAudioConfigurationSegment.audioConfiguration.getVolume(cMTime) : tAVAudioConfigurationSegment.audioConfiguration.getEndVolumeEdge().getVolume(cMTime.sub(tAVAudioConfigurationSegment.compositionTimeRange.getEnd().sub(tAVAudioConfigurationSegment.audioConfiguration.getEndVolumeEdge().getDuration()))) : tAVAudioConfigurationSegment.audioConfiguration.getStartVolumeEdge().getVolume(cMTime.sub(tAVAudioConfigurationSegment.compositionTimeRange.getStart()));
            }
        }
        Logger.e(TAG, "\u6ca1\u6709\u8bbe\u7f6e\u6b63\u786eaudioConfiguration\uff0c\u8d70\u5230\u4e86\u975e\u9884\u60f3\u7684\u5206\u652f");
        return super.getVolumeAtTime(cMTime);
    }

    public void setAudioConfigurationSegments(List<TAVAudioConfigurationSegment> list) {
        this.audioConfigurationSegmentList.clear();
        this.audioConfigurationSegmentList.addAll(list);
    }
}
