package com.tencent.mm.plugin.card.ui;

import com.tencent.mm.ui.tools.m5;

/* loaded from: classes3.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f89584d;

    /* renamed from: e */
    public final /* synthetic */ CardGiftImageUI f89585e;

    public c1(CardGiftImageUI cardGiftImageUI, String str) {
        this.f89585e = cardGiftImageUI;
        this.f89584d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        CardGiftImageUI cardGiftImageUI = this.f89585e;
        if (cardGiftImageUI.f89435m.getVisibility() != 8) {
            cardGiftImageUI.f89435m.setVisibility(8);
        }
        cardGiftImageUI.f89431f = this.f89584d;
        cardGiftImageUI.getClass();
        m5 m5Var = new m5(cardGiftImageUI);
        cardGiftImageUI.f89437o = m5Var;
        m5Var.f197255f = new w0(cardGiftImageUI);
        m5Var.f197256g = new x0(cardGiftImageUI);
        cardGiftImageUI.f89445w.notifyDataSetChanged();
    }
}
