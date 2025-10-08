package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import s65.o3;
import s65.q3;

/* loaded from: classes4.dex */
public final class l0 extends o3 {

    /* renamed from: a */
    public final /* synthetic */ CouponCardListUI f89960a;

    public l0(CouponCardListUI couponCardListUI) {
        this.f89960a = couponCardListUI;
    }

    @Override // s65.o3
    public void b(int i16) {
        CouponCardListUI couponCardListUI = this.f89960a;
        String str = couponCardListUI.f89874m;
        ah0.v.V(new k0(couponCardListUI));
    }

    @Override // s65.o3
    public void c(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        CouponCardListUI couponCardListUI = this.f89960a;
        String str = couponCardListUI.f89874m;
        couponCardListUI.getClass();
        if (couponCardListUI.f89883v) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = couponCardListUI.f89876o;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.H(null);
            } else {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
        }
    }
}
