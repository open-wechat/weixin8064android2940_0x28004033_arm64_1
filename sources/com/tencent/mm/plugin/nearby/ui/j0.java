package com.tencent.mm.plugin.nearby.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class j0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyFriendsUI f143324d;

    public j0(NearbyFriendsUI nearbyFriendsUI) {
        this.f143324d = nearbyFriendsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f143324d.finish();
        return true;
    }
}
