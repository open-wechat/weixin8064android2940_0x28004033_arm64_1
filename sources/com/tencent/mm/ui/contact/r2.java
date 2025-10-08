package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class r2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkInfoModUI f194205d;

    public r2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f194205d = contactRemarkInfoModUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f194205d;
        ContactRemarkInfoModUI.K6(contactRemarkInfoModUI);
        contactRemarkInfoModUI.hideVKB();
        contactRemarkInfoModUI.T6(1L);
        return false;
    }
}
