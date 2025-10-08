package com.tencent.tav.decoder;

import com.tencent.tav.coremedia.TextureInfo;

/* loaded from: classes13.dex */
public interface ITexturePool {
    TextureInfo popTexture(int i16, int i17, int i18);

    void pushTexture(TextureInfo textureInfo);

    void release();

    void setMaxCacheLength(int i16);

    void setMaxCacheSize(long j16);
}
