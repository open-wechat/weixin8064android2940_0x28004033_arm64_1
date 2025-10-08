package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class ob implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138631d;

    public ob(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138631d = luckyMoneyNewPrepareUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f138631d.finish();
    }
}
