package com.tencent.mm.plugin.voiceprint.ui;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class b implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseVoicePrintUI f166176d;

    public b(BaseVoicePrintUI baseVoicePrintUI) {
        this.f166176d = baseVoicePrintUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16;
        BaseVoicePrintUI baseVoicePrintUI = this.f166176d;
        xc4.d0 d0Var = baseVoicePrintUI.f166111m;
        if (d0Var == null) {
            return true;
        }
        dw0.m0 m0Var = d0Var.f422391a;
        if (m0Var != null) {
            int iD = m0Var.d();
            if (iD > xc4.d0.f422390h) {
                xc4.d0.f422390h = iD;
            }
            i16 = (iD * 100) / xc4.d0.f422390h;
        } else {
            i16 = 0;
        }
        float f16 = i16;
        baseVoicePrintUI.getClass();
        if (f16 < 10.0f) {
            f16 = 10.0f;
        }
        if (f16 > 100.0f) {
            f16 = 100.0f;
        }
        baseVoicePrintUI.f166109h.setVolume(f16 / 100.0f);
        return true;
    }
}
