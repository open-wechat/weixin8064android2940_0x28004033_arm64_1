package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class v7 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ VideoSurfaceView f181473a;

    public v7(VideoSurfaceView videoSurfaceView) {
        this.f181473a = videoSurfaceView;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        VideoSurfaceView videoSurfaceView = this.f181473a;
        r3 r3Var = videoSurfaceView.f181033o;
        if (r3Var != null) {
            r3Var.p(videoSurfaceView.f181028g.getCurrentPosition(), videoSurfaceView.f181028g.getDuration());
            videoSurfaceView.f181033o.onCompletion();
        }
    }
}
