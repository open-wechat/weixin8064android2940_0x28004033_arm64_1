package com.tencent.mm.plugin.luckymoney.ui;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f139046d;

    public y1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f139046d = luckyMoneyDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f139046d;
        luckyMoneyDetailUI.P = (ViewGroup) luckyMoneyDetailUI.findViewById(R.id.j1l);
        fy0.a.b(luckyMoneyDetailUI.P, luckyMoneyDetailUI.H2).d(100, 400L);
        fy0.a.c(luckyMoneyDetailUI.P, luckyMoneyDetailUI.H2).d(100, 400L);
    }
}
