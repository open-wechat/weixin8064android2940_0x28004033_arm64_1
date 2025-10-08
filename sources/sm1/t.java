package sm1;

import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;

/* loaded from: classes4.dex */
public final class t implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357423d;

    public t(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357423d = couponAndGiftCardListV4UI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        o0 o0Var = (o0) obj;
        int i16 = CouponAndGiftCardListV4UI.f90033t;
        CouponAndGiftCardListV4UI couponAndGiftCardListV4UI = this.f357423d;
        couponAndGiftCardListV4UI.getClass();
        if (o0Var != null) {
            int iOrdinal = o0Var.ordinal();
            boolean z16 = true;
            if (iOrdinal == 3) {
                LoadMoreRecyclerView loadMoreRecyclerView = couponAndGiftCardListV4UI.f90035n;
                if (loadMoreRecyclerView != null) {
                    loadMoreRecyclerView.k1(true);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("mCouponCardListRv");
                    throw null;
                }
            }
            if (iOrdinal == 4) {
                LoadMoreRecyclerView loadMoreRecyclerView2 = couponAndGiftCardListV4UI.f90035n;
                if (loadMoreRecyclerView2 != null) {
                    loadMoreRecyclerView2.k1(false);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("mCouponCardListRv");
                    throw null;
                }
            }
            if (iOrdinal != 5) {
                return;
            }
            String str = o0Var.f357411d;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                um1.a0.q(couponAndGiftCardListV4UI.getContext(), "");
            } else {
                um1.a0.r(couponAndGiftCardListV4UI.getContext(), o0Var.f357411d);
            }
        }
    }
}
