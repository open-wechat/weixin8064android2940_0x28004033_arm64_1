package com.tencent.mm.plugin.luckymoney.ui;

import android.os.ResultReceiver;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class ej implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138229d;

    public ej(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI) {
        this.f138229d = luckyMoneyNotHookReceiveUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138229d;
        ResultReceiver resultReceiver = luckyMoneyNotHookReceiveUI.f137817s1;
        if (resultReceiver != null) {
            resultReceiver.send(0, null);
        }
        luckyMoneyNotHookReceiveUI.finish();
        return false;
    }
}
