package com.tencent.mm.plugin.card.ui.v3;

import android.content.Context;
import android.view.MenuItem;
import wq4.qr;

/* loaded from: classes4.dex */
public final class s0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CouponCardListUI f89989d;

    /* renamed from: e */
    public final /* synthetic */ qr f89990e;

    public s0(CouponCardListUI couponCardListUI, qr qrVar) {
        this.f89989d = couponCardListUI;
        this.f89990e = qrVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        CouponCardListUI couponCardListUI = this.f89989d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) couponCardListUI.getContext(), 1, false);
        i1Var.f198461i = new q0(couponCardListUI);
        i1Var.f198469q = new r0(this.f89990e);
        i1Var.u();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 2, 1);
        return false;
    }
}
