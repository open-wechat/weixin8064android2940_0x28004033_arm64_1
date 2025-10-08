package com.tencent.mm.plugin.expt.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class a0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KvInfoUI f94284d;

    public a0(KvInfoUI kvInfoUI) {
        this.f94284d = kvInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f94284d.finish();
        return true;
    }
}
