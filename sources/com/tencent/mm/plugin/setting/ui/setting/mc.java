package com.tencent.mm.plugin.setting.ui.setting;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public final class mc implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ SettingsHearingAidAudioCardView f151813a;

    public mc(SettingsHearingAidAudioCardView settingsHearingAidAudioCardView) {
        this.f151813a = settingsHearingAidAudioCardView;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        int i16 = SettingsHearingAidAudioCardView.f150995u;
        this.f151813a.b(false);
    }
}
