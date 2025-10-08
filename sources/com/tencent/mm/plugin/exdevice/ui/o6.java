package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class o6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f94064d;

    public o6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94064d = exdeviceRankInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f94064d.finish();
        return false;
    }
}
