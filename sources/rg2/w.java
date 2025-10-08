package rg2;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.e3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;

/* loaded from: classes2.dex */
public final class w extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f345843d = lk.a(a3.f181960a, 6);

    /* renamed from: e, reason: collision with root package name */
    public final int f345844e = lk.a(a3.f181960a, 12);

    public w(z1 z1Var) {
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null || layoutParams2.f7623i) {
            return;
        }
        boolean z16 = layoutParams2.e() == 0;
        int i16 = this.f345844e;
        int i17 = this.f345843d;
        outRect.left = z16 ? i16 : i17;
        if (z16) {
            i16 = i17;
        }
        outRect.right = i16;
        outRect.bottom = lk.a(a3.f181960a, 12);
    }
}
