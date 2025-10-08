package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class oa implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactsFromRangeUI f194135d;

    public oa(SelectContactsFromRangeUI selectContactsFromRangeUI) {
        this.f194135d = selectContactsFromRangeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f194135d.finish();
        return false;
    }
}
