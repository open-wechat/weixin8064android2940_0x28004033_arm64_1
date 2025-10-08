package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes13.dex */
public class w3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoiceInputLayout f181575d;

    public w3(VoiceInputLayout voiceInputLayout) {
        this.f181575d = voiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        VoiceInputLayout voiceInputLayout = this.f181575d;
        gw0.v vVar = voiceInputLayout.f179563e;
        if (vVar == null) {
            return true;
        }
        int maxAmplitudeRate = vVar.getMaxAmplitudeRate();
        if (voiceInputLayout.f179565g == 2) {
            voiceInputLayout.e(maxAmplitudeRate);
        }
        return true;
    }
}
