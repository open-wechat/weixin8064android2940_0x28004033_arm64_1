package com.tencent.mm.plugin.fts.ui.widget;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes15.dex */
public class a1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoiceInputLayout f129897d;

    public a1(VoiceInputLayout voiceInputLayout) {
        this.f129897d = voiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        VoiceInputLayout voiceInputLayout = this.f129897d;
        gw0.d dVar = voiceInputLayout.f129886e;
        if (dVar == null) {
            return true;
        }
        int maxAmplitudeRate = dVar.getMaxAmplitudeRate();
        if (voiceInputLayout.f129887f == 2) {
            voiceInputLayout.i(maxAmplitudeRate);
        }
        return true;
    }
}
