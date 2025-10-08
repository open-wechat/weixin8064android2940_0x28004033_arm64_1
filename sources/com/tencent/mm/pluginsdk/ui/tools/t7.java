package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class t7 implements MediaPlayer.OnVideoSizeChangedListener {

    /* renamed from: a */
    public final /* synthetic */ VideoSurfaceView f181443a;

    public t7(VideoSurfaceView videoSurfaceView) {
        this.f181443a = videoSurfaceView;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i16, int i17) {
        int videoWidth = mediaPlayer.getVideoWidth();
        VideoSurfaceView videoSurfaceView = this.f181443a;
        videoSurfaceView.f181030i = videoWidth;
        videoSurfaceView.f181031m = mediaPlayer.getVideoHeight();
        int i18 = videoSurfaceView.f181030i;
        int i19 = videoSurfaceView.f181031m;
        VideoSurfaceView.c(videoSurfaceView);
    }
}
