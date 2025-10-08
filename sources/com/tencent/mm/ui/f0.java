package com.tencent.mm.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class f0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AllRemindMsgUI f195449d;

    public f0(AllRemindMsgUI allRemindMsgUI) {
        this.f195449d = allRemindMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f195449d.onBackPressed();
        return true;
    }
}
