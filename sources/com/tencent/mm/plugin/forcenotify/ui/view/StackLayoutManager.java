package com.tencent.mm.plugin.forcenotify.ui.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.r2;
import androidx.recyclerview.widget.t2;
import androidx.recyclerview.widget.w2;
import bs2.a;
import bs2.b;
import bs2.c;
import bs2.d;
import bs2.e;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/forcenotify/ui/view/StackLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "bs2/b", "bs2/c", "plugin-force-notify_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class StackLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: d, reason: collision with root package name */
    public final int f129158d;

    /* renamed from: e, reason: collision with root package name */
    public final int f129159e;

    /* renamed from: f, reason: collision with root package name */
    public final float f129160f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f129161g;

    /* renamed from: h, reason: collision with root package name */
    public final p f129162h;

    /* renamed from: i, reason: collision with root package name */
    public int f129163i;

    /* renamed from: m, reason: collision with root package name */
    public int f129164m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f129165n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f129166o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f129167p;

    /* renamed from: q, reason: collision with root package name */
    public int f129168q = Integer.MAX_VALUE;

    /* renamed from: r, reason: collision with root package name */
    public int f129169r;

    /* renamed from: s, reason: collision with root package name */
    public final List f129170s;

    /* renamed from: t, reason: collision with root package name */
    public r2 f129171t;

    /* renamed from: u, reason: collision with root package name */
    public t2 f129172u;

    public StackLayoutManager(int i16, int i17, float f16, boolean z16, p pVar) {
        this.f129158d = i16;
        this.f129159e = i17;
        this.f129160f = f16;
        this.f129161g = z16;
        this.f129162h = pVar;
        ArrayList arrayList = new ArrayList();
        this.f129170s = arrayList;
        a aVar = new a(i16);
        if (arrayList.contains(aVar)) {
            return;
        }
        arrayList.add(aVar);
    }

    public static final void m(StackLayoutManager stackLayoutManager, RecyclerView recyclerView, b bVar) {
        int iN = stackLayoutManager.n();
        b bVar2 = b.f17726f;
        if (bVar == bVar2 ? stackLayoutManager.p() >= stackLayoutManager.f129160f : bVar == b.f17724d) {
            iN++;
        }
        boolean z16 = bVar != bVar2;
        if (z16) {
            stackLayoutManager.f129166o = false;
            stackLayoutManager.f129167p = true;
        }
        if (recyclerView != null) {
            stackLayoutManager.q(iN, recyclerView, true, z16);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return getItemCount() != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public final int n() {
        if (getWidth() == 0 || getHeight() == 0) {
            return 0;
        }
        return this.f129164m / getHeight();
    }

    public final void o(w2 w2Var, boolean z16) {
        List list;
        String str;
        int i16;
        int i17;
        if (w2Var == null) {
            return;
        }
        int iN = n();
        int iMin = Math.min(this.f129158d + iN, getItemCount() - 1);
        boolean z17 = this.f129164m % getHeight() == 0;
        if (z16 && z17 && iN != (i17 = this.f129163i)) {
            p pVar = this.f129162h;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i17), Integer.valueOf(iN));
            }
            this.f129163i = iN;
        }
        ArrayList arrayList = new ArrayList();
        String str2 = "getViewForPosition(...)";
        if (iN <= iMin) {
            int i18 = iN;
            while (true) {
                View viewF = w2Var.f(i18);
                o.f(viewF, "getViewForPosition(...)");
                arrayList.add(viewF);
                if (i18 == iMin) {
                    break;
                } else {
                    i18++;
                }
            }
        }
        if (iN <= iMin) {
            int i19 = iMin;
            while (true) {
                View view = (View) arrayList.get(i19 - iN);
                addView(view);
                measureChild(view, 0, 0);
                if (i19 == iN) {
                    break;
                } else {
                    i19--;
                }
            }
        }
        List list2 = this.f129170s;
        if (iN <= iMin) {
            int i26 = iMin;
            while (true) {
                int i27 = i26 - iN;
                View view2 = (View) arrayList.get(i27);
                View view3 = i27 <= 0 ? null : (View) arrayList.get(i27 - 1);
                View view4 = i27 < c0.h(arrayList) ? (View) arrayList.get(i27 + 1) : null;
                if (view2 != null) {
                    int width = (getWidth() - getDecoratedMeasuredWidth(view2)) / 2;
                    int height = i27 == 0 ? (-this.f129164m) % getHeight() : (int) (this.f129159e * (i27 - p()));
                    layoutDecorated(view2, width, height, width + getDecoratedMeasuredWidth(view2), height + getDecoratedMeasuredHeight(view2));
                }
                Iterator it = ((ArrayList) list2).iterator();
                while (it.hasNext()) {
                    ((c) it.next()).b(view2, i26, iN, p(), view3, view4);
                    arrayList = arrayList;
                    list2 = list2;
                    str2 = str2;
                    iMin = iMin;
                }
                int i28 = i26;
                list = list2;
                str = str2;
                ArrayList arrayList2 = arrayList;
                i16 = iMin;
                if (i28 == iN) {
                    break;
                }
                i26 = i28 - 1;
                arrayList = arrayList2;
                list2 = list;
                str2 = str;
                iMin = i16;
            }
        } else {
            list = list2;
            str = "getViewForPosition(...)";
            i16 = iMin;
        }
        int i29 = iN - 1;
        if (i29 >= 0) {
            View viewF2 = w2Var.f(i29);
            o.f(viewF2, str);
            Iterator it5 = ((ArrayList) list).iterator();
            while (it5.hasNext()) {
                ((c) it5.next()).a(viewF2);
            }
            removeAndRecycleView(viewF2, w2Var);
        }
        int i36 = i16 + 1;
        if (i36 < getItemCount()) {
            View viewF3 = w2Var.f(i36);
            o.f(viewF3, str);
            Iterator it6 = ((ArrayList) list).iterator();
            while (it6.hasNext()) {
                ((c) it6.next()).a(viewF3);
            }
            removeAndRecycleView(viewF3, w2Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        d dVar = new d(this, recyclerView);
        this.f129171t = dVar;
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(dVar);
        }
        e eVar = new e(this, recyclerView);
        this.f129172u = eVar;
        if (recyclerView != null) {
            recyclerView.f(eVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, w2 w2Var) {
        super.onDetachedFromWindow(recyclerView, w2Var);
        r2 onFlingListener = recyclerView != null ? recyclerView.getOnFlingListener() : null;
        r2 r2Var = this.f129171t;
        if (r2Var == null) {
            o.o("onFlingListener");
            throw null;
        }
        if (o.b(onFlingListener, r2Var)) {
            recyclerView.setOnFlingListener(null);
        }
        if (recyclerView != null) {
            t2 t2Var = this.f129172u;
            if (t2Var != null) {
                recyclerView.U0(t2Var);
            } else {
                o.o("onScrollListener");
                throw null;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i16, int i17) {
        o.g(recyclerView, "recyclerView");
        m2.j("MsgWindow", "onItemsAdded positionStart = " + i16 + ", itemCount = " + i17, null);
        if (i16 > n()) {
            i17 = 0;
        }
        this.f129164m += getHeight() * i17;
        this.f129163i += i17;
        if (this.f129166o) {
            this.f129168q += i17 * getHeight();
        }
        this.f129164m = Math.max(this.f129164m, 0);
        this.f129163i = Math.max(this.f129163i, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i16, int i17, int i18) {
        o.g(recyclerView, "recyclerView");
        m2.j("MsgWindow", "onItemsMoved from = " + i16 + ", to = " + i17 + ", itemCount = " + i18, null);
        if (i18 != 1) {
            return;
        }
        int iN = n();
        if (i16 != iN) {
            int i19 = (i17 > iN ? 0 : 1) - (i16 < iN ? 1 : 0);
            this.f129164m += getHeight() * i19;
            this.f129163i += i19;
            if (this.f129166o) {
                this.f129168q += i19 * getHeight();
            }
        } else {
            this.f129164m = (getHeight() * i17) + (this.f129164m % getHeight());
            this.f129163i = i17;
            if (this.f129166o) {
                this.f129168q = i17 * getHeight();
            }
        }
        this.f129164m = r(this.f129164m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i16, int i17) {
        o.g(recyclerView, "recyclerView");
        m2.j("MsgWindow", "onItemsRemoved positionStart = " + i16 + ", itemCount = " + i17, null);
        int iMax = Math.max((Math.min((i17 + i16) + (-1), n() + (-1)) - i16) + 1, 0);
        this.f129164m = this.f129164m - (getHeight() * iMax);
        this.f129163i = this.f129163i - iMax;
        if (this.f129166o) {
            this.f129168q -= iMax * getHeight();
        }
        this.f129164m = Math.max(this.f129164m, 0);
        this.f129163i = Math.max(this.f129163i, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        super.onLayoutChildren(w2Var, e3Var);
        if (w2Var == null) {
            return;
        }
        detachAndScrapAttachedViews(w2Var);
        if (getItemCount() <= 0) {
            return;
        }
        this.f129164m = r(this.f129164m);
        o(w2Var, false);
    }

    public final float p() {
        if (getWidth() == 0 || getHeight() == 0) {
            return 0.0f;
        }
        return ((this.f129164m % getHeight()) * 1.0f) / getHeight();
    }

    public final void q(int i16, RecyclerView recyclerView, boolean z16, boolean z17) {
        int height = i16 * getHeight();
        int i17 = height - this.f129164m;
        if (z17 && Math.abs(i17) > 0) {
            this.f129169r = height;
        } else if (z17) {
            this.f129167p = false;
            if (!this.f129166o) {
                this.f129168q = Integer.MAX_VALUE;
            }
        }
        if (z16) {
            recyclerView.smoothScrollBy(0, i17);
        } else {
            recyclerView.scrollBy(0, i17);
        }
    }

    public final int r(int i16) {
        return Math.max(Math.min(i16, getHeight() * (getItemCount() - 1)), 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        this.f129164m = getHeight() * i16;
        this.f129163i = i16;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        if (w2Var == null) {
            return 0;
        }
        int height = this.f129164m + i16;
        int i17 = this.f129168q;
        b bVar = height > i17 ? b.f17724d : b.f17725e;
        if (this.f129161g && ((this.f129166o || this.f129167p) && i17 != Integer.MAX_VALUE && Math.abs(height - i17) > getHeight())) {
            height = bVar == b.f17724d ? this.f129168q + getHeight() : this.f129168q - getHeight();
        }
        int iR = r(height);
        this.f129164m = iR;
        if (this.f129167p && iR == this.f129169r) {
            this.f129167p = false;
            if (!this.f129166o) {
                this.f129168q = Integer.MAX_VALUE;
            }
        }
        int i18 = (iR - height) + i16;
        if (i18 == 0) {
            return 0;
        }
        detachAndScrapAttachedViews(w2Var);
        o(w2Var, true);
        return i18;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        if (recyclerView != null) {
            q(i16, recyclerView, true, false);
        }
    }
}
