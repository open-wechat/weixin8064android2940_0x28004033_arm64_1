package com.tencent.mm.plugin.nearby.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class s0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonalInfoUI f143390d;

    public s0(NearbyPersonalInfoUI nearbyPersonalInfoUI) {
        this.f143390d = nearbyPersonalInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f143390d.finish();
        return true;
    }
}
