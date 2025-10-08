package sm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class b0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357326d;

    public b0(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357326d = couponAndGiftCardListV4UI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        CouponAndGiftCardListV4UI couponAndGiftCardListV4UI = this.f357326d;
        g4Var.d(1, couponAndGiftCardListV4UI.getResources().getColor(R.color.f36314a31), couponAndGiftCardListV4UI.getString(R.string.f46338t0));
    }
}
