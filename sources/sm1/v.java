package sm1;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;

/* loaded from: classes4.dex */
public final class v implements me1.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357426a;

    public v(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357426a = couponAndGiftCardListV4UI;
    }

    @Override // me1.j
    public final void a(LoadMoreRecyclerView loadMoreRecyclerView, c2 c2Var) {
        CouponAndGiftCardListV4UI couponAndGiftCardListV4UI = this.f357426a;
        j0 j0Var = couponAndGiftCardListV4UI.f90037p;
        if (j0Var != null) {
            j0Var.D3(couponAndGiftCardListV4UI);
        } else {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
    }
}
