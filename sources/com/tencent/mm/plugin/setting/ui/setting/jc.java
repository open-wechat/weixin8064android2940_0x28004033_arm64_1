package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes10.dex */
public final class jc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidAudioCardView f151703d;

    public jc(SettingsHearingAidAudioCardView settingsHearingAidAudioCardView) {
        this.f151703d = settingsHearingAidAudioCardView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f151703d.setHasPlayed(true);
    }
}
