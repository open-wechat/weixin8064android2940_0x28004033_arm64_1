package com.tencent.maas.camstudio.frame;

/* loaded from: classes6.dex */
public interface TextureVideoFrame extends VideoFrame {
    long getFenceSyncObj();

    int getTextureName();

    void release(long j16);
}
