package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class t0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatroomContactUI f194238d;

    public t0(ChatroomContactUI chatroomContactUI) {
        this.f194238d = chatroomContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f194238d.finish();
        return false;
    }
}
