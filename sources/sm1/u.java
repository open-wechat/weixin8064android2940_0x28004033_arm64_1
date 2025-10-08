package sm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public final class u implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357425d;

    public u(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357425d = couponAndGiftCardListV4UI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        int i16 = CouponAndGiftCardListV4UI.f90033t;
        CouponAndGiftCardListV4UI couponAndGiftCardListV4UI = this.f357425d;
        couponAndGiftCardListV4UI.getClass();
        if (bool == null) {
            return;
        }
        r3 r3VarG = null;
        if (bool.booleanValue()) {
            r3VarG = r3.g(couponAndGiftCardListV4UI.getContext(), couponAndGiftCardListV4UI.getString(R.string.f46576zq), true, 3, null);
        } else {
            r3 r3Var = couponAndGiftCardListV4UI.f90040s;
            if (r3Var != null) {
                r3Var.dismiss();
            }
        }
        couponAndGiftCardListV4UI.f90040s = r3VarG;
    }
}
