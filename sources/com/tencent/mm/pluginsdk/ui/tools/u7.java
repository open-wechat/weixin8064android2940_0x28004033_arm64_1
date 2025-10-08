package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class u7 implements MediaPlayer.OnPreparedListener {

    /* renamed from: a */
    public final /* synthetic */ VideoSurfaceView f181463a;

    public u7(VideoSurfaceView videoSurfaceView) {
        this.f181463a = videoSurfaceView;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        VideoSurfaceView videoSurfaceView = this.f181463a;
        videoSurfaceView.f181029h = true;
        r3 r3Var = videoSurfaceView.f181033o;
        if (r3Var != null) {
            r3Var.onPrepared();
        }
        videoSurfaceView.f181030i = mediaPlayer.getVideoWidth();
        videoSurfaceView.f181031m = mediaPlayer.getVideoHeight();
        VideoSurfaceView.c(videoSurfaceView);
        if (videoSurfaceView.f181030i == 0 || videoSurfaceView.f181031m == 0) {
            if (videoSurfaceView.f181032n) {
                videoSurfaceView.f181028g.start();
                videoSurfaceView.f181032n = false;
                return;
            }
            return;
        }
        if (videoSurfaceView.f181032n) {
            videoSurfaceView.f181028g.start();
            videoSurfaceView.f181032n = false;
        }
    }
}
