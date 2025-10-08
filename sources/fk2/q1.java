package fk2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q1 extends r1 {
    public q1(h42.c cVar) {
        super(cVar);
        new Rect();
    }

    @Override // fk2.r1, h42.n
    public h42.a c(RecyclerView recyclerView, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        h42.x xVar = (h42.x) super.c(recyclerView, i16);
        xVar.f258991j = j42.a1.m(recyclerView, xVar.f258988g, xVar.f258989h);
        int i18 = this.f258940d;
        int i19 = xVar.f258988g;
        if (i18 != i19 || this.f258941e != xVar.f258989h) {
            if (i18 == Integer.MAX_VALUE || (i17 = this.f258941e) == Integer.MAX_VALUE) {
                i17 = xVar.f258989h;
            } else {
                if (i19 < i18) {
                    i18 = i19;
                }
                int i26 = xVar.f258989h;
                if (i26 > i17) {
                    i17 = i26;
                }
                i19 = i18;
            }
            xVar.f258990i = j42.a1.m(recyclerView, i19, i17);
        }
        this.f258940d = xVar.f258988g;
        this.f258941e = xVar.f258989h;
        return xVar;
    }

    @Override // fk2.r1
    public h42.a h(int i16) {
        return new h42.x(i16);
    }

    @Override // fk2.r1
    /* renamed from: i */
    public h42.x h(int i16) {
        return new h42.x(i16);
    }

    @Override // fk2.r1
    public oh5.l j(RecyclerView recyclerView, boolean z16) {
        int iW;
        int iY;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArrU = staggeredGridLayoutManager.u(null);
            ArrayList arrayList = new ArrayList();
            int length = iArrU.length;
            iY = 0;
            for (int i16 = 0; i16 < length; i16++) {
                int i17 = iArrU[i16];
                if (i17 >= 0) {
                    arrayList.add(Integer.valueOf(i17));
                }
            }
            Integer num = (Integer) ph5.n0.m0(arrayList);
            iW = num != null ? num.intValue() : 0;
            Integer numC0 = ph5.z.c0(staggeredGridLayoutManager.v(null));
            if (numC0 != null) {
                iY = numC0.intValue();
            }
        } else {
            if (!(layoutManager instanceof LinearLayoutManager)) {
                return new oh5.l(-1, -1);
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iW = linearLayoutManager.w();
            iY = linearLayoutManager.y();
        }
        return new oh5.l(Integer.valueOf(k(recyclerView, z16, iW, 1)), Integer.valueOf(k(recyclerView, z16, iY, -1)));
    }

    public final int k(RecyclerView recyclerView, boolean z16, int i16, int i17) {
        if (i16 < 0) {
            return i16;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        boolean z17 = false;
        if (i16 >= (adapter != null ? adapter.getItemCount() : 0) || !z16) {
            return i16;
        }
        Rect rect = new Rect();
        androidx.recyclerview.widget.h3 h3VarP0 = recyclerView.p0(i16, false);
        View view = h3VarP0 != null ? h3VarP0.itemView : null;
        if (view != null && view.getGlobalVisibleRect(rect)) {
            z17 = true;
        }
        return (!z17 || rect.height() < view.getHeight() / 2) ? k(recyclerView, z16, i16 + i17, i17) : i16;
    }
}
