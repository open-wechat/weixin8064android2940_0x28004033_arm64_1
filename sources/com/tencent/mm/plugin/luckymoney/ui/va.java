package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class va implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138917d;

    public va(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138917d = luckyMoneyNewPrepareUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f138917d.finish();
        return true;
    }
}
