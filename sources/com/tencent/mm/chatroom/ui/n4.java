package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class n4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ModRemarkRoomNameUI f61408d;

    public n4(ModRemarkRoomNameUI modRemarkRoomNameUI) {
        this.f61408d = modRemarkRoomNameUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f61408d.finish();
        return true;
    }
}
