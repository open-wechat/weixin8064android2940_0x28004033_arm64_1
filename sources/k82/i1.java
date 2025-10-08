package k82;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class i1 extends m2 {

    /* renamed from: d */
    public final /* synthetic */ l1 f287180d;

    public i1(l1 l1Var) {
        this.f287180d = l1Var;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        int iB = ((RecyclerView.LayoutParams) layoutParams).b();
        com.tencent.mm.sdk.platformtools.m2.j("GiftBatchSelectToastWidget", "getItemOffsets: pos: " + iB, null);
        l1 l1Var = this.f287180d;
        l1Var.f287201g.size();
        outRect.left = iB > 0 ? l1Var.f287201g.size() > 5 ? a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cz) : a3.f181960a.getResources().getDimensionPixelSize(R.dimen.d1) : 0;
        outRect.right = 0;
        outRect.bottom = 0;
        outRect.top = 0;
    }
}
