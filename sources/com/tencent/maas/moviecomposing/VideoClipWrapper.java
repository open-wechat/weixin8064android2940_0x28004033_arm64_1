package com.tencent.maas.moviecomposing;

import com.facebook.jni.HybridData;

/* loaded from: classes6.dex */
public class VideoClipWrapper {
    private final HybridData mHybridData;

    private VideoClipWrapper(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public void a() {
        this.mHybridData.resetNative();
    }
}
