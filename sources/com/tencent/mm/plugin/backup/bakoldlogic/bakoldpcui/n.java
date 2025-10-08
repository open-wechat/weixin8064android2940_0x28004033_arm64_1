package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.view.MenuItem;

/* loaded from: classes14.dex */
public class n implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BakOperatingUI f87111d;

    public n(BakOperatingUI bakOperatingUI) {
        this.f87111d = bakOperatingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        BakOperatingUI bakOperatingUI = this.f87111d;
        if (bakOperatingUI.f87069g) {
            bakOperatingUI.Q6();
            return false;
        }
        bakOperatingUI.f87077r = true;
        bakOperatingUI.N6(1);
        return true;
    }
}
