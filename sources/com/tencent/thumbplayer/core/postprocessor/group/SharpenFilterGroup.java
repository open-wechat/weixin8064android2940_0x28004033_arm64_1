package com.tencent.thumbplayer.core.postprocessor.group;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import com.tencent.thumbplayer.core.postprocessor.filter.BlurFilter;
import com.tencent.thumbplayer.core.postprocessor.filter.OES2TextureFilter;
import com.tencent.thumbplayer.core.postprocessor.filter.Texture2OESFIlter;
import com.tencent.thumbplayer.core.postprocessor.filter.USM3FusionFilter;

/* loaded from: classes13.dex */
public class SharpenFilterGroup implements IFilterGroup {
    public boolean ifsharpen = true;
    private BlurFilter mBlurFilter;
    private OES2TextureFilter mOES2TextureFilter;
    private Texture2OESFIlter mTexture2OESFilter;
    private USM3FusionFilter mUSM3FusionFilter;

    public SharpenFilterGroup(String str) {
        this.mOES2TextureFilter = new OES2TextureFilter(str);
        this.mUSM3FusionFilter = new USM3FusionFilter(str);
        this.mBlurFilter = new BlurFilter(str);
        this.mTexture2OESFilter = new Texture2OESFIlter(str);
    }

    @Override // com.tencent.thumbplayer.core.postprocessor.group.IFilterGroup
    public void destroyBuffers() {
        this.mOES2TextureFilter.destroyBuffers();
        this.mUSM3FusionFilter.destroyBuffers();
        this.mBlurFilter.destroyBuffers();
        this.mTexture2OESFilter.destroyBuffers();
    }

    @Override // com.tencent.thumbplayer.core.postprocessor.group.IFilterGroup
    public void genOESTexture() {
        OES2TextureFilter oES2TextureFilter = this.mOES2TextureFilter;
        if (oES2TextureFilter == null) {
            throw new RuntimeException("sifeng: OES2TextureFilter(null) generate texture failed");
        }
        oES2TextureFilter.genOESTexture();
    }

    @Override // com.tencent.thumbplayer.core.postprocessor.group.IFilterGroup
    public int getOESTextureid() {
        return this.mOES2TextureFilter.getOESTextureid();
    }

    @Override // com.tencent.thumbplayer.core.postprocessor.group.IFilterGroup
    public void process(SurfaceTexture surfaceTexture, int i16, int i17, int i18, int i19, boolean z16, int i26) {
        if (z16) {
            int iProcess = this.mOES2TextureFilter.process(surfaceTexture, i16, i17, true, false);
            this.mBlurFilter.process(iProcess, i16, i17);
            this.mTexture2OESFilter.process(this.mUSM3FusionFilter.process(iProcess, this.mBlurFilter.getTexid(0), this.mBlurFilter.getTexid(1), this.mBlurFilter.getTexid(2), i16, i17, z16, i26), i18, i19, true);
        } else {
            this.mTexture2OESFilter.process(this.mOES2TextureFilter.process(surfaceTexture, i16, i17, false, false), i18, i19, false);
        }
        GLES20.glFlush();
    }
}
