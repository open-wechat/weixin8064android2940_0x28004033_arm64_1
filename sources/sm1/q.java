package sm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import java.util.List;

/* loaded from: classes4.dex */
public final class q implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357417d;

    public q(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357417d = couponAndGiftCardListV4UI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        List list = (List) obj;
        int i16 = CouponAndGiftCardListV4UI.f90033t;
        CouponAndGiftCardListV4UI couponAndGiftCardListV4UI = this.f357417d;
        couponAndGiftCardListV4UI.getClass();
        if (list == null || list.isEmpty()) {
            return;
        }
        couponAndGiftCardListV4UI.removeAllOptionMenu();
        couponAndGiftCardListV4UI.addIconOptionMenu(0, 0, R.raw.icons_outlined_more, new f0(couponAndGiftCardListV4UI, list));
    }
}
