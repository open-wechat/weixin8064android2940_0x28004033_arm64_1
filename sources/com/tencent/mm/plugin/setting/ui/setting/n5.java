package com.tencent.mm.plugin.setting.ui.setting;

import android.media.SoundPool;

/* loaded from: classes9.dex */
public final class n5 implements SoundPool.OnLoadCompleteListener {

    /* renamed from: a */
    public final /* synthetic */ SettingMessageRingtoneUI f151841a;

    /* renamed from: b */
    public final /* synthetic */ String f151842b;

    public n5(SettingMessageRingtoneUI settingMessageRingtoneUI, String str) {
        this.f151841a = settingMessageRingtoneUI;
        this.f151842b = str;
    }

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i16, int i17) {
        if (i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingMessageRingtoneUI", "SoundPool load error pathId " + this.f151842b + " status " + i17, null);
            return;
        }
        Integer numValueOf = Integer.valueOf(i16);
        SettingMessageRingtoneUI settingMessageRingtoneUI = this.f151841a;
        settingMessageRingtoneUI.f150855m = numValueOf;
        SoundPool soundPool2 = settingMessageRingtoneUI.f150851f;
        if (soundPool2 != null) {
            soundPool2.play(i16, 1.0f, 1.0f, 0, 0, 1.0f);
        }
    }
}
