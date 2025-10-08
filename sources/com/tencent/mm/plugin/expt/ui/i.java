package com.tencent.mm.plugin.expt.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptDebugUI f94299d;

    public i(ExptDebugUI exptDebugUI) {
        this.f94299d = exptDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f94299d.finish();
        return true;
    }
}
