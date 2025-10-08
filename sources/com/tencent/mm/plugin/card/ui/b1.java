package com.tencent.mm.plugin.card.ui;

/* loaded from: classes3.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CardGiftImageUI f89578d;

    public b1(CardGiftImageUI cardGiftImageUI) {
        this.f89578d = cardGiftImageUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        CardGiftImageUI cardGiftImageUI = this.f89578d;
        if (cardGiftImageUI.f89435m.getVisibility() != 0) {
            cardGiftImageUI.f89435m.setVisibility(0);
        }
    }
}
