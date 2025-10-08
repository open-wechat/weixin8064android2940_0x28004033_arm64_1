package com.tencent.mm.plugin.card.ui;

import android.widget.ProgressBar;
import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes3.dex */
public class d2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CardGiftVideoUI f89598d;

    public d2(CardGiftVideoUI cardGiftVideoUI) {
        this.f89598d = cardGiftVideoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        CardGiftVideoUI cardGiftVideoUI = this.f89598d;
        ProgressBar progressBar = cardGiftVideoUI.f89478q;
        if (progressBar != null && progressBar.getVisibility() != 8) {
            cardGiftVideoUI.f89478q.setVisibility(8);
        }
        MMPinProgressBtn mMPinProgressBtn = cardGiftVideoUI.f89479r;
        if (mMPinProgressBtn == null || mMPinProgressBtn.getVisibility() == 8) {
            return;
        }
        cardGiftVideoUI.f89479r.setVisibility(8);
    }
}
