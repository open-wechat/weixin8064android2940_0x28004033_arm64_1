package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes9.dex */
public class gb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectServiceNotifySenderUI f61260d;

    public gb(SelectServiceNotifySenderUI selectServiceNotifySenderUI) {
        this.f61260d = selectServiceNotifySenderUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        SelectServiceNotifySenderUI selectServiceNotifySenderUI = this.f61260d;
        selectServiceNotifySenderUI.setResult(0, intent);
        selectServiceNotifySenderUI.finish();
        return true;
    }
}
