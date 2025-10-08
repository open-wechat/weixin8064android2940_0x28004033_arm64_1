package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes4.dex */
public final class p0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponCardListUI f89975d;

    public p0(CouponCardListUI couponCardListUI) {
        this.f89975d = couponCardListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        CouponCardListUI couponCardListUI = this.f89975d;
        m2.j(couponCardListUI.f89874m, "click item: %s", Integer.valueOf(itemId));
        if (itemId != 1) {
            couponCardListUI.G = couponCardListUI.F;
            couponCardListUI.F = itemId;
            couponCardListUI.E = String.valueOf(menuItem.getTitle());
            couponCardListUI.Q6();
            couponCardListUI.P6(true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 2, 6);
            return;
        }
        if (!couponCardListUI.f89836g) {
            tw4.e1.B(couponCardListUI.getContext(), couponCardListUI.getString(R.string.at7), couponCardListUI.getString(R.string.hht), couponCardListUI.getString(R.string.g6z), couponCardListUI.getString(R.string.baz), false, new o0(couponCardListUI), null);
            return;
        }
        couponCardListUI.G = couponCardListUI.F;
        couponCardListUI.F = 1;
        couponCardListUI.E = String.valueOf(menuItem.getTitle());
        couponCardListUI.Q6();
        couponCardListUI.P6(true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 2, 5);
    }
}
