package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public final class k1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89959d;

    public k1(VipCardListUI vipCardListUI) {
        this.f89959d = vipCardListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f89959d.finish();
        return false;
    }
}
