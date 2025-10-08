package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class f8 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoTextureView f181179a;

    public f8(VideoTextureView videoTextureView) {
        this.f181179a = videoTextureView;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "video on completion", null);
        long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
        VideoTextureView videoTextureView = this.f181179a;
        videoTextureView.f181055y = jI1;
        r3 r3Var = videoTextureView.f181049s;
        if (r3Var != null) {
            r3Var.onCompletion();
        }
    }
}
