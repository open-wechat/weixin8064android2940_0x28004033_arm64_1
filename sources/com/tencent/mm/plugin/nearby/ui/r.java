package com.tencent.mm.plugin.nearby.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyFriendsIntroUI f143376d;

    public r(NearbyFriendsIntroUI nearbyFriendsIntroUI) {
        this.f143376d = nearbyFriendsIntroUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        NearbyFriendsIntroUI nearbyFriendsIntroUI = this.f143376d;
        nearbyFriendsIntroUI.hideVKB();
        nearbyFriendsIntroUI.finish();
        return true;
    }
}
