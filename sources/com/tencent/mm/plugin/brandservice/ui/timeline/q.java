package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.MenuItem;
import tw4.t4;
import tw4.u7;

/* loaded from: classes.dex */
public final class q implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f89118d;

    public q(BizTestUI bizTestUI) {
        this.f89118d = bizTestUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 100) {
            u7.makeText(this.f89118d.getContext(), "custom menu item click", 0).show();
        }
    }
}
