package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyAutoScrollView f138418d;

    public j(LuckyMoneyAutoScrollView luckyMoneyAutoScrollView) {
        this.f138418d = luckyMoneyAutoScrollView;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyAutoScrollView luckyMoneyAutoScrollView = this.f138418d;
        luckyMoneyAutoScrollView.f137272n.setVisibility(0);
        luckyMoneyAutoScrollView.f137273o.setVisibility(0);
        luckyMoneyAutoScrollView.f137274p.setVisibility(0);
        luckyMoneyAutoScrollView.f137269h.b();
        luckyMoneyAutoScrollView.f137270i.b();
        luckyMoneyAutoScrollView.f137271m.b();
    }
}
