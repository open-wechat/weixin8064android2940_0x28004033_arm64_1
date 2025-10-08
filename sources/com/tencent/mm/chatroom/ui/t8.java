package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class t8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SeeRoomManagerUI f61540d;

    public t8(SeeRoomManagerUI seeRoomManagerUI) {
        this.f61540d = seeRoomManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f61540d.finish();
        return true;
    }
}
