package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class ji implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a23.b f138441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138442e;

    public ji(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI, a23.b bVar) {
        this.f138442e = luckyMoneyNotHookReceiveUI;
        this.f138441d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f138442e.doSceneProgress(this.f138441d, false);
    }
}
