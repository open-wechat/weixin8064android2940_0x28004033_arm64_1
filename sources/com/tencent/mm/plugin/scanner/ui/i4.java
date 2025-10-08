package com.tencent.mm.plugin.scanner.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class i4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ VcardContactUI f150232d;

    public i4(VcardContactUI vcardContactUI) {
        this.f150232d = vcardContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f150232d.finish();
        return true;
    }
}
