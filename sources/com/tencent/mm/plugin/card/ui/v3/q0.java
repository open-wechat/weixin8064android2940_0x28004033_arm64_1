package com.tencent.mm.plugin.card.ui.v3;

import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class q0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponCardListUI f89980d;

    public q0(CouponCardListUI couponCardListUI) {
        this.f89980d = couponCardListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.add(0, 0, 1, this.f89980d.C);
    }
}
