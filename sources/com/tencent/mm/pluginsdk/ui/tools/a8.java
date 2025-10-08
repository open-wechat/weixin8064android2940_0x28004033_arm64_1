package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;
import android.widget.RelativeLayout;

/* loaded from: classes13.dex */
public class a8 implements MediaPlayer.OnVideoSizeChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoTextureView f181068a;

    public a8(VideoTextureView videoTextureView) {
        this.f181068a = videoTextureView;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i16, int i17) {
        MediaPlayer mediaPlayer2;
        VideoTextureView videoTextureView = this.f181068a;
        try {
            mediaPlayer2 = videoTextureView.f181044n;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoTextureView", e16, "on video size changed error[%d, %d]", Integer.valueOf(i16), Integer.valueOf(i17));
        }
        if (mediaPlayer != mediaPlayer2) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoTextureView", "another player on video size changed, return now.[%s, %s]", mediaPlayer, mediaPlayer2);
            return;
        }
        videoTextureView.f181046p = mediaPlayer.getVideoWidth();
        videoTextureView.f181047q = mediaPlayer.getVideoHeight();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "on size change size:( " + videoTextureView.f181046p + " , " + videoTextureView.f181047q + " )", null);
        r3 r3Var = videoTextureView.f181049s;
        if (r3Var != null) {
            r3Var.R4(videoTextureView.f181046p, videoTextureView.f181047q);
        }
        int i18 = VideoTextureView.R;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) videoTextureView.getLayoutParams();
        layoutParams.addRule(13);
        videoTextureView.setLayoutParams(layoutParams);
    }
}
