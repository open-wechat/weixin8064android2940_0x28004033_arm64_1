package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Message;
import com.tencent.mm.transvoice.ui.SoundWaveView;

/* loaded from: classes7.dex */
public final class jd implements wk.v {

    /* renamed from: a */
    public final /* synthetic */ SettingsHearingAidTestEnvironmentUI f151704a;

    public jd(SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI) {
        this.f151704a = settingsHearingAidTestEnvironmentUI;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsHearingAidTestEnvironmentUI", "audioDetect onRecError: " + i16 + ", " + i17, null);
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        i90.p0 p0Var = (i90.p0) bv4.n0.c(i90.p0.class);
        SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI = this.f151704a;
        long j16 = settingsHearingAidTestEnvironmentUI.f151048q;
        ((up3.t) p0Var).getClass();
        int iEstAmbSoundLevel = WaveAudioHAid.EstAmbSoundLevel(j16, bArr, com.tencent.mapsdk.internal.km.f31538e, 16000, 1);
        if (iEstAmbSoundLevel == -100 || iEstAmbSoundLevel == -200) {
            return;
        }
        settingsHearingAidTestEnvironmentUI.f151047p.add(Integer.valueOf(iEstAmbSoundLevel));
        double d16 = iEstAmbSoundLevel;
        settingsHearingAidTestEnvironmentUI.getClass();
        double d17 = 1;
        double d18 = 2;
        int iMax = Math.max((int) (Math.max((Math.tanh((d16 - (-20.0d)) / 8.0d) + d17) / d18, (((Math.tanh((-10) / 8.0d) + d17) / d18) / 30) * (60 + d16)) * 100), 1);
        if (settingsHearingAidTestEnvironmentUI.f151047p.size() % 2 == 0) {
            SoundWaveView soundWaveView = settingsHearingAidTestEnvironmentUI.f151041g;
            if (soundWaveView == null) {
                kotlin.jvm.internal.o.o("newVoice2txtTxtReactWave");
                throw null;
            }
            soundWaveView.i(iMax);
        }
        if (settingsHearingAidTestEnvironmentUI.f151047p.size() == 20) {
            Message message = new Message();
            message.obj = Boolean.valueOf(((float) ((int) ph5.n0.J(settingsHearingAidTestEnvironmentUI.f151047p))) < settingsHearingAidTestEnvironmentUI.f151046o);
            settingsHearingAidTestEnvironmentUI.f151051t.sendMessage(message);
            settingsHearingAidTestEnvironmentUI.f151047p.clear();
        }
    }
}
