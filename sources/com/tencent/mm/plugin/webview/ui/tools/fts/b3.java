package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.transvoice.ui.SoundWaveView;

/* loaded from: classes13.dex */
public final class b3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ l3 f174347d;

    public b3(l3 l3Var) {
        this.f174347d = l3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        l3 l3Var = this.f174347d;
        gw0.d dVar = l3Var.A;
        if (dVar == null) {
            return true;
        }
        int maxAmplitudeRate = dVar != null ? dVar.getMaxAmplitudeRate() : 0;
        SoundWaveView soundWaveView = l3Var.f174484n;
        if (soundWaveView != null) {
            kotlin.jvm.internal.o.d(soundWaveView);
            if (soundWaveView.getVisibility() == 0) {
                SoundWaveView soundWaveView2 = l3Var.f174484n;
                kotlin.jvm.internal.o.d(soundWaveView2);
                soundWaveView2.i(maxAmplitudeRate);
            }
        }
        return true;
    }
}
