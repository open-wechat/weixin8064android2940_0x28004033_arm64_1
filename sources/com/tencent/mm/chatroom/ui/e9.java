package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class e9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeeRoomMemberUI f61219d;

    public e9(SeeRoomMemberUI seeRoomMemberUI) {
        this.f61219d = seeRoomMemberUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SeeRoomMemberUI seeRoomMemberUI = this.f61219d;
        seeRoomMemberUI.setResult(0);
        seeRoomMemberUI.finish();
        return true;
    }
}
