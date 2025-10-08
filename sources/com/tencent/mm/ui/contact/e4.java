package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class e4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GroupCardSelectUI f193754d;

    public e4(GroupCardSelectUI groupCardSelectUI) {
        this.f193754d = groupCardSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f193754d.finish();
        return true;
    }
}
