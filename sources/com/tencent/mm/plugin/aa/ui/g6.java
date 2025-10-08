package com.tencent.mm.plugin.aa.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class g6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68473d;

    public g6(PaylistAAUI paylistAAUI) {
        this.f68473d = paylistAAUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f68473d.finish();
        return false;
    }
}
