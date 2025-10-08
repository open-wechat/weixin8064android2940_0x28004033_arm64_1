package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class u0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeSayHiListUI f152584d;

    public u0(ShakeSayHiListUI shakeSayHiListUI) {
        this.f152584d = shakeSayHiListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShakeSayHiListUI shakeSayHiListUI = this.f152584d;
        shakeSayHiListUI.hideVKB();
        shakeSayHiListUI.finish();
        return true;
    }
}
