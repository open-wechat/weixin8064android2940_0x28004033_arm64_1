package com.tencent.mm.plugin.nearby.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyFriendShowSayHiUI f143350d;

    public m(NearbyFriendShowSayHiUI nearbyFriendShowSayHiUI) {
        this.f143350d = nearbyFriendShowSayHiUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        NearbyFriendShowSayHiUI nearbyFriendShowSayHiUI = this.f143350d;
        nearbyFriendShowSayHiUI.hideVKB();
        nearbyFriendShowSayHiUI.finish();
        return true;
    }
}
