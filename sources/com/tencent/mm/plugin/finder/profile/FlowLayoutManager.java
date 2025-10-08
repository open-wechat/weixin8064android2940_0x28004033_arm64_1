package com.tencent.mm.plugin.finder.profile;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import pp2.pa;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/FlowLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "Lpp2/pa;", "<init>", "()V", "com/tencent/mm/plugin/finder/profile/c0", "com/tencent/mm/plugin/finder/profile/d0", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class FlowLayoutManager extends RecyclerView.LayoutManager implements pa {

    /* renamed from: d, reason: collision with root package name */
    public final FlowLayoutManager f116374d;

    /* renamed from: e, reason: collision with root package name */
    public int f116375e;

    /* renamed from: f, reason: collision with root package name */
    public int f116376f;

    /* renamed from: g, reason: collision with root package name */
    public int f116377g;

    /* renamed from: h, reason: collision with root package name */
    public int f116378h;

    /* renamed from: i, reason: collision with root package name */
    public int f116379i;

    /* renamed from: m, reason: collision with root package name */
    public int f116380m;

    /* renamed from: n, reason: collision with root package name */
    public d0 f116381n;

    /* renamed from: o, reason: collision with root package name */
    public final List f116382o;

    /* renamed from: p, reason: collision with root package name */
    public final SparseArray f116383p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f116384q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f116385r;

    /* renamed from: s, reason: collision with root package name */
    public int f116386s;

    public FlowLayoutManager() {
        setAutoMeasureEnabled(true);
        this.f116374d = this;
        this.f116381n = new d0(this);
        this.f116382o = new ArrayList();
        this.f116383p = new SparseArray();
        this.f116385r = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically, reason: from getter */
    public boolean getF116385r() {
        return this.f116385r;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public final void m(w2 w2Var, e3 e3Var) {
        if (e3Var.f7703g || getItemCount() == 0) {
            return;
        }
        List list = this.f116382o;
        int size = ((ArrayList) list).size();
        for (int i16 = 0; i16 < size; i16++) {
            List list2 = ((d0) ((ArrayList) list).get(i16)).f116414c;
            int size2 = list2.size();
            for (int i17 = 0; i17 < size2; i17++) {
                View view = ((c0) list2.get(i17)).f116406b;
                measureChildWithMargins(view, 0, 0);
                addView(view);
                Rect rect = ((c0) list2.get(i17)).f116407c;
                int i18 = rect.left;
                int i19 = rect.top;
                int i26 = this.f116379i;
                layoutDecoratedWithMargins(view, i18, i19 - i26, rect.right, rect.bottom - i26);
            }
        }
    }

    public final void n() {
        List list = this.f116381n.f116414c;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            c0 c0Var = (c0) list.get(i16);
            int position = getPosition(c0Var.f116406b);
            SparseArray sparseArray = this.f116383p;
            float f16 = ((Rect) sparseArray.get(position)).top;
            d0 d0Var = this.f116381n;
            float f17 = 2;
            if (f16 < d0Var.f116412a + ((d0Var.f116413b - ((c0) list.get(i16)).f116405a) / f17)) {
                Rect rect = (Rect) sparseArray.get(position);
                if (rect == null) {
                    rect = new Rect();
                }
                int i17 = ((Rect) sparseArray.get(position)).left;
                d0 d0Var2 = this.f116381n;
                int i18 = (int) (d0Var2.f116412a + ((d0Var2.f116413b - ((c0) list.get(i16)).f116405a) / f17));
                int i19 = ((Rect) sparseArray.get(position)).right;
                d0 d0Var3 = this.f116381n;
                rect.set(i17, i18, i19, (int) (d0Var3.f116412a + ((d0Var3.f116413b - ((c0) list.get(i16)).f116405a) / f17) + getDecoratedMeasuredHeight(r4)));
                sparseArray.put(position, rect);
                c0Var.f116407c = rect;
                list.set(i16, c0Var);
            }
        }
        d0 d0Var4 = this.f116381n;
        d0Var4.getClass();
        d0Var4.f116414c = list;
        ((ArrayList) this.f116382o).add(this.f116381n);
        this.f116381n = new d0(this);
    }

    public int o(int i16) {
        List list = this.f116382o;
        if (i16 < ((ArrayList) list).size()) {
            return ((d0) ((ArrayList) list).get(i16)).f116414c.size();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0125 A[Catch: Exception -> 0x0141, TryCatch #2 {Exception -> 0x0141, blocks: (B:16:0x0074, B:19:0x0087, B:21:0x0098, B:23:0x00a3, B:24:0x00a8, B:38:0x011d, B:40:0x0125, B:41:0x012d, B:43:0x0131, B:29:0x00d4, B:31:0x00d8, B:32:0x00e2, B:34:0x00f5, B:35:0x00fa), top: B:57:0x0074 }] */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayoutChildren(androidx.recyclerview.widget.w2 r18, androidx.recyclerview.widget.e3 r19) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.FlowLayoutManager.onLayoutChildren(androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3):void");
    }

    public final int p() {
        FlowLayoutManager flowLayoutManager = this.f116374d;
        return (flowLayoutManager.getHeight() - flowLayoutManager.getPaddingBottom()) - flowLayoutManager.getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 recycler, e3 state) {
        kotlin.jvm.internal.o.g(recycler, "recycler");
        kotlin.jvm.internal.o.g(state, "state");
        int i17 = this.f116380m;
        int i18 = this.f116379i;
        if (i18 + i16 < 0) {
            i16 = -i18;
        } else if (i18 + i16 > i17 - p()) {
            i16 = (this.f116380m - p()) - this.f116379i;
        }
        this.f116379i += i16;
        offsetChildrenVertical(-i16);
        m(recycler, state);
        return i16;
    }
}
