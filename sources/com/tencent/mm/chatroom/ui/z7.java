package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class z7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomUpgradeUI f61653d;

    public z7(RoomUpgradeUI roomUpgradeUI) {
        this.f61653d = roomUpgradeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f61653d.finish();
        return true;
    }
}
