package sm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;

/* loaded from: classes4.dex */
public final class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357432d;

    public y(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357432d = couponAndGiftCardListV4UI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f357432d.finish();
        return false;
    }
}
