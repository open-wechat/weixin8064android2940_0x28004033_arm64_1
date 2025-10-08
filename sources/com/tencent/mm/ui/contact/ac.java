package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class ac implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTagContactListUI f193663d;

    public ac(SnsTagContactListUI snsTagContactListUI) {
        this.f193663d = snsTagContactListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f193663d.finish();
        return true;
    }
}
