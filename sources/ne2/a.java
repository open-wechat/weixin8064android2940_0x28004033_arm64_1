package ne2;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.k0;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public abstract class a extends com.tencent.mm.plugin.finder.live.widget.f implements k0 {

    /* renamed from: h, reason: collision with root package name */
    public final y f310727h;

    /* renamed from: i, reason: collision with root package name */
    public final o82.d f310728i;

    /* renamed from: m, reason: collision with root package name */
    public xb5.t f310729m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, y owner, boolean z16) {
        super(context, false, null, z16, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(owner, "owner");
        this.f310727h = owner;
        o82.d dVar = new o82.d(null, 1, null);
        this.f310728i = dVar;
        dVar.observe(owner, this);
        this.f310729m = xb5.t.f422308d;
    }

    public o82.d w() {
        o82.d dVar = this.f310728i;
        if (!dVar.hasObservers()) {
            StringBuilder sb6 = new StringBuilder("getViewData reobserve: ");
            y yVar = this.f310727h;
            sb6.append(yVar);
            m2.j("BaseWishPanelWidget", sb6.toString(), null);
            dVar.observe(yVar, this);
        }
        return dVar;
    }

    public void x(ConstraintLayout giftPanelLayout) {
        kotlin.jvm.internal.o.g(giftPanelLayout, "giftPanelLayout");
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.c(giftPanelLayout);
        int childCount = giftPanelLayout.getChildCount();
        if (childCount == 1) {
            View childAt = giftPanelLayout.getChildAt(0);
            cVar.e(childAt.getId(), 1, 0, 1, 0);
            cVar.d(childAt.getId(), 2, 0, 2);
            cVar.k(childAt.getId(), 0);
        } else if (childCount == 2) {
            View childAt2 = giftPanelLayout.getChildAt(0);
            cVar.e(childAt2.getId(), 1, 0, 1, 0);
            cVar.d(childAt2.getId(), 2, giftPanelLayout.getChildAt(1).getId(), 1);
            cVar.k(childAt2.getId(), 2);
            View childAt3 = giftPanelLayout.getChildAt(1);
            cVar.e(childAt3.getId(), 1, giftPanelLayout.getChildAt(0).getId(), 2, (int) childAt3.getContext().getResources().getDimension(R.dimen.f36506cn));
            cVar.d(childAt3.getId(), 2, 0, 2);
            cVar.k(childAt3.getId(), 0);
        } else if (childCount == 3) {
            View childAt4 = giftPanelLayout.getChildAt(0);
            cVar.e(childAt4.getId(), 1, 0, 1, 0);
            cVar.d(childAt4.getId(), 2, giftPanelLayout.getChildAt(1).getId(), 1);
            cVar.k(childAt4.getId(), 1);
            View childAt5 = giftPanelLayout.getChildAt(1);
            cVar.e(childAt5.getId(), 1, giftPanelLayout.getChildAt(0).getId(), 2, 0);
            cVar.d(childAt5.getId(), 2, giftPanelLayout.getChildAt(2).getId(), 1);
            cVar.k(childAt5.getId(), 0);
            View childAt6 = giftPanelLayout.getChildAt(2);
            cVar.e(childAt6.getId(), 1, giftPanelLayout.getChildAt(1).getId(), 2, 0);
            cVar.d(childAt6.getId(), 2, 0, 2);
            cVar.k(childAt6.getId(), 0);
        }
        cVar.a(giftPanelLayout);
        giftPanelLayout.setConstraintSet(null);
    }
}
