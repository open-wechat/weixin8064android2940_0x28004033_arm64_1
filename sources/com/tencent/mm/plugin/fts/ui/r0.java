package com.tencent.mm.plugin.fts.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class r0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseUI f129841d;

    public r0(FTSBaseUI fTSBaseUI) {
        this.f129841d = fTSBaseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f129841d.finish();
        return true;
    }
}
