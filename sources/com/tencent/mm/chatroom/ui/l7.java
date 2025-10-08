package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class l7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61366d;

    public l7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI) {
        this.f61366d = roomStillNotifyMessageManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f61366d.finish();
        return true;
    }
}
