package cq4;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.sdk.platformtools.a3;
import iq4.q;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c extends m2 implements a {

    /* renamed from: d */
    public Rect f205401d;

    /* renamed from: e */
    public final int f205402e = is4.a.a(a3.f181960a, 1.0f);

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        int i16 = ((GridLayoutManager) layoutManager).f7537w;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
        GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
        if (layoutParams2.f7542i != i16) {
            int i17 = this.f205402e;
            outRect.top = i17;
            outRect.bottom = i17;
            int i18 = layoutParams2.f7541h;
            if (i18 == 0) {
                outRect.left = 0;
                outRect.right = i17;
            } else if (i18 == i16 - 1) {
                outRect.left = i17;
                outRect.right = 0;
            } else {
                outRect.left = i17;
                outRect.right = i17;
            }
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas c16, RecyclerView parent, e3 state) {
        o.g(c16, "c");
        o.g(parent, "parent");
        o.g(state, "state");
        if (parent.getAdapter() != null && (parent.getAdapter() instanceof b) && parent.getChildCount() > 0) {
            c2 adapter = parent.getAdapter();
            o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.pluginsdk.ui.pin.PinnedHeaderAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
            b bVar = (b) adapter;
            int iT0 = parent.t0(parent.getChildAt(0));
            while (true) {
                if (-1 >= iT0) {
                    iT0 = -1;
                    break;
                } else if (((q) bVar).getItemViewType(iT0) == 2) {
                    break;
                } else {
                    iT0--;
                }
            }
            if (iT0 == -1) {
                this.f205401d = null;
                return;
            }
            h3 h3VarOnCreateViewHolder = bVar.onCreateViewHolder(parent, bVar.getItemViewType(iT0));
            bVar.onBindViewHolder(h3VarOnCreateViewHolder, iT0);
            View itemView = h3VarOnCreateViewHolder.itemView;
            o.f(itemView, "itemView");
            if (itemView.isLayoutRequested()) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) itemView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("PinnedHeaderItemDecoration");
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((parent.getMeasuredWidth() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824);
                int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                itemView.measure(iMakeMeasureSpec, i16 > 0 ? View.MeasureSpec.makeMeasureSpec(i16, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
                itemView.layout(0, 0, itemView.getMeasuredWidth(), itemView.getMeasuredHeight());
            }
            int childCount = parent.getChildCount();
            int i17 = 0;
            for (int i18 = 0; i18 < childCount; i18++) {
                if (((q) bVar).getItemViewType(parent.t0(parent.getChildAt(i18))) == 2) {
                    int top = parent.getChildAt(i18).getTop();
                    int height = itemView.getHeight();
                    if (1 <= top && top < height) {
                        i17 = top - height;
                    }
                }
            }
            int iSave = c16.save();
            o.e(itemView.getLayoutParams(), "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            c16.translate(((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) r2)).leftMargin, i17);
            c16.clipRect(0, 0, parent.getWidth(), itemView.getMeasuredHeight());
            itemView.draw(c16);
            c16.restoreToCount(iSave);
            if (this.f205401d == null) {
                this.f205401d = new Rect();
            }
            Rect rect = this.f205401d;
            o.d(rect);
            rect.set(0, 0, parent.getWidth(), itemView.getMeasuredHeight() + i17);
        }
    }
}
