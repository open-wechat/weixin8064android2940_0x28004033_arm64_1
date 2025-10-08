package com.tencent.mm.plugin.luckymoney.ui;

import android.os.ResultReceiver;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public final class od implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138632d;

    public od(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138632d = luckyMoneyNewReceiveUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138632d;
        ResultReceiver resultReceiver = luckyMoneyNewReceiveUI.f137624s1;
        if (resultReceiver != null) {
            resultReceiver.send(0, null);
        }
        luckyMoneyNewReceiveUI.finish();
        return false;
    }
}
