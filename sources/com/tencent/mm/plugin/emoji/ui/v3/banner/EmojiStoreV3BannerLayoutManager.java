package com.tencent.mm.plugin.emoji.ui.v3.banner;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c3;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.t1;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import ji5.j;
import ji5.k;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.x0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/banner/EmojiStoreV3BannerLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "Landroidx/recyclerview/widget/c3;", "<init>", "()V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class EmojiStoreV3BannerLayoutManager extends RecyclerView.LayoutManager implements c3 {

    /* renamed from: e */
    public int f92966e;

    /* renamed from: h */
    public int f92969h;

    /* renamed from: i */
    public boolean f92970i;

    /* renamed from: d */
    public final t1 f92965d = new r1(this);

    /* renamed from: f */
    public int f92967f = 2000;

    /* renamed from: g */
    public boolean f92968g = true;

    /* renamed from: m */
    public final String f92971m = "MicroMsg.EmojiStoreV3BannerLayoutManager";

    /* renamed from: n */
    public boolean f92972n = true;

    @Override // androidx.recyclerview.widget.c3
    public PointF a(int i16) {
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollHorizontally, reason: from getter */
    public boolean getF92972n() {
        return this.f92972n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-1, -2);
    }

    public final int m() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt != null && getDecoratedLeft(childAt) >= 0 && getDecoratedRight(childAt) <= this.f92965d.l()) {
                return getPosition(childAt);
            }
        }
        return -1;
    }

    public final int n(View view) {
        return ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - getDecoratedMeasuredHeight(view)) / 2) + getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 recycler, e3 state) {
        View childAt;
        o.g(recycler, "recycler");
        o.g(state, "state");
        if (getItemCount() == 0 || state.f7703g) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        if (this.f92970i) {
            return;
        }
        detachAndScrapAttachedViews(recycler);
        View viewF = recycler.f(0);
        o.f(viewF, "getViewForPosition(...)");
        measureChildWithMargins(viewF, 0, 0);
        this.f92966e = getDecoratedMeasuredWidth(viewF);
        int itemCount = getItemCount();
        int i16 = 0;
        for (int i17 = 0; i17 < itemCount && i16 <= this.f92965d.l(); i17++) {
            View viewF2 = recycler.f(i17);
            o.f(viewF2, "getViewForPosition(...)");
            addView(viewF2);
            measureChildWithMargins(viewF2, 0, 0);
            int i18 = i16 + this.f92969h;
            layoutDecoratedWithMargins(viewF2, i18, n(viewF2), i18 + this.f92966e, n(viewF2) + getDecoratedMeasuredHeight(viewF2));
            i16 += this.f92966e + this.f92969h;
        }
        if (getItemCount() >= 3 && this.f92968g && (childAt = getChildAt(getChildCount() - 2)) != null) {
            View viewF3 = recycler.f(getItemCount() - 1);
            o.f(viewF3, "getViewForPosition(...)");
            addView(viewF3, 0);
            measureChildWithMargins(viewF3, 0, 0);
            int iN = n(viewF3);
            int decoratedLeft = getDecoratedLeft(childAt);
            int i19 = this.f92966e;
            int i26 = decoratedLeft - i19;
            layoutDecoratedWithMargins(viewF3, i26 - (i19 + i26), iN, 0, iN + getDecoratedMeasuredHeight(viewF3));
        }
        this.f92970i = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        int decoratedLeft;
        int i17 = 0;
        if (w2Var == null) {
            return 0;
        }
        t1 t1Var = this.f92965d;
        String str = this.f92971m;
        if (i16 <= 0) {
            decoratedLeft = i16;
        } else if (getItemCount() <= 0) {
            decoratedLeft = 0;
        } else {
            while (true) {
                View childAt = getChildAt(getChildCount() - 1);
                if (childAt != null) {
                    int decoratedRight = getDecoratedRight(childAt);
                    if (decoratedRight - i16 >= t1Var.l()) {
                        break;
                    }
                    int position = getPosition(childAt);
                    if (!this.f92968g && position == getItemCount() - 1) {
                        break;
                    }
                    View viewF = w2Var.f(this.f92968g ? (position + 1) % getItemCount() : position + 1);
                    o.f(viewF, "getViewForPosition(...)");
                    addView(viewF);
                    measureChildWithMargins(viewF, 0, 0);
                    layoutDecoratedWithMargins(viewF, decoratedRight + this.f92969h, n(viewF), this.f92969h + decoratedRight + getDecoratedMeasuredWidth(viewF), n(viewF) + getDecoratedMeasuredHeight(viewF));
                    getDecoratedMeasuredWidth(viewF);
                } else {
                    m2.j(str, "scrollToLeft stopped, rightView null", null);
                    break;
                }
            }
            View childAt2 = getChildAt(getChildCount() - 1);
            if (childAt2 == null) {
                m2.j(str, "scrollToLeft failed, lastChild null", null);
                decoratedLeft = 0;
            } else {
                decoratedLeft = getDecoratedLeft(childAt2);
                if (getPosition(childAt2) != getItemCount() - 1 || decoratedLeft - i16 >= 0) {
                    decoratedLeft = i16;
                }
                offsetChildrenHorizontal(-decoratedLeft);
                k kVar = new k(0, getChildCount());
                ArrayList arrayList = new ArrayList();
                Iterator it = kVar.iterator();
                while (((j) it).hasNext()) {
                    View childAt3 = getChildAt(((x0) it).b());
                    if (childAt3 != null) {
                        arrayList.add(childAt3);
                    }
                }
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    View view = (View) it5.next();
                    if (getDecoratedRight(view) < 0) {
                        removeAndRecycleView(view, w2Var);
                    }
                }
            }
        }
        if (i16 >= 0) {
            return decoratedLeft;
        }
        if (getItemCount() <= 0) {
            return 0;
        }
        while (true) {
            View childAt4 = getChildAt(0);
            if (childAt4 != null) {
                if (getDecoratedLeft(childAt4) + Math.abs(i16) <= getPaddingLeft()) {
                    break;
                }
                View childAt5 = getChildAt(0);
                if (childAt5 == null) {
                    m2.j(str, "addLeftItemView failed, child null, pos:0", null);
                } else {
                    int decoratedLeft2 = getDecoratedLeft(childAt5);
                    int position2 = getPosition(childAt5);
                    boolean z16 = this.f92968g;
                    if (z16 || position2 != 0) {
                        int itemCount = position2 - 1;
                        if (z16) {
                            itemCount = (itemCount + getItemCount()) % getItemCount();
                        }
                        View viewF2 = w2Var.f(itemCount);
                        o.f(viewF2, "getViewForPosition(...)");
                        addView(viewF2, 0);
                        measureChildWithMargins(viewF2, 0, 0);
                        Math.abs(i16);
                        getPaddingLeft();
                        getDecoratedMeasuredWidth(viewF2);
                        layoutDecoratedWithMargins(viewF2, (decoratedLeft2 - getDecoratedMeasuredWidth(viewF2)) - this.f92969h, n(viewF2), decoratedLeft2 - this.f92969h, n(viewF2) + getDecoratedMeasuredHeight(viewF2));
                    }
                }
            } else {
                m2.j(str, "scrollToRight stopped, child null, pos:0", null);
                break;
            }
        }
        View childAt6 = getChildAt(0);
        if (childAt6 == null) {
            m2.j(str, "scrollToRight failed, firstChild null", null);
            return 0;
        }
        int decoratedRight2 = getDecoratedRight(childAt6);
        if (getPosition(childAt6) == 0 && Math.abs(i16) + decoratedRight2 > t1Var.l()) {
            i16 = -(t1Var.l() - decoratedRight2);
        }
        offsetChildrenHorizontal(-i16);
        k kVar2 = new k(0, getChildCount());
        ArrayList arrayList2 = new ArrayList();
        Iterator it6 = kVar2.iterator();
        while (((j) it6).hasNext()) {
            View childAt7 = getChildAt(((x0) it6).b());
            if (childAt7 != null) {
                arrayList2.add(childAt7);
            }
        }
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            Object next = it7.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            View view2 = (View) next;
            getDecoratedLeft(view2);
            getDecoratedRight(view2);
            if (getDecoratedLeft(view2) > t1Var.l()) {
                removeAndRecycleView(view2, w2Var);
            }
            i17 = i18;
        }
        return i16;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        if (getItemCount() > 0) {
            if (this.f92968g || (i16 >= 0 && i16 <= getItemCount() - 1)) {
                if (this.f92968g || getItemCount() > 0) {
                    i16 = ((i16 % getItemCount()) + getItemCount()) % getItemCount();
                }
                if (recyclerView != null) {
                    recyclerView.requestFocus();
                }
                int iM = m();
                int i17 = (iM == getItemCount() + (-1) && i16 == 0 && this.f92968g) ? this.f92966e + this.f92969h : (i16 - iM) * (this.f92966e + this.f92969h);
                if (recyclerView != null) {
                    recyclerView.a1(i17, 0, null);
                }
                Objects.toString(e3Var);
            }
        }
    }
}
