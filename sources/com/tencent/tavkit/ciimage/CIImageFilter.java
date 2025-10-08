package com.tencent.tavkit.ciimage;

import android.graphics.Matrix;
import com.tencent.tav.coremedia.CGRect;
import com.tencent.tav.coremedia.TextureInfo;

/* loaded from: classes13.dex */
class CIImageFilter extends TextureFilter {
    private final String TAG = "CIImageFilter@" + Integer.toHexString(hashCode());
    private int clearColor;
    private TextureInfo destTextureInfo;
    private TextureFilter oesFilter;
    private TextureFilter rgbFilter;

    public CIImageFilter() {
        if (this.rgbFilter == null) {
            this.rgbFilter = new TextureFilter();
        }
        if (this.oesFilter == null) {
            this.oesFilter = new TextureFilter();
        }
    }

    private TextureInfo tryApplyOESFilter(TextureInfo textureInfo, Matrix matrix, Matrix matrix2, float f16, CGRect cGRect) {
        return this.oesFilter.applyFilter(textureInfo, matrix, matrix2, f16, cGRect);
    }

    private TextureInfo tryApplyRGBFilter(TextureInfo textureInfo, Matrix matrix, Matrix matrix2, float f16, CGRect cGRect) {
        return this.rgbFilter.applyFilter(textureInfo, matrix, matrix2, f16, cGRect);
    }

    @Override // com.tencent.tavkit.ciimage.TextureFilter
    public TextureInfo applyFilter(TextureInfo textureInfo, Matrix matrix, Matrix matrix2, float f16, CGRect cGRect) {
        if (textureInfo != null) {
            return textureInfo.textureType == 36197 ? tryApplyOESFilter(textureInfo, matrix, matrix2, f16, cGRect) : tryApplyRGBFilter(textureInfo, matrix, matrix2, f16, cGRect);
        }
        return null;
    }

    @Override // com.tencent.tavkit.ciimage.TextureFilter
    public void clearBufferBuffer(int i16) {
        this.clearColor = i16;
        TextureFilter textureFilter = this.oesFilter;
        if (textureFilter != null) {
            textureFilter.clearBufferBuffer(i16);
        }
        TextureFilter textureFilter2 = this.rgbFilter;
        if (textureFilter2 != null) {
            textureFilter2.clearBufferBuffer(i16);
        }
    }

    @Override // com.tencent.tavkit.ciimage.TextureFilter
    public void release() {
        TextureFilter textureFilter = this.oesFilter;
        if (textureFilter != null) {
            textureFilter.release();
        }
        TextureFilter textureFilter2 = this.rgbFilter;
        if (textureFilter2 != null) {
            textureFilter2.release();
        }
    }

    @Override // com.tencent.tavkit.ciimage.TextureFilter
    public void setOutputTextureInfo(TextureInfo textureInfo) {
        this.destTextureInfo = textureInfo;
        TextureFilter textureFilter = this.oesFilter;
        if (textureFilter != null) {
            textureFilter.setOutputTextureInfo(textureInfo);
        }
        TextureFilter textureFilter2 = this.rgbFilter;
        if (textureFilter2 != null) {
            textureFilter2.setOutputTextureInfo(textureInfo);
        }
    }

    @Override // com.tencent.tavkit.ciimage.TextureFilter
    public String toString() {
        return "CIImageFilter{program=" + this.program + ", clearColor=" + this.clearColor + ", destTextureInfo=" + this.destTextureInfo + '}';
    }
}
