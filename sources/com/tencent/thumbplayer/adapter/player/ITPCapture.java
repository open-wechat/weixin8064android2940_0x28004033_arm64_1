package com.tencent.thumbplayer.adapter.player;

import com.tencent.thumbplayer.api.TPCaptureCallBack;
import com.tencent.thumbplayer.core.imagegenerator.TPImageGeneratorParams;

/* loaded from: classes15.dex */
public interface ITPCapture {
    void generateImageAsyncAtTime(long j16, TPImageGeneratorParams tPImageGeneratorParams, TPCaptureCallBack tPCaptureCallBack);

    void release();
}
