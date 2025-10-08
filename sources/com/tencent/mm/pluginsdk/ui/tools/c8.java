package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;
import java.io.IOException;

/* loaded from: classes13.dex */
public class c8 implements MediaPlayer.OnSeekCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoTextureView f181113a;

    public c8(VideoTextureView videoTextureView) {
        this.f181113a = videoTextureView;
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Integer numValueOf = Integer.valueOf(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : -1);
        VideoTextureView videoTextureView = this.f181113a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "video seek complete curPos[%d] mStartWhenPrepared[%b] pauseWhenUpdated[%b]", numValueOf, Boolean.valueOf(videoTextureView.f181048r), Boolean.valueOf(videoTextureView.K));
        if (!videoTextureView.f181048r) {
            videoTextureView.pause();
        } else if (videoTextureView.K) {
            return;
        } else {
            videoTextureView.start();
        }
        t3 t3Var = videoTextureView.f181051u;
        if (t3Var != null) {
            t3Var.r(videoTextureView.f181048r);
        }
        videoTextureView.I = 0L;
    }
}
