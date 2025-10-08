package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class j1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DelChatroomMemberUI f61308d;

    public j1(DelChatroomMemberUI delChatroomMemberUI) {
        this.f61308d = delChatroomMemberUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        DelChatroomMemberUI delChatroomMemberUI = this.f61308d;
        if (delChatroomMemberUI.f60808o == 1) {
            DelChatroomMemberUI.L6(delChatroomMemberUI, delChatroomMemberUI.f60813t, delChatroomMemberUI.f60809p, delChatroomMemberUI.f60805i, delChatroomMemberUI.f60802f.getCount(), 0, 1, "");
        }
        this.f61308d.finish();
        return true;
    }
}
