package com.tencent.mm.pluginsdk.ui.tools;

import android.media.MediaPlayer;

/* loaded from: classes4.dex */
public class z7 extends Thread {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f181547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoTextureView f181548e;

    public z7(VideoTextureView videoTextureView, MediaPlayer mediaPlayer) {
        this.f181548e = videoTextureView;
        this.f181547d = mediaPlayer;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f181547d;
        if (mediaPlayer != null) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d another thread to release player[%s]", Integer.valueOf(this.f181548e.hashCode()), mediaPlayer);
                mediaPlayer.stop();
                mediaPlayer.release();
            } catch (Exception unused) {
            }
        }
    }
}
