package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;
import android.widget.RelativeLayout;

/* loaded from: classes13.dex */
public class b8 implements MediaPlayer.OnPreparedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoTextureView f181094a;

    public b8(VideoTextureView videoTextureView) {
        this.f181094a = videoTextureView;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        VideoTextureView videoTextureView = this.f181094a;
        MediaPlayer mediaPlayer2 = videoTextureView.f181044n;
        if (mediaPlayer != mediaPlayer2 && mediaPlayer != null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoTextureView", "another player callback, release now.[%s, %s]", mediaPlayer, mediaPlayer2);
            new z7(videoTextureView, mediaPlayer).start();
            return;
        }
        videoTextureView.f181045o = true;
        videoTextureView.f181046p = mediaPlayer != null ? mediaPlayer.getVideoWidth() : 0;
        videoTextureView.f181047q = mediaPlayer != null ? mediaPlayer.getVideoHeight() : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "on prepared. size [%d, %d] mStartWhenPrepared %b ", Integer.valueOf(videoTextureView.f181046p), Integer.valueOf(videoTextureView.f181047q), Boolean.valueOf(videoTextureView.f181048r));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) videoTextureView.getLayoutParams();
        layoutParams.addRule(13);
        videoTextureView.setLayoutParams(layoutParams);
        if (videoTextureView.f181046p == 0 || videoTextureView.f181047q == 0) {
            if (videoTextureView.f181048r) {
                videoTextureView.f181044n.start();
                videoTextureView.f181048r = false;
                videoTextureView.f181044n.setLooping(videoTextureView.A);
            }
        } else if (videoTextureView.f181048r) {
            videoTextureView.f181044n.start();
            videoTextureView.f181044n.setLooping(videoTextureView.A);
            videoTextureView.f181048r = false;
        }
        r3 r3Var = videoTextureView.f181049s;
        if (r3Var != null) {
            r3Var.onPrepared();
        }
    }
}
