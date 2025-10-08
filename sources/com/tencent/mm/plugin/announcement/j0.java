package com.tencent.mm.plugin.announcement;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class j0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoomCardUI f70359d;

    public j0(RoomCardUI roomCardUI) {
        this.f70359d = roomCardUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = RoomCardUI.f70320y;
        this.f70359d.N6();
        return true;
    }
}
