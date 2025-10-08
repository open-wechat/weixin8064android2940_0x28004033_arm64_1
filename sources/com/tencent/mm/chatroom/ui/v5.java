package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class v5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoomAccessVerifyApplicationUI f61580d;

    public v5(RoomAccessVerifyApplicationUI roomAccessVerifyApplicationUI) {
        this.f61580d = roomAccessVerifyApplicationUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f61580d.finish();
        return true;
    }
}
