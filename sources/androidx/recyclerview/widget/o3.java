package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public abstract class o3 extends r2 {

    /* renamed from: a */
    public RecyclerView f7863a;

    /* renamed from: b */
    public Scroller f7864b;

    /* renamed from: c */
    public final t2 f7865c = new m3(this);

    @Override // androidx.recyclerview.widget.r2
    public boolean a(int i16, int i17) {
        d3 d3VarD;
        int iG;
        boolean z16;
        RecyclerView.LayoutManager layoutManager = this.f7863a.getLayoutManager();
        if (layoutManager == null || this.f7863a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f7863a.getMinFlingVelocity();
        if (Math.abs(i17) <= minFlingVelocity && Math.abs(i16) <= minFlingVelocity) {
            return false;
        }
        if (!(layoutManager instanceof c3) || (d3VarD = d(layoutManager)) == null || (iG = g(layoutManager, i16, i17)) == -1) {
            z16 = false;
        } else {
            d3VarD.f7684a = iG;
            layoutManager.startSmoothScroll(d3VarD);
            z16 = true;
        }
        return z16;
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f7863a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        t2 t2Var = this.f7865c;
        if (recyclerView2 != null) {
            recyclerView2.U0(t2Var);
            this.f7863a.setOnFlingListener(null);
        }
        this.f7863a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.f7863a.f(t2Var);
            this.f7863a.setOnFlingListener(this);
            this.f7864b = new Scroller(this.f7863a.getContext(), new DecelerateInterpolator());
            h();
        }
    }

    public abstract int[] c(RecyclerView.LayoutManager layoutManager, View view);

    public d3 d(RecyclerView.LayoutManager layoutManager) {
        return e(layoutManager);
    }

    public l1 e(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof c3) {
            return new n3(this, this.f7863a.getContext());
        }
        return null;
    }

    public abstract View f(RecyclerView.LayoutManager layoutManager);

    public abstract int g(RecyclerView.LayoutManager layoutManager, int i16, int i17);

    public void h() {
        RecyclerView.LayoutManager layoutManager;
        View viewF;
        RecyclerView recyclerView = this.f7863a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewF = f(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewF);
        int i16 = iArrC[0];
        if (i16 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f7863a.smoothScrollBy(i16, iArrC[1]);
    }
}
