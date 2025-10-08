package bw2;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import me1.g;

/* loaded from: classes9.dex */
public final class f extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f18597d;

    public f(int i16) {
        this.f18597d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        super.e(outRect, view, parent, state);
        c2 adapter = parent.getAdapter();
        if (adapter instanceof g) {
            int iT0 = parent.t0(view);
            g gVar = (g) adapter;
            int size = ((LinkedList) gVar.f304428g).size();
            List list = gVar.f304429h;
            if (size > 0) {
                if (iT0 == 0) {
                    return;
                }
                if (((LinkedList) list).size() > 0 && iT0 > gVar.getItemCount()) {
                    return;
                }
            }
            if (((LinkedList) list).size() > 0 && iT0 >= gVar.f304425d.getItemCount()) {
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        boolean z16 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams;
        int i16 = this.f18597d;
        if (z16) {
            outRect.left = i16;
            if (((StaggeredGridLayoutManager.LayoutParams) layoutParams).e() == 0) {
                outRect.right = 0;
            } else {
                outRect.right = i16;
            }
        }
        outRect.bottom = i16;
    }
}
