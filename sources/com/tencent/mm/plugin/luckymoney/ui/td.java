package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class td implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138836d;

    /* renamed from: e */
    public final /* synthetic */ a23.b f138837e;

    public td(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI, a23.b bVar) {
        this.f138836d = luckyMoneyNewReceiveUI;
        this.f138837e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f138836d.doSceneProgress(this.f138837e, false);
    }
}
