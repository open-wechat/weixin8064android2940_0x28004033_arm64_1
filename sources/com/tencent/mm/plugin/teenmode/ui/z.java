package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class z implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationRequestUI f163291d;

    public z(AuthorizationRequestUI authorizationRequestUI) {
        this.f163291d = authorizationRequestUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f163291d.finish();
        return true;
    }
}
