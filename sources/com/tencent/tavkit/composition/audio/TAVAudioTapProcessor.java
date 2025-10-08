package com.tencent.tavkit.composition.audio;

import com.tencent.tav.core.AudioTapProcessor;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.decoder.AudioInfo;
import com.tencent.tavkit.composition.model.TAVAudioConfiguration;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class TAVAudioTapProcessor implements AudioTapProcessor {
    private List<TAVAudioConfigurationSegment> audioConfigurationSegmentList;
    private HashMap<String, AudioTapProcessor> audioTapProcessorHashMap = new HashMap<>();
    private AudioInfo destAudioInfo;

    public TAVAudioTapProcessor(List<TAVAudioConfigurationSegment> list) {
        this.audioConfigurationSegmentList = list;
    }

    @Override // com.tencent.tav.core.AudioTapProcessor
    public AudioInfo getDestAudioInfo() {
        return this.destAudioInfo;
    }

    @Override // com.tencent.tav.core.AudioTapProcessor
    public ByteBuffer processAudioPCM(CMTime cMTime, ByteBuffer byteBuffer, AudioInfo audioInfo) {
        this.destAudioInfo = audioInfo;
        for (TAVAudioConfigurationSegment tAVAudioConfigurationSegment : this.audioConfigurationSegmentList) {
            if (tAVAudioConfigurationSegment != null && tAVAudioConfigurationSegment.compositionTimeRange.containsTime(cMTime)) {
                TAVAudioConfiguration tAVAudioConfiguration = tAVAudioConfigurationSegment.audioConfiguration;
                if (tAVAudioConfiguration.getNodes() != null) {
                    for (TAVAudioProcessorNode tAVAudioProcessorNode : tAVAudioConfiguration.getNodes()) {
                        String identifier = tAVAudioProcessorNode.getIdentifier();
                        AudioTapProcessor audioTapProcessorCreateAudioProcessor = this.audioTapProcessorHashMap.get(identifier);
                        if (audioTapProcessorCreateAudioProcessor == null) {
                            audioTapProcessorCreateAudioProcessor = tAVAudioProcessorNode.createAudioProcessor();
                            this.audioTapProcessorHashMap.put(identifier, audioTapProcessorCreateAudioProcessor);
                        }
                        if (audioTapProcessorCreateAudioProcessor != null) {
                            byteBuffer = audioTapProcessorCreateAudioProcessor.processAudioPCM(cMTime, byteBuffer, audioInfo);
                            this.destAudioInfo = audioTapProcessorCreateAudioProcessor.getDestAudioInfo();
                        }
                    }
                }
            }
        }
        return byteBuffer;
    }

    @Override // com.tencent.tav.core.AudioTapProcessor
    public void release() {
        Iterator<AudioTapProcessor> it = this.audioTapProcessorHashMap.values().iterator();
        while (it.hasNext()) {
            it.next().release();
        }
    }

    public String toString() {
        return "TAVAudioTapProcessor{audioConfigurationSegmentList=" + this.audioConfigurationSegmentList + ", audioTapProcessorHashMap=" + this.audioTapProcessorHashMap + '}';
    }
}
