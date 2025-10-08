package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class y7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFBFriendUI f69972d;

    public y7(MMFBFriendUI mMFBFriendUI) {
        this.f69972d = mMFBFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MMFBFriendUI mMFBFriendUI = this.f69972d;
        mMFBFriendUI.hideVKB();
        mMFBFriendUI.finish();
        return true;
    }
}
