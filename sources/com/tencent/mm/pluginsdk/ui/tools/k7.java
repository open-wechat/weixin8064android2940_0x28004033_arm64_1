package com.tencent.mm.pluginsdk.ui.tools;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* loaded from: classes13.dex */
public class k7 implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoPlayerTextureView f181303d;

    public k7(VideoPlayerTextureView videoPlayerTextureView) {
        this.f181303d = videoPlayerTextureView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.f181303d.F(surfaceTexture, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        VideoPlayerTextureView videoPlayerTextureView = this.f181303d;
        com.tencent.mm.sdk.platformtools.m2.j(videoPlayerTextureView.f181006h, "onSurfaceTextureDestroyed %d surface[%d] destroyed ", Integer.valueOf(videoPlayerTextureView.hashCode()), Integer.valueOf(surfaceTexture.hashCode()));
        videoPlayerTextureView.I(videoPlayerTextureView.f181015t);
        videoPlayerTextureView.f181015t = null;
        videoPlayerTextureView.D = false;
        videoPlayerTextureView.E = false;
        if (videoPlayerTextureView.f181008m == null) {
            videoPlayerTextureView.D = false;
        } else if (videoPlayerTextureView.isPlaying()) {
            videoPlayerTextureView.D = true;
            videoPlayerTextureView.f181008m.f();
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        VideoPlayerTextureView videoPlayerTextureView = this.f181303d;
        String str = videoPlayerTextureView.f181006h;
        surfaceTexture.hashCode();
        videoPlayerTextureView.J();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f181303d.G(surfaceTexture);
    }
}
