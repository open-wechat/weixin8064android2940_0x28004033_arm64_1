package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class cd implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorWhiteListUI f104009d;

    public cd(FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI) {
        this.f104009d = finderLiveVisitorWhiteListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI = this.f104009d;
        if (itemId == 1) {
            finderLiveVisitorWhiteListUI.b7(xc.f104885d);
        } else if (itemId == 2) {
            finderLiveVisitorWhiteListUI.b7(xc.f104886e);
        } else if (itemId == 3) {
            finderLiveVisitorWhiteListUI.b7(xc.f104887f);
        } else if (itemId == 4) {
            finderLiveVisitorWhiteListUI.b7(xc.f104888g);
        } else if (itemId == 5) {
            finderLiveVisitorWhiteListUI.b7(xc.f104889h);
        }
        finderLiveVisitorWhiteListUI.a7(0);
        finderLiveVisitorWhiteListUI.X6(finderLiveVisitorWhiteListUI.f103641x, false);
    }
}
