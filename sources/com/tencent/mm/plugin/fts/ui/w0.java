package com.tencent.mm.plugin.fts.ui;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.transvoice.ui.SoundWaveView;

/* loaded from: classes9.dex */
public class w0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseVoiceSearchUI f129867d;

    public w0(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        this.f129867d = fTSBaseVoiceSearchUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129867d;
        gw0.d dVar = fTSBaseVoiceSearchUI.N;
        if (dVar == null) {
            return true;
        }
        int maxAmplitudeRate = dVar.getMaxAmplitudeRate();
        SoundWaveView soundWaveView = fTSBaseVoiceSearchUI.f129609o;
        if (soundWaveView != null && soundWaveView.getVisibility() == 0) {
            fTSBaseVoiceSearchUI.f129609o.i(maxAmplitudeRate);
        }
        return true;
    }
}
