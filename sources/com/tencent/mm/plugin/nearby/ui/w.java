package com.tencent.mm.plugin.nearby.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes9.dex */
public class w implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyFriendsUI f143395d;

    public w(NearbyFriendsUI nearbyFriendsUI) {
        this.f143395d = nearbyFriendsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f143395d, 1, false);
        i1Var.f198469q = new u(this);
        i1Var.f198461i = new v(this);
        i1Var.u();
        return true;
    }
}
