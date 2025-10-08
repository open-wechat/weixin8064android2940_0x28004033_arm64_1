package com.tencent.mm.plugin.voiceprint.ui;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class t0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintVolumeMeter f166220d;

    public t0(VoicePrintVolumeMeter voicePrintVolumeMeter) {
        this.f166220d = voicePrintVolumeMeter;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        VoicePrintVolumeMeter voicePrintVolumeMeter = this.f166220d;
        if (voicePrintVolumeMeter.f166166r) {
            if (voicePrintVolumeMeter.f166165q) {
                voicePrintVolumeMeter.f166163o *= VoicePrintVolumeMeter.f166153w + 1.0f;
            } else {
                voicePrintVolumeMeter.f166163o *= 1.0f - VoicePrintVolumeMeter.f166154x;
            }
            voicePrintVolumeMeter.postInvalidate();
        }
        return voicePrintVolumeMeter.f166166r;
    }
}
