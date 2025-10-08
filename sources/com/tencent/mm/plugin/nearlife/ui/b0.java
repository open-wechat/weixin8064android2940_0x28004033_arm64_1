package com.tencent.mm.plugin.nearlife.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class b0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectPoiCategoryUI f143490d;

    public b0(SelectPoiCategoryUI selectPoiCategoryUI) {
        this.f143490d = selectPoiCategoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectPoiCategoryUI selectPoiCategoryUI = this.f143490d;
        selectPoiCategoryUI.setResult(0, null);
        selectPoiCategoryUI.finish();
        return true;
    }
}
