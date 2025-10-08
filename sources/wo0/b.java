package wo0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b extends m2 {

    /* renamed from: d */
    public final a f394085d;

    public b(a builder) {
        o.g(builder, "builder");
        this.f394085d = builder;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-1);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        super.e(outRect, view, parent, state);
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        int i16 = layoutManager instanceof GridLayoutManager ? ((GridLayoutManager) layoutManager).f7537w : layoutManager instanceof StaggeredGridLayoutManager ? ((StaggeredGridLayoutManager) layoutManager).f7602d : -1;
        c2 adapter = parent.getAdapter();
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int iB = ((RecyclerView.LayoutParams) layoutParams).b();
            if (iB < 0) {
                return;
            }
            int i17 = iB % i16;
            a aVar = this.f394085d;
            int i18 = aVar.f394082b;
            int i19 = (i17 * i18) / i16;
            int i26 = i17 + 1;
            int i27 = i18 - ((i26 * i18) / i16);
            RecyclerView.LayoutManager layoutManager2 = parent.getLayoutManager();
            if (layoutManager2 instanceof GridLayoutManager) {
                ((GridLayoutManager) layoutManager2).B.a(iB, i16);
            }
            RecyclerView.LayoutManager layoutManager3 = parent.getLayoutManager();
            boolean z16 = true;
            if (!(layoutManager3 instanceof GridLayoutManager) ? !(layoutManager3 instanceof StaggeredGridLayoutManager) || (((StaggeredGridLayoutManager) layoutManager3).f7606h != 1 ? (iB + 1) % i16 != 0 : iB < itemCount - (((itemCount - 1) % i16) + 1)) : iB < itemCount - (((itemCount - 1) % i16) + 1)) {
                z16 = false;
            }
            outRect.set(i19, 0, i27, z16 ? 0 : aVar.f394081a);
            int i28 = aVar.f394084d;
            if (i28 == 0 && aVar.f394083c == 0) {
                return;
            }
            int i29 = aVar.f394083c;
            int i36 = (i28 + i29) / i16;
            outRect.left += i29 - (i17 * i36);
            outRect.right += (i26 * i36) - i29;
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        o.g(c16, "c");
        o.g(parent, "parent");
        o.g(state, "state");
        a aVar = this.f394085d;
        aVar.getClass();
        aVar.getClass();
        aVar.getClass();
        aVar.getClass();
    }
}
