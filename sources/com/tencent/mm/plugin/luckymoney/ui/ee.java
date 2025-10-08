package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ee implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138222d;

    public ee(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138222d = luckyMoneyNewReceiveUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f138222d.f137631w;
        if (view != null) {
            view.setBackgroundResource(R.color.a9e);
        }
    }
}
