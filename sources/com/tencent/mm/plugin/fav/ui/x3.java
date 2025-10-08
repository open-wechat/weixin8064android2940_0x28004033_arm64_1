package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class x3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ FavPostVoiceUI f95906d;

    public x3(FavPostVoiceUI favPostVoiceUI) {
        this.f95906d = favPostVoiceUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16;
        FavPostVoiceUI favPostVoiceUI = this.f95906d;
        wk.y0 y0Var = (wk.y0) favPostVoiceUI.f94844x;
        int i17 = 0;
        if (y0Var.f392717e == 1) {
            int iA = y0Var.f392714b.a();
            if (iA > wk.y0.f392712f) {
                wk.y0.f392712f = iA;
            }
            i16 = (iA * 100) / wk.y0.f392712f;
        } else {
            i16 = 0;
        }
        while (true) {
            int[] iArr = FavPostVoiceUI.E;
            if (i17 >= 7) {
                break;
            }
            int[] iArr2 = FavPostVoiceUI.D;
            if (i16 >= iArr2[i17] && i16 < iArr2[i17 + 1]) {
                favPostVoiceUI.f94838r.setBackgroundResource(iArr[i17]);
                break;
            }
            i17++;
        }
        return true;
    }
}
