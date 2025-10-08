package rk2;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.plugin.finder.search.ui.FinderMixSearchFeedFragment;

/* loaded from: classes2.dex */
public final class e extends m2 {

    /* renamed from: d */
    public final int f346757d;

    public e(FinderMixSearchFeedFragment finderMixSearchFeedFragment, int i16) {
        this.f346757d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        h3 h3VarV0 = parent.v0(view);
        int i16 = this.f346757d;
        int i17 = (int) (i16 / 2.0f);
        outRect.top = i16;
        ViewGroup.LayoutParams layoutParams = h3VarV0.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            outRect.left = i16;
            outRect.right = i16;
        } else if (((StaggeredGridLayoutManager.LayoutParams) layoutParams).e() == 0) {
            outRect.left = i16;
            outRect.right = i17;
        } else {
            outRect.left = i17;
            outRect.right = i16;
        }
    }
}
