package com.tencent.mm.plugin.setting.ui.setting;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public final class qe implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ SettingsHearingAidVolumeConfirmUI f151934a;

    public qe(SettingsHearingAidVolumeConfirmUI settingsHearingAidVolumeConfirmUI) {
        this.f151934a = settingsHearingAidVolumeConfirmUI;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsHearingAidVolumeConfirmUI", "MediaPlayer error: what=" + i16 + " extra=" + i17, null);
        int i18 = SettingsHearingAidVolumeConfirmUI.f151076t;
        this.f151934a.L6();
        return true;
    }
}
