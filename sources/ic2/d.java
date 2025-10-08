package ic2;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class d extends m2 {
    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
        h3 h3VarV0 = parent.v0(view);
        s0 s0Var = h3VarV0 instanceof s0 ? (s0) h3VarV0 : null;
        int adapterPosition = s0Var != null ? s0Var.getAdapterPosition() : -1;
        if (layoutParams2.e() % 2 == 0) {
            outRect.left = 0;
            outRect.right = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.dv);
            outRect.bottom = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cz);
            outRect.top = adapterPosition == 0 ? a3.f181960a.getResources().getDimensionPixelSize(R.dimen.dv) : 0;
            return;
        }
        outRect.left = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.dv);
        outRect.right = 0;
        outRect.bottom = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cz);
        outRect.top = adapterPosition == 1 ? a3.f181960a.getResources().getDimensionPixelSize(R.dimen.dv) : 0;
    }
}
