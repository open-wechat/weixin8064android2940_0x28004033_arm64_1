package com.tencent.mm.plugin.expt.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptAppDebugUI f94283d;

    public a(ExptAppDebugUI exptAppDebugUI) {
        this.f94283d = exptAppDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f94283d.finish();
        return true;
    }
}
