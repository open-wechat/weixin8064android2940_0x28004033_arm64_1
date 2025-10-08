package com.tencent.mm.plugin.finder.feed.flow;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import java.util.Iterator;
import java.util.LinkedList;
import w42.b;
import w42.c;
import w42.d;
import w42.e;
import w42.f;
import w42.g;
import w42.i;
import w42.j;
import x42.a;

/* loaded from: classes14.dex */
public class FlowLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: d, reason: collision with root package name */
    public RecyclerView f100875d;

    /* renamed from: f, reason: collision with root package name */
    public w2 f100877f;

    /* renamed from: g, reason: collision with root package name */
    public e f100878g;

    /* renamed from: h, reason: collision with root package name */
    public final e f100879h;

    /* renamed from: i, reason: collision with root package name */
    public g f100880i;

    /* renamed from: m, reason: collision with root package name */
    public a f100881m;

    /* renamed from: n, reason: collision with root package name */
    public final j f100882n;

    /* renamed from: q, reason: collision with root package name */
    public ViewTreeObserver.OnGlobalLayoutListener f100885q;

    /* renamed from: e, reason: collision with root package name */
    public int f100876e = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f100883o = Integer.MAX_VALUE;

    /* renamed from: p, reason: collision with root package name */
    public int f100884p = 0;

    public FlowLayoutManager() {
        e eVar = new e();
        this.f100878g = eVar;
        this.f100879h = e.a(eVar);
        setAutoMeasureEnabled(true);
        this.f100882n = new j(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        if (getChildCount() == 0) {
            return false;
        }
        View childAt = getChildAt(0);
        View childAt2 = getChildAt(getChildCount() - 1);
        return ((q(childAt) == 0 && getDecoratedTop(getChildAt(r(0))) >= getPaddingTop()) && (q(childAt2) == this.f100875d.getAdapter().getItemCount() - 1 && getDecoratedBottom(getChildAt(r(getChildCount() - 1))) <= n())) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public final int m(int i16, Rect rect, f fVar) {
        return fVar.f388883a.f388881a.ordinal() != 1 ? i16 + rect.width() : i16 - rect.width();
    }

    public final int n() {
        return getHeight() - getPaddingBottom();
    }

    public final boolean o(View view, int i16, int i17, int i18, f fVar, Rect rect, d dVar) {
        measureChildWithMargins(view, 0, 0);
        int decoratedMeasuredWidth = getDecoratedMeasuredWidth(view);
        int decoratedMeasuredHeight = getDecoratedMeasuredHeight(view);
        if (fVar.f388883a.f388881a.ordinal() != 1) {
            int paddingLeft = getPaddingLeft();
            int iW = w();
            dVar.getClass();
            if (!g.b(i16, decoratedMeasuredWidth, paddingLeft, iW, 0, fVar)) {
                rect.left = i16;
                rect.top = i17;
                rect.right = i16 + decoratedMeasuredWidth;
                rect.bottom = i17 + decoratedMeasuredHeight;
                return false;
            }
            int paddingLeft2 = getPaddingLeft();
            rect.left = paddingLeft2;
            int i19 = i17 + i18;
            rect.top = i19;
            rect.right = paddingLeft2 + decoratedMeasuredWidth;
            rect.bottom = i19 + decoratedMeasuredHeight;
        } else {
            int paddingLeft3 = getPaddingLeft();
            int iW2 = w();
            dVar.getClass();
            if (!g.b(i16, decoratedMeasuredWidth, paddingLeft3, iW2, 0, fVar)) {
                rect.left = i16 - decoratedMeasuredWidth;
                rect.top = i17;
                rect.right = i16;
                rect.bottom = i17 + decoratedMeasuredHeight;
                return false;
            }
            rect.left = w() - decoratedMeasuredWidth;
            rect.top = i17 + i18;
            rect.right = w();
            rect.bottom = rect.top + decoratedMeasuredHeight;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(c2 c2Var, c2 c2Var2) {
        j jVar = this.f100882n;
        if (c2Var != null && jVar.f388894e) {
            try {
                jVar.f388894e = false;
                c2Var.unregisterAdapterDataObserver(jVar);
            } catch (IllegalStateException unused) {
            }
        }
        if (c2Var2 != null) {
            jVar.f388894e = true;
            c2Var2.registerAdapterDataObserver(jVar);
        }
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f100875d = recyclerView;
        g gVar = new g(this, recyclerView);
        this.f100880i = gVar;
        this.f100881m = new a(this.f100878g.f388882b, gVar.c());
        if (this.f100880i.c() == 0) {
            if (this.f100885q == null) {
                this.f100885q = new b(this, recyclerView);
            }
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(this.f100885q);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, w2 w2Var) {
        super.onDetachedFromWindow(recyclerView, w2Var);
        if (this.f100885q != null) {
            recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this.f100885q);
            this.f100885q = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i16, int i17) {
        a aVar = this.f100881m;
        if (aVar.g()) {
            aVar.c(i16);
            SparseArray sparseArray = aVar.f419977c;
            int size = sparseArray.size();
            while (true) {
                size--;
                if (size < i16) {
                    break;
                } else {
                    sparseArray.put(size + i17, (Point) sparseArray.get(size));
                }
            }
            for (int i18 = i16; i18 < i16 + i17; i18++) {
                sparseArray.remove(i18);
            }
            aVar.e();
        }
        super.onItemsAdded(recyclerView, i16, i17);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f100878g = e.a(this.f100879h);
        a aVar = this.f100881m;
        if (aVar != null) {
            aVar.f419977c.clear();
            aVar.f419978d.clear();
        }
        this.f100881m = new a(this.f100878g.f388882b, this.f100880i.c());
        super.onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i16, int i17, int i18) {
        int i19;
        SparseArray sparseArray;
        a aVar = this.f100881m;
        if (aVar.g()) {
            aVar.c(Math.min(i16, i17));
            Point[] pointArr = new Point[i18];
            int i26 = i16;
            while (true) {
                i19 = i16 + i18;
                sparseArray = aVar.f419977c;
                if (i26 >= i19) {
                    break;
                }
                pointArr[i26 - i16] = (Point) sparseArray.get(i26);
                i26++;
            }
            int i27 = i16 - i17;
            int i28 = 0;
            boolean z16 = i27 > 0;
            int iAbs = Math.abs(i27);
            if (!z16) {
                iAbs -= i18;
            }
            if (z16) {
                i19 = i16 - 1;
            }
            int i29 = z16 ? -1 : 1;
            for (int i36 = 0; i36 < iAbs; i36++) {
                sparseArray.put(i19 - (i29 * i18), (Point) sparseArray.get(i19));
                i19 += i29;
            }
            int i37 = !z16 ? iAbs + i16 : i17;
            while (i28 < i18) {
                sparseArray.put(i37, pointArr[i28]);
                i28++;
                i37++;
            }
            aVar.e();
        }
        super.onItemsMoved(recyclerView, i16, i17, i18);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i16, int i17) {
        a aVar = this.f100881m;
        if (aVar.g()) {
            aVar.c(i16);
            int i18 = i16 + i17;
            SparseArray sparseArray = aVar.f419977c;
            int size = i18 > sparseArray.size() ? sparseArray.size() - i16 : i17;
            for (int i19 = 0; i19 < size; i19++) {
                sparseArray.remove(i16 + i19);
            }
            for (int i26 = i16 + size; i26 < sparseArray.size() + size; i26++) {
                Point point = (Point) sparseArray.get(i26);
                sparseArray.remove(i26);
                sparseArray.put(i26 - size, point);
            }
            aVar.e();
        }
        super.onItemsRemoved(recyclerView, i16, i17);
        j jVar = this.f100882n;
        jVar.getClass();
        jVar.f388890a.postOnAnimation(new i(jVar, recyclerView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i16, int i17) {
        this.f100881m.b(i16, i17);
        super.onItemsUpdated(recyclerView, i16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayoutChildren(androidx.recyclerview.widget.w2 r29, androidx.recyclerview.widget.e3 r30) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.flow.FlowLayoutManager.onLayoutChildren(androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3):void");
    }

    public final int p(int i16) {
        return q(getChildAt(i16));
    }

    public final int q(View view) {
        if (view == null) {
            return -1;
        }
        return ((RecyclerView.LayoutParams) view.getLayoutParams()).a();
    }

    public final int r(int i16) {
        View childAt = getChildAt(i16);
        int decoratedMeasuredHeight = getDecoratedMeasuredHeight(childAt);
        int decoratedMeasuredHeight2 = getDecoratedMeasuredHeight(childAt);
        int i17 = i16;
        int i18 = i17;
        while (i17 >= 0 && !s(i17, f.a(this.f100878g))) {
            View childAt2 = getChildAt(i17);
            if (getDecoratedMeasuredHeight(childAt2) > decoratedMeasuredHeight) {
                decoratedMeasuredHeight = getDecoratedMeasuredHeight(childAt2);
                i18 = i17;
            }
            i17--;
        }
        if (decoratedMeasuredHeight < getDecoratedMeasuredHeight(getChildAt(i17))) {
            decoratedMeasuredHeight = getDecoratedMeasuredHeight(getChildAt(i17));
        } else {
            i17 = i18;
        }
        int decoratedMeasuredHeight3 = decoratedMeasuredHeight2;
        int i19 = i16;
        while (i16 < getChildCount()) {
            f fVarA = f.a(this.f100878g);
            int i26 = fVarA.f388883a.f388882b;
            boolean zS = true;
            if ((!(i26 > 0) || fVarA.f388884b != i26) && getChildCount() != 0 && i16 != getChildCount() - 1) {
                zS = s(i16 + 1, fVarA);
            }
            if (zS) {
                break;
            }
            View childAt3 = getChildAt(i16);
            if (getDecoratedMeasuredHeight(childAt3) > decoratedMeasuredHeight3) {
                decoratedMeasuredHeight3 = getDecoratedMeasuredHeight(childAt3);
                i19 = i16;
            }
            i16++;
        }
        if (decoratedMeasuredHeight3 < getDecoratedMeasuredHeight(getChildAt(i16))) {
            decoratedMeasuredHeight3 = getDecoratedMeasuredHeight(getChildAt(i16));
        } else {
            i16 = i19;
        }
        return decoratedMeasuredHeight >= decoratedMeasuredHeight3 ? i17 : i16;
    }

    public final boolean s(int i16, f fVar) {
        if (i16 == 0) {
            return true;
        }
        return fVar.f388883a.f388881a.ordinal() != 1 ? getDecoratedLeft(getChildAt(i16)) <= getPaddingLeft() : getDecoratedRight(getChildAt(i16)) >= w();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        this.f100876e = i16;
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0163 A[EDGE_INSN: B:124:0x0163->B:48:0x0163 BREAK  A[LOOP:0: B:31:0x0091->B:47:0x015f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015f A[LOOP:0: B:31:0x0091->B:47:0x015f, LOOP_END] */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int scrollVerticallyBy(int r23, androidx.recyclerview.widget.w2 r24, androidx.recyclerview.widget.e3 r25) {
        /*
            Method dump skipped, instructions count: 900
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.flow.FlowLayoutManager.scrollVerticallyBy(int, androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setAutoMeasureEnabled(boolean z16) {
        super.setAutoMeasureEnabled(z16);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(int i16, int i17) {
        j jVar = this.f100882n;
        if (jVar.f388891b) {
            jVar.f388892c = Math.max(i16, jVar.f388895f.intValue());
            jVar.f388893d = Math.max(i17, jVar.f388897h.intValue());
        } else {
            jVar.f388892c = i16;
            jVar.f388893d = i17;
        }
        super.setMeasuredDimension(jVar.f388892c, jVar.f388893d);
        int i18 = jVar.f388893d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        c cVar = new c(this, recyclerView.getContext());
        cVar.f7684a = i16;
        startSmoothScroll(cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return true;
    }

    public final Point t() {
        return this.f100880i.a(f.a(this.f100878g));
    }

    public final boolean u(int i16) {
        View childAt = getChildAt(r(i16));
        return Rect.intersects(new Rect(getPaddingLeft(), getPaddingTop(), w(), n()), new Rect(getPaddingLeft(), getDecoratedTop(childAt), w(), getDecoratedBottom(childAt)));
    }

    public final void v(int i16, w2 w2Var) {
        while (!s(i16, f.a(this.f100878g))) {
            i16--;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(getChildAt(i16));
        while (true) {
            i16++;
            if (i16 >= getChildCount() || s(i16, f.a(this.f100878g))) {
                break;
            } else {
                linkedList.add(getChildAt(i16));
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            removeAndRecycleView((View) it.next(), w2Var);
        }
    }

    public final int w() {
        return getWidth() - getPaddingRight();
    }

    public final Point x(Rect rect, f fVar) {
        return fVar.f388883a.f388881a.ordinal() != 1 ? new Point(getPaddingLeft() + rect.width(), rect.top) : new Point(w() - rect.width(), rect.top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i16, int i17, Object obj) {
        this.f100881m.b(i16, i17);
        super.onItemsUpdated(recyclerView, i16, i17, obj);
    }
}
