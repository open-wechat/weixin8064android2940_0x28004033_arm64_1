package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class w7 implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ VideoSurfaceView f181497a;

    public w7(VideoSurfaceView videoSurfaceView) {
        this.f181497a = videoSurfaceView;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        r3 r3Var = this.f181497a.f181033o;
        if (r3Var == null) {
            return true;
        }
        r3Var.onError(i16, i17);
        return true;
    }
}
