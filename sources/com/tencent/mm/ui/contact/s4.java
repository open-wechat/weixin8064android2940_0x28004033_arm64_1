package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class s4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMBaseSelectContactUI f194227d;

    public s4(MMBaseSelectContactUI mMBaseSelectContactUI) {
        this.f194227d = mMBaseSelectContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f194227d.g7();
        return true;
    }
}
