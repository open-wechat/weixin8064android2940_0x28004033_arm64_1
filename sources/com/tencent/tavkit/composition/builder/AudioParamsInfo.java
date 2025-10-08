package com.tencent.tavkit.composition.builder;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes13.dex */
class AudioParamsInfo {
    List<AudioInfo> audioInfos;
    HashMap<String, AudioTransitionInfo> transitionMap;

    public AudioParamsInfo(List<AudioInfo> list, HashMap<String, AudioTransitionInfo> map) {
        this.audioInfos = list;
        this.transitionMap = map;
    }
}
