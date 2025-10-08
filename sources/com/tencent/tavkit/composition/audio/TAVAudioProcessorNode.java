package com.tencent.tavkit.composition.audio;

import com.tencent.tav.core.AudioTapProcessor;

/* loaded from: classes13.dex */
public interface TAVAudioProcessorNode {

    public interface TAVAudioProcessorEffect extends AudioTapProcessor {
    }

    TAVAudioProcessorEffect createAudioProcessor();

    String getIdentifier();
}
