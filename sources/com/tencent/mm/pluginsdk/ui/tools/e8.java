package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class e8 implements MediaPlayer.OnInfoListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoTextureView f181154a;

    public e8(VideoTextureView videoTextureView) {
        this.f181154a = videoTextureView;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i16, int i17) {
        s3 s3Var = this.f181154a.f181052v;
        if (s3Var == null) {
            return false;
        }
        s3Var.k(i16, i17);
        return false;
    }
}
