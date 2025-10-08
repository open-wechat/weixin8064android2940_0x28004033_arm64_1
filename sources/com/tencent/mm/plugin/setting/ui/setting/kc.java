package com.tencent.mm.plugin.setting.ui.setting;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public final class kc implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ SettingsHearingAidAudioCardView f151739a;

    public kc(SettingsHearingAidAudioCardView settingsHearingAidAudioCardView) {
        this.f151739a = settingsHearingAidAudioCardView;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsHearingAidAudioCardView", "MediaPlayer error: what=" + i16 + " extra=" + i17, null);
        int i18 = SettingsHearingAidAudioCardView.f150995u;
        this.f151739a.b(false);
        return true;
    }
}
