package com.tencent.mm.plugin.setting.ui.setting;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public final class re implements MediaPlayer.OnPreparedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f151977a;

    public re(MediaPlayer mediaPlayer) {
        this.f151977a = mediaPlayer;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidVolumeConfirmUI", "SettingsHearingAidVolumeConfirmUI current time is " + System.currentTimeMillis() + " start", null);
            this.f151977a.start();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsHearingAidVolumeConfirmUI", e16, "start failed", new Object[0]);
        }
    }
}
