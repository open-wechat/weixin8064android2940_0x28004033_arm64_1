package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class e6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomAnnouncementUI f61216d;

    public e6(RoomAnnouncementUI roomAnnouncementUI) {
        this.f61216d = roomAnnouncementUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        RoomAnnouncementUI roomAnnouncementUI = this.f61216d;
        roomAnnouncementUI.setResult(0);
        roomAnnouncementUI.finish();
        return true;
    }
}
