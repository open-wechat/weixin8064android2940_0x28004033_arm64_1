package sm1;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;

/* loaded from: classes4.dex */
public final class x implements me1.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357430a;

    public x(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357430a = couponAndGiftCardListV4UI;
    }

    @Override // me1.o
    public final boolean a(RecyclerView recyclerView, View view, int i16, long j16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.d(view);
        CouponAndGiftCardListV4UI couponAndGiftCardListV4UI = this.f357430a;
        j jVar = couponAndGiftCardListV4UI.f90038q;
        if (jVar == null) {
            kotlin.jvm.internal.o.o("mCardsCardListAdapter");
            throw null;
        }
        a aVarV = jVar.v(i16);
        if (aVarV == null) {
            return false;
        }
        int i17 = aVarV.f357317a;
        if (i17 != 1 && i17 != 2) {
            return false;
        }
        o55.r rVar = new o55.r(couponAndGiftCardListV4UI.getContext(), view);
        rVar.f316747u = new z(couponAndGiftCardListV4UI);
        rVar.f316750x = new a0(couponAndGiftCardListV4UI, aVarV);
        Point pointA = um1.b0.a(view);
        rVar.n(pointA.x, pointA.y);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 3, 3);
        return false;
    }
}
