package sm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import tw4.t4;

/* loaded from: classes4.dex */
public final class c0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357330d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f357331e;

    public c0(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI, a aVar) {
        this.f357330d = couponAndGiftCardListV4UI;
        this.f357331e = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            j0 j0Var = this.f357330d.f90037p;
            if (j0Var != null) {
                j0Var.C3(this.f357331e);
            } else {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
        }
    }
}
