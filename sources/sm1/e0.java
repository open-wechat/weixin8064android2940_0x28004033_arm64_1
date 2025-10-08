package sm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import java.util.List;
import tw4.t4;
import wq4.fr;

/* loaded from: classes4.dex */
public final class e0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357337d;

    public e0(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357337d = couponAndGiftCardListV4UI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        j0 j0Var = this.f357337d.f90037p;
        if (j0Var == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        androidx.lifecycle.j0 j0Var2 = j0Var.f357379e;
        List list = (List) j0Var.f357378d.getValue();
        j0Var2.postValue(list != null ? (fr) list.get(i16) : null);
    }
}
