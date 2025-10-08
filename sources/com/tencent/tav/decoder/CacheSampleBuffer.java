package com.tencent.tav.decoder;

import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.TextureInfo;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class CacheSampleBuffer extends CMSampleBuffer {
    private VideoTexture texture;

    public CacheSampleBuffer(CMSampleState cMSampleState) {
        super(cMSampleState);
    }

    public VideoTexture getTexture() {
        return this.texture;
    }

    public void setTexture(VideoTexture videoTexture) {
        this.texture = videoTexture;
    }

    public CacheSampleBuffer(CMSampleState cMSampleState, TextureInfo textureInfo) {
        super(cMSampleState, textureInfo);
    }

    public CacheSampleBuffer(CMSampleState cMSampleState, TextureInfo textureInfo, boolean z16) {
        super(cMSampleState, textureInfo, z16);
    }

    public CacheSampleBuffer(CMSampleState cMSampleState, ByteBuffer byteBuffer) {
        super(cMSampleState, byteBuffer);
    }

    public CacheSampleBuffer(CMSampleState cMSampleState, ByteBuffer byteBuffer, boolean z16) {
        super(cMSampleState, byteBuffer, z16);
    }

    public CacheSampleBuffer(CMTime cMTime) {
        super(cMTime);
    }

    public CacheSampleBuffer(CMTime cMTime, TextureInfo textureInfo) {
        super(cMTime, textureInfo);
    }

    public CacheSampleBuffer(CMTime cMTime, TextureInfo textureInfo, boolean z16) {
        super(cMTime, textureInfo, z16);
    }

    public CacheSampleBuffer(CMTime cMTime, ByteBuffer byteBuffer) {
        super(cMTime, byteBuffer);
    }

    public CacheSampleBuffer(CMTime cMTime, ByteBuffer byteBuffer, boolean z16) {
        super(cMTime, byteBuffer, z16);
    }
}
