package com.tencent.mm.plugin.nearby.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class k1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143327d;

    public k1(NearbySayHiListUI nearbySayHiListUI) {
        this.f143327d = nearbySayHiListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        NearbySayHiListUI nearbySayHiListUI = this.f143327d;
        nearbySayHiListUI.hideVKB();
        nearbySayHiListUI.setResult(0);
        nearbySayHiListUI.finish();
        return true;
    }
}
