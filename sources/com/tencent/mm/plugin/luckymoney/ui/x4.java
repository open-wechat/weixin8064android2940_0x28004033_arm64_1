package com.tencent.mm.plugin.luckymoney.ui;

import android.graphics.Rect;

/* loaded from: classes10.dex */
public class x4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f139005d;

    public x4(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI) {
        this.f139005d = luckyMoneyHistoryEnvelopeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Rect rect = new Rect();
        LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI = this.f139005d;
        luckyMoneyHistoryEnvelopeUI.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        luckyMoneyHistoryEnvelopeUI.f137428e = (rect.width() - (ba5.c.a(8) * 3)) / 2;
        int i16 = luckyMoneyHistoryEnvelopeUI.f137428e;
        luckyMoneyHistoryEnvelopeUI.f137429f = (int) (i16 * 1.9844f);
        luckyMoneyHistoryEnvelopeUI.f137430g = i16 - (ba5.c.a(8) * 2);
        int i17 = luckyMoneyHistoryEnvelopeUI.f137430g;
        luckyMoneyHistoryEnvelopeUI.f137431h = (int) (i17 * 1.656f);
        luckyMoneyHistoryEnvelopeUI.f137432i = (int) (i17 * 1.38f);
        luckyMoneyHistoryEnvelopeUI.f137433m = (int) (i17 / 2.9f);
        int i18 = (int) (i17 / 1.1f);
        luckyMoneyHistoryEnvelopeUI.f137434n = i18;
        luckyMoneyHistoryEnvelopeUI.f137435o = (int) (i18 * 1.656f);
        luckyMoneyHistoryEnvelopeUI.f137438r = (int) (i18 * 1.38f);
        luckyMoneyHistoryEnvelopeUI.f137439s = (int) (i18 / 2.9f);
        luckyMoneyHistoryEnvelopeUI.f137436p = i17;
        luckyMoneyHistoryEnvelopeUI.f137437q = (int) (i17 * 1.72f);
    }
}
