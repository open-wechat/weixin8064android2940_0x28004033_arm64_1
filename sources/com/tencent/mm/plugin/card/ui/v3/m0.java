package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public final class m0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CouponCardListUI f89964d;

    public m0(CouponCardListUI couponCardListUI) {
        this.f89964d = couponCardListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f89964d.finish();
        return false;
    }
}
