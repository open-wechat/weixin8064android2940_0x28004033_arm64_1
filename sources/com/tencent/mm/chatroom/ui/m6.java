package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class m6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoomInfoDetailUI f61384d;

    public m6(RoomInfoDetailUI roomInfoDetailUI) {
        this.f61384d = roomInfoDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f61384d.finish();
        return true;
    }
}
