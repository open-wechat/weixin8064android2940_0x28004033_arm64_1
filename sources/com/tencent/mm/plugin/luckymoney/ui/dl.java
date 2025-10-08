package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class dl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138196d;

    public dl(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI) {
        this.f138196d = luckyMoneyPickEnvelopeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[setRightTextOptionMenu] click liteApp exchange tv", null);
        this.f138196d.U6();
        return false;
    }
}
