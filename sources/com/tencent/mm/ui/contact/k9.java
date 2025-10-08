package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class k9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194058d;

    public k9(SelectContactUI selectContactUI) {
        this.f194058d = selectContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        return SelectContactUI.n7(this.f194058d);
    }
}
