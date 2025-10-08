package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;
import android.view.SurfaceHolder;

/* loaded from: classes13.dex */
public class x7 implements SurfaceHolder.Callback {

    /* renamed from: d */
    public final /* synthetic */ VideoSurfaceView f181509d;

    public x7(VideoSurfaceView videoSurfaceView) {
        this.f181509d = videoSurfaceView;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) throws IllegalStateException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoSurfaceView", "on surface changed %d*%d", Integer.valueOf(i17), Integer.valueOf(i18));
        VideoSurfaceView videoSurfaceView = this.f181509d;
        MediaPlayer mediaPlayer = videoSurfaceView.f181028g;
        if (mediaPlayer != null && videoSurfaceView.f181029h && videoSurfaceView.f181030i == i17 && videoSurfaceView.f181031m == i18) {
            mediaPlayer.start();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoSurfaceView", "on surface created", null);
        VideoSurfaceView videoSurfaceView = this.f181509d;
        videoSurfaceView.f181027f = surfaceHolder;
        videoSurfaceView.d();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoSurfaceView", "on surface destroyed", null);
        VideoSurfaceView videoSurfaceView = this.f181509d;
        videoSurfaceView.f181027f = null;
        MediaPlayer mediaPlayer = videoSurfaceView.f181028g;
        if (mediaPlayer != null) {
            videoSurfaceView.f181033o.p(mediaPlayer.getCurrentPosition(), videoSurfaceView.f181028g.getDuration());
            videoSurfaceView.f181028g.reset();
            videoSurfaceView.f181028g.release();
            videoSurfaceView.f181028g = null;
        }
    }
}
