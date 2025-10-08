package com.tencent.mm.plugin.card.ui;

import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes3.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f89752d;

    /* renamed from: e */
    public final /* synthetic */ int f89753e;

    /* renamed from: f */
    public final /* synthetic */ CardGiftVideoUI f89754f;

    public q1(CardGiftVideoUI cardGiftVideoUI, int i16, int i17) {
        this.f89754f = cardGiftVideoUI;
        this.f89752d = i16;
        this.f89753e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        CardGiftVideoUI cardGiftVideoUI = this.f89754f;
        MMPinProgressBtn mMPinProgressBtn = cardGiftVideoUI.f89479r;
        if (mMPinProgressBtn != null) {
            int i16 = this.f89752d;
            if (i16 == 0) {
                mMPinProgressBtn.setVisibility(8);
                return;
            }
            if (mMPinProgressBtn.getVisibility() != 0) {
                cardGiftVideoUI.f89479r.setVisibility(0);
            }
            int i17 = this.f89753e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftVideoUI", "update progress %d %d", Integer.valueOf(i17), Integer.valueOf(i16));
            if (cardGiftVideoUI.f89479r.getMax() != i16 && i16 > 0) {
                cardGiftVideoUI.f89479r.setMax(i16);
            }
            cardGiftVideoUI.f89479r.setProgress(i17);
        }
    }
}
