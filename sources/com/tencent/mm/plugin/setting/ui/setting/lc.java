package com.tencent.mm.plugin.setting.ui.setting;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public final class lc implements MediaPlayer.OnPreparedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f151777a;

    public lc(MediaPlayer mediaPlayer) {
        this.f151777a = mediaPlayer;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        try {
            this.f151777a.start();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsHearingAidAudioCardView", e16, "start failed", new Object[0]);
        }
    }
}
