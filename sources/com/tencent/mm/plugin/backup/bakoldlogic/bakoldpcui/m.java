package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.view.MenuItem;

/* loaded from: classes14.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BakOperatingUI f87110d;

    public m(BakOperatingUI bakOperatingUI) {
        this.f87110d = bakOperatingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        BakOperatingUI bakOperatingUI = this.f87110d;
        if (bakOperatingUI.f87069g) {
            return true;
        }
        bakOperatingUI.f87077r = true;
        bakOperatingUI.N6(1);
        return true;
    }
}
