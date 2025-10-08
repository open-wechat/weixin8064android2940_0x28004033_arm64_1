package sm1;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import tw4.t4;

/* loaded from: classes4.dex */
public final class a0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f357321e;

    public a0(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI, a aVar) {
        this.f357320d = couponAndGiftCardListV4UI;
        this.f357321e = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        int i17 = CouponAndGiftCardListV4UI.f90033t;
        CouponAndGiftCardListV4UI couponAndGiftCardListV4UI = this.f357320d;
        couponAndGiftCardListV4UI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) couponAndGiftCardListV4UI.getContext(), 1, true);
        TextView textView = new TextView(couponAndGiftCardListV4UI.getContext());
        textView.setText(couponAndGiftCardListV4UI.getString(R.string.asv));
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(couponAndGiftCardListV4UI.getResources().getColor(R.color.t_));
        textView.setGravity(17);
        int dimensionPixelSize = couponAndGiftCardListV4UI.getResources().getDimensionPixelSize(R.dimen.f36550dv);
        int dimensionPixelSize2 = couponAndGiftCardListV4UI.getResources().getDimensionPixelSize(R.dimen.f36506cn);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        i1Var.r(textView, false);
        i1Var.f198461i = new b0(couponAndGiftCardListV4UI);
        i1Var.f198469q = new c0(couponAndGiftCardListV4UI, this.f357321e);
        i1Var.u();
    }
}
