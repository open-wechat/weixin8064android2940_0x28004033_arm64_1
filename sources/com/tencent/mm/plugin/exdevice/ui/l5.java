package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class l5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankDataSourceUI f94011d;

    public l5(ExdeviceRankDataSourceUI exdeviceRankDataSourceUI) {
        this.f94011d = exdeviceRankDataSourceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = ExdeviceRankDataSourceUI.f93785g;
        this.f94011d.finish();
        return true;
    }
}
