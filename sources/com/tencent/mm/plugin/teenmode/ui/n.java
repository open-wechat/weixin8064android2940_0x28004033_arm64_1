package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class n implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationDetailUI f163172d;

    public n(AuthorizationDetailUI authorizationDetailUI) {
        this.f163172d = authorizationDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f163172d.finish();
        return true;
    }
}
