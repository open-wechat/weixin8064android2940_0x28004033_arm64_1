package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f138251d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyAutoScrollItem f138252e;

    public f(LuckyMoneyAutoScrollItem luckyMoneyAutoScrollItem, long j16) {
        this.f138252e = luckyMoneyAutoScrollItem;
        this.f138251d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f138252e.f137263h = new e(this, this.f138251d, 50L).start();
    }
}
