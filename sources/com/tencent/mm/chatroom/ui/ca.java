package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes12.dex */
public class ca implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectDateUI f61173d;

    public ca(SelectDateUI selectDateUI) {
        this.f61173d = selectDateUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f61173d.finish();
        return true;
    }
}
