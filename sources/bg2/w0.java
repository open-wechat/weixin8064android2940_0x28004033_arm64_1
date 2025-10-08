package bg2;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.sdk.platformtools.a3;
import sf2.e4;
import wq4.io2;

/* loaded from: classes2.dex */
public final class w0 extends m2 {
    public w0(int i16) {
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        cg2.a aVar = cg2.a.f23645a;
        int dimensionPixelSize = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.c9) / 2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        if (!((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            if (((StaggeredGridLayoutManager.LayoutParams) layoutParams2).e() % 2 == 0) {
                outRect.left = dimensionPixelSize;
                outRect.right = dimensionPixelSize;
                outRect.bottom = dimensionPixelSize;
                outRect.top = dimensionPixelSize;
                return;
            }
            outRect.left = dimensionPixelSize;
            outRect.right = dimensionPixelSize;
            outRect.bottom = dimensionPixelSize;
            outRect.top = dimensionPixelSize;
            return;
        }
        h3 h3VarV0 = parent.v0(view);
        c75.s0 s0Var = h3VarV0 instanceof c75.s0 ? (c75.s0) h3VarV0 : null;
        int adapterPosition = s0Var != null ? s0Var.getAdapterPosition() : -1;
        c75.c cVar = s0Var != null ? (c75.c) s0Var.f20435i : null;
        if (!(cVar instanceof c75.c)) {
            cVar = null;
        }
        int dimensionPixelSize2 = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.xq);
        if (!(cVar instanceof e4)) {
            if ((cVar instanceof kr) || (cVar instanceof ug2.d)) {
                outRect.left = dimensionPixelSize;
                outRect.right = dimensionPixelSize;
                outRect.bottom = dimensionPixelSize;
                outRect.top = dimensionPixelSize;
                return;
            }
            return;
        }
        io2 io2Var = ((e4) cVar).f355331d;
        com.tencent.mm.sdk.platformtools.m2.j("NearbyLiveViewCallback", "getItemOffsets divider:" + io2Var.getInteger(2) + '-' + io2Var.getLong(3) + '-' + io2Var.getString(1), null);
        if (io2Var.getInteger(2) == 6) {
            if (adapterPosition == 0) {
                outRect.left = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cn) + 1;
                outRect.right = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cn);
                outRect.bottom = dimensionPixelSize;
                outRect.top = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.bl);
                return;
            }
            outRect.left = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cn) + 1;
            outRect.right = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cn);
            outRect.bottom = dimensionPixelSize;
            outRect.top = dimensionPixelSize2;
        }
    }
}
