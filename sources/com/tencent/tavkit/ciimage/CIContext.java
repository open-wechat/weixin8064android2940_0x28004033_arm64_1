package com.tencent.tavkit.ciimage;

import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.logger.Logger;

/* loaded from: classes13.dex */
public class CIContext {
    private final String TAG = "CIContext@" + Integer.toHexString(hashCode());
    private CIImageFilter copyFilter;
    private CIImageFilter filter;
    private final RenderContext renderContext;
    private TextureInfo textureInfo;

    public CIContext(RenderContext renderContext) {
        this.renderContext = renderContext;
    }

    public static TextureInfo newTextureInfo(CGSize cGSize) {
        return newTextureInfo(cGSize.width, cGSize.height);
    }

    private void setDestImage(TextureInfo textureInfo) {
        if (this.filter == null) {
            this.filter = new CIImageFilter();
        }
        this.filter.setOutputTextureInfo(textureInfo);
    }

    public void clear(int i16) {
        this.filter.clearBufferBuffer(i16);
    }

    public TextureInfo convertImageToTexture(CIImage cIImage, TextureInfo textureInfo) {
        if (textureInfo == null) {
            return null;
        }
        if (this.copyFilter == null) {
            this.copyFilter = new CIImageFilter();
        }
        this.copyFilter.setOutputTextureInfo(textureInfo);
        this.copyFilter.clearBufferBuffer(-16777216);
        cIImage.draw(this.copyFilter);
        return textureInfo;
    }

    public RenderContext getRenderContext() {
        return this.renderContext;
    }

    public void release() {
        Logger.d(this.TAG, "release: begin, currentThread = " + Thread.currentThread().getName());
        CIImageFilter cIImageFilter = this.filter;
        if (cIImageFilter != null) {
            cIImageFilter.release();
        }
        TextureInfo textureInfo = this.textureInfo;
        if (textureInfo != null) {
            textureInfo.release();
        }
        CIImageFilter cIImageFilter2 = this.copyFilter;
        if (cIImageFilter2 != null) {
            cIImageFilter2.release();
        }
        Logger.d(this.TAG, "release: end, currentThread = " + Thread.currentThread().getName());
    }

    public CMSampleBuffer renderToSampleBuffer(CIImage cIImage, CMTime cMTime, RenderContext renderContext) {
        renderContext.makeCurrent();
        TextureInfo textureInfo = this.textureInfo;
        if (textureInfo != null && (textureInfo.width != renderContext.width() || this.textureInfo.height != renderContext.height())) {
            this.textureInfo.release();
            this.textureInfo = null;
        }
        if (this.textureInfo == null) {
            this.textureInfo = newTextureInfo(renderContext.width(), renderContext.height());
        }
        setDestImage(this.textureInfo);
        clear(-16777216);
        cIImage.draw(this.filter);
        return new CMSampleBuffer(cMTime, this.textureInfo, false);
    }

    public static TextureInfo newTextureInfo(float f16, float f17) {
        return newTextureInfo((int) f16, (int) f17);
    }

    public static TextureInfo newTextureInfo(int i16, int i17) {
        TextureInfo textureInfo = new TextureInfo(RenderContext.createTexture(3553), 3553, i16, i17, null, 0);
        textureInfo.setFormat(NativeBitmapStruct.GLFormat.GL_RGBA);
        return textureInfo;
    }
}
