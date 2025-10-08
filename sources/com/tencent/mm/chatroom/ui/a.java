package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatRoomBindAppUI f61080d;

    public a(ChatRoomBindAppUI chatRoomBindAppUI) {
        this.f61080d = chatRoomBindAppUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f61080d.finish();
        return true;
    }
}
