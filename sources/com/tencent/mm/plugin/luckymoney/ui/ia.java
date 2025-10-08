package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class ia implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138401d;

    public ia(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138401d = luckyMoneyNewPrepareUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppCompatActivity context = this.f138401d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((vc) d05.z.f207384a.a(context).a(vc.class)).B3(true);
    }
}
