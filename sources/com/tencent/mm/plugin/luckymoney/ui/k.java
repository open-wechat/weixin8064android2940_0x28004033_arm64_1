package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyAutoScrollView f138464d;

    public k(LuckyMoneyAutoScrollView luckyMoneyAutoScrollView) {
        this.f138464d = luckyMoneyAutoScrollView;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyAutoScrollView luckyMoneyAutoScrollView = this.f138464d;
        luckyMoneyAutoScrollView.f137272n.setVisibility(8);
        luckyMoneyAutoScrollView.f137273o.setVisibility(8);
        luckyMoneyAutoScrollView.f137274p.setVisibility(8);
        luckyMoneyAutoScrollView.f137269h.setVisibility(8);
        luckyMoneyAutoScrollView.f137270i.setVisibility(8);
        luckyMoneyAutoScrollView.f137271m.setVisibility(8);
        luckyMoneyAutoScrollView.f137275q.setVisibility(0);
        luckyMoneyAutoScrollView.f137276r.setVisibility(0);
        luckyMoneyAutoScrollView.f137277s.setVisibility(0);
        l lVar = luckyMoneyAutoScrollView.f137283y;
        if (lVar != null) {
            lVar.a();
        }
    }
}
