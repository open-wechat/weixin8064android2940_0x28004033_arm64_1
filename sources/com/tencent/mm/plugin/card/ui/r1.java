package com.tencent.mm.plugin.card.ui;

/* loaded from: classes3.dex */
public class r1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f89767d;

    /* renamed from: e */
    public final /* synthetic */ CardGiftVideoUI f89768e;

    public r1(CardGiftVideoUI cardGiftVideoUI, String str) {
        this.f89768e = cardGiftVideoUI;
        this.f89767d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        CardGiftVideoUI cardGiftVideoUI = this.f89768e;
        cardGiftVideoUI.f89476o.setVisibility(8);
        String str = this.f89767d;
        cardGiftVideoUI.f89471g = str;
        cardGiftVideoUI.K6(str);
        cardGiftVideoUI.L6();
    }
}
