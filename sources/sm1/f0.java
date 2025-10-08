package sm1;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import java.util.List;

/* loaded from: classes4.dex */
public final class f0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f357344e;

    public f0(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI, List list) {
        this.f357343d = couponAndGiftCardListV4UI;
        this.f357344e = list;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        CouponAndGiftCardListV4UI couponAndGiftCardListV4UI = this.f357343d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) couponAndGiftCardListV4UI.getContext(), 1, false);
        i1Var.f198461i = new d0(this.f357344e);
        i1Var.f198469q = new e0(couponAndGiftCardListV4UI);
        i1Var.u();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 3, 1);
        return false;
    }
}
