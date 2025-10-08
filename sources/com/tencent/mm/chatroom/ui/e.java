package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatRoomOpenErrorInfoUI f61207d;

    public e(ChatRoomOpenErrorInfoUI chatRoomOpenErrorInfoUI) {
        this.f61207d = chatRoomOpenErrorInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f61207d.finish();
        return false;
    }
}
