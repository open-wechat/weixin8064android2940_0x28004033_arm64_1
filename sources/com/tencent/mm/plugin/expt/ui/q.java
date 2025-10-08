package com.tencent.mm.plugin.expt.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptHitDebugUI f94309d;

    public q(ExptHitDebugUI exptHitDebugUI) {
        this.f94309d = exptHitDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f94309d.finish();
        return true;
    }
}
