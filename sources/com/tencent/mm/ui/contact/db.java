package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class db implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsLabelContactListUI f193741d;

    public db(SnsLabelContactListUI snsLabelContactListUI) {
        this.f193741d = snsLabelContactListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f193741d.finish();
        return true;
    }
}
