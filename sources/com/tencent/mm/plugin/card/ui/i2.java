package com.tencent.mm.plugin.card.ui;

/* loaded from: classes13.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageUI f89649d;

    public i2(CardHomePageUI cardHomePageUI) {
        this.f89649d = cardHomePageUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = CardHomePageUI.Q;
        CardHomePageUI cardHomePageUI = this.f89649d;
        cardHomePageUI.N6();
        if (cardHomePageUI.f89271r == null) {
            cardHomePageUI.N6();
        }
        ru0.e eVar = cardHomePageUI.f89271r;
        if (eVar != null) {
            ((ru0.p) eVar).i(cardHomePageUI.f89275v, true);
            com.tencent.mm.plugin.report.service.c1.e(22, 10);
        }
        cardHomePageUI.P = true;
    }
}
