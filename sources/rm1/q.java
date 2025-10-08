package rm1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;

/* loaded from: classes4.dex */
public final class q extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f347066d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f347067e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347068f;

    public q(CardHomePageNewUI cardHomePageNewUI) {
        this.f347068f = cardHomePageNewUI;
        Paint paint = new Paint();
        this.f347066d = paint;
        Paint paint2 = new Paint();
        this.f347067e = paint2;
        paint.setColor(cardHomePageNewUI.getResources().getColor(R.color.a4m));
        paint.setStyle(Paint.Style.FILL);
        paint.setFlags(1);
        paint2.setColor(cardHomePageNewUI.getResources().getColor(R.color.aaw));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setFlags(1);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        c cVar = this.f347068f.f89807n;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mHomePageAdapter");
            throw null;
        }
        if (iT0 != cVar.getItemCount() - 1) {
            outRect.bottom = 1;
        } else {
            int i16 = CardHomePageNewUI.P;
            outRect.bottom = CardHomePageNewUI.P;
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        LoadMoreRecyclerView loadMoreRecyclerView = this.f347068f.f89806m;
        if (loadMoreRecyclerView == null) {
            kotlin.jvm.internal.o.o("mRecyclerView");
            throw null;
        }
        int paddingLeft = loadMoreRecyclerView.getPaddingLeft();
        int i16 = CardHomePageNewUI.P;
        int i17 = paddingLeft + CardHomePageNewUI.Q;
        int width = loadMoreRecyclerView.getWidth() - loadMoreRecyclerView.getPaddingRight();
        int childCount = loadMoreRecyclerView.getChildCount();
        int i18 = 0;
        while (true) {
            int i19 = 1;
            int i26 = childCount - 1;
            if (i18 >= i26) {
                return;
            }
            View childAt = loadMoreRecyclerView.getChildAt(i18);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin;
            if (i18 == i26) {
                int i27 = CardHomePageNewUI.P;
                i19 = CardHomePageNewUI.P;
            }
            int i28 = bottom + i19;
            c16.drawRect(i17, bottom, width, i28, this.f347066d);
            c16.drawRect(0, bottom, i17, i28, this.f347067e);
            i18++;
        }
    }
}
