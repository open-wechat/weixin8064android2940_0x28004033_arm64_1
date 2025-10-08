package com.tencent.mm.plugin.luckymoney.ui;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class l9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138515d;

    public l9(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138515d = luckyMoneyNewDetailUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138515d;
        luckyMoneyNewDetailUI.P = (ViewGroup) luckyMoneyNewDetailUI.findViewById(R.id.j1l);
        fy0.a.b(luckyMoneyNewDetailUI.P, luckyMoneyNewDetailUI.H2).d(100, 400L);
        fy0.a.c(luckyMoneyNewDetailUI.P, luckyMoneyNewDetailUI.H2).d(100, 400L);
    }
}
