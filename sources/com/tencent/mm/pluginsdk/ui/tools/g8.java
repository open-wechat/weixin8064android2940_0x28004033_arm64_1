package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class g8 implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoTextureView f181203a;

    public g8(VideoTextureView videoTextureView) {
        this.f181203a = videoTextureView;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoTextureView", "Error: " + i16 + "," + i17, null);
        r3 r3Var = this.f181203a.f181049s;
        if (r3Var == null) {
            return true;
        }
        r3Var.onError(i16, i17);
        return true;
    }
}
