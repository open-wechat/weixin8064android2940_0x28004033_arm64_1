package com.tencent.tav.decoder;

import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.logger.Logger;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class TexturePool implements ITexturePool {
    private static final String TAG = "TexturePool";
    private List<TextureInfo> textureInfoList = new ArrayList();
    private long MaxCacheSize = 207360000;
    private int MaxCacheLength = 60;

    public TexturePool() {
        Logger.d(TAG, "TexturePool: create " + Thread.currentThread().getId());
    }

    private synchronized void adaptCacheSize() {
        while (this.textureInfoList.size() > 0 && this.textureInfoList.size() - this.MaxCacheLength > 0) {
            this.textureInfoList.get(0).release();
            this.textureInfoList.remove(0);
        }
    }

    private synchronized void adapterCacheMemorySize() {
        long j16 = 0;
        int i16 = 0;
        while (i16 < this.textureInfoList.size()) {
            TextureInfo textureInfo = this.textureInfoList.get(i16);
            j16 += textureInfo.width * textureInfo.height;
            if (j16 > this.MaxCacheSize) {
                Logger.v(TAG, "texture: release " + textureInfo + " - " + Thread.currentThread());
                textureInfo.release();
                this.textureInfoList.remove(i16);
                i16--;
            }
            i16++;
        }
    }

    @Override // com.tencent.tav.decoder.ITexturePool
    public synchronized TextureInfo popTexture(int i16, int i17, int i18) {
        for (int i19 = 0; i19 < this.textureInfoList.size(); i19++) {
            TextureInfo textureInfo = this.textureInfoList.get(i19);
            if (textureInfo.textureType == i16 && textureInfo.width == i17 && textureInfo.height == i18) {
                Logger.v(TAG, "popTexture: hint pool " + textureInfo.textureID);
                return this.textureInfoList.remove(i19);
            }
        }
        int iCreateTexture = RenderContext.createTexture(i16);
        adaptCacheSize();
        adapterCacheMemorySize();
        return new TextureInfo(iCreateTexture, 3553, i17, i18, null, 0);
    }

    @Override // com.tencent.tav.decoder.ITexturePool
    public synchronized void pushTexture(TextureInfo textureInfo) {
        for (int i16 = 0; i16 < this.textureInfoList.size(); i16++) {
            TextureInfo textureInfo2 = this.textureInfoList.get(i16);
            if (textureInfo2.textureType == textureInfo.textureType && textureInfo2.textureID == textureInfo.textureID) {
                Logger.v(TAG, "pushTexture: hint pool  " + textureInfo2.textureID);
                textureInfo.release();
                return;
            }
        }
        Logger.v(TAG, "pushTexture: push in " + textureInfo.textureID + " - " + Thread.currentThread());
        this.textureInfoList.add(textureInfo);
    }

    @Override // com.tencent.tav.decoder.ITexturePool
    public synchronized void release() {
        Logger.d(TAG, " release all " + Thread.currentThread().getId());
        for (int i16 = 0; i16 < this.textureInfoList.size(); i16++) {
            this.textureInfoList.get(i16).release();
        }
    }

    @Override // com.tencent.tav.decoder.ITexturePool
    public void setMaxCacheLength(int i16) {
        this.MaxCacheLength = i16;
        adapterCacheMemorySize();
    }

    @Override // com.tencent.tav.decoder.ITexturePool
    public void setMaxCacheSize(long j16) {
        this.MaxCacheSize = j16;
        adaptCacheSize();
    }
}
