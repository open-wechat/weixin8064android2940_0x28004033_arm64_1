package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class z3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardShopUI f90085d;

    public z3(CardShopUI cardShopUI) {
        this.f90085d = cardShopUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f90085d.finish();
        return true;
    }
}
