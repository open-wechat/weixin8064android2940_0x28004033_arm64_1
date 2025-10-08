package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class i2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ InviteMMFBFriendsUI f69596d;

    public i2(InviteMMFBFriendsUI inviteMMFBFriendsUI) {
        this.f69596d = inviteMMFBFriendsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        InviteMMFBFriendsUI inviteMMFBFriendsUI = this.f69596d;
        inviteMMFBFriendsUI.hideVKB();
        inviteMMFBFriendsUI.finish();
        return true;
    }
}
