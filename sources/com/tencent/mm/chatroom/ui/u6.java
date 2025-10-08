package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class u6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomSpecialFollowMemberManagerUI f61555d;

    public u6(RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI) {
        this.f61555d = roomSpecialFollowMemberManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f61555d.finish();
        return true;
    }
}
