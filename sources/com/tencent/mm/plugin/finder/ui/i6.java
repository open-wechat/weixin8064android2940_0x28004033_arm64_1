package com.tencent.mm.plugin.finder.ui;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class i6 extends androidx.recyclerview.widget.v1 {

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f121663f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f121664g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayoutManager f121665h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f121666i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f121667j;

    /* renamed from: k, reason: collision with root package name */
    public RecyclerView f121668k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f121669l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f121670m;

    /* renamed from: n, reason: collision with root package name */
    public int f121671n;

    /* renamed from: o, reason: collision with root package name */
    public Runnable f121672o;

    /* renamed from: p, reason: collision with root package name */
    public int f121673p;

    /* renamed from: q, reason: collision with root package name */
    public int f121674q;

    /* renamed from: r, reason: collision with root package name */
    public View f121675r;

    /* renamed from: s, reason: collision with root package name */
    public View f121676s;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f121677t;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f121678u;

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    public i6() {
        HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf(R.id.gvs));
        this.f121663f = hashSet;
        HashSet hashSet2 = new HashSet();
        hashSet2.add(Integer.valueOf(R.id.mfh));
        this.f121664g = hashSet2;
        this.f121666i = oh5.h.a(new h6(this));
        this.f121667j = oh5.h.a(new g6(this));
        this.f121670m = true;
        this.f121673p = -1;
        this.f121674q = -1;
        this.f121677t = new int[2];
        this.f121678u = new Rect();
    }

    public static final void n(i6 i6Var, RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, int i16, int i17, int i18) {
        i6Var.getClass();
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        if ((adapter != null ? adapter.getItemCount() : 0) <= 1) {
            return;
        }
        if (i16 != i17 && i16 == 1) {
            int iW = i18 > 0 ? linearLayoutManager.w() : linearLayoutManager.y();
            androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(iW);
            if (i18 > 0 || iW != 0) {
                i6Var.p(h3VarO0, R.id.f41053ee3);
                i6Var.p(h3VarO0, R.id.edq);
                i6Var.p(h3VarO0, R.id.efr);
                i6Var.p(h3VarO0, R.id.kp7);
                c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
                if ((s0Var != null ? s0Var.f20435i : null) instanceof sf2.f1) {
                    i6Var.p(h3VarO0, R.id.f40850dk3);
                    return;
                }
                return;
            }
            return;
        }
        if ((i17 == 1 || i17 == 2) && i16 != i17) {
            int iW2 = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            androidx.recyclerview.widget.h3 h3VarO02 = recyclerView.o0(iW2);
            androidx.recyclerview.widget.h3 h3VarO03 = recyclerView.o0(iY);
            i6Var.t(h3VarO02, R.id.f41053ee3);
            i6Var.t(h3VarO03, R.id.f41053ee3);
            i6Var.t(h3VarO02, R.id.efr);
            i6Var.t(h3VarO03, R.id.efr);
            i6Var.t(h3VarO02, R.id.edq);
            i6Var.t(h3VarO03, R.id.edq);
            i6Var.t(h3VarO02, R.id.kp7);
            i6Var.t(h3VarO03, R.id.kp7);
            c75.s0 s0Var2 = h3VarO02 instanceof c75.s0 ? (c75.s0) h3VarO02 : null;
            if ((s0Var2 != null ? s0Var2.f20435i : null) instanceof sf2.f1) {
                i6Var.t(h3VarO02, R.id.f40850dk3);
            }
            c75.s0 s0Var3 = h3VarO03 instanceof c75.s0 ? (c75.s0) h3VarO03 : null;
            if ((s0Var3 != null ? s0Var3.f20435i : null) instanceof sf2.f1) {
                i6Var.t(h3VarO03, R.id.f40850dk3);
            }
        }
    }

    @Override // androidx.recyclerview.widget.o3
    public void b(RecyclerView recyclerView) {
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            this.f121668k = recyclerView;
            this.f121665h = linearLayoutManager;
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(new c6(this, recyclerView, linearLayoutManager));
            }
            recyclerView.f(new e6(this, f0Var2, f0Var, linearLayoutManager));
        }
        super.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public int[] c(RecyclerView.LayoutManager layoutManager, View targetView) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        kotlin.jvm.internal.o.g(targetView, "targetView");
        int[] iArr = new int[2];
        boolean zR = r(targetView);
        oh5.g gVar = this.f121666i;
        if (zR) {
            Object tag = targetView.getTag(R.id.egq);
            androidx.recyclerview.widget.t1 t1Var = (androidx.recyclerview.widget.t1) ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(t1Var, "<get-verticalHelper>(...)");
            int iE = t1Var.e(targetView) - t1Var.k();
            targetView.getHeight();
            targetView.toString();
            iArr[1] = iE;
            if (tag == null || kotlin.jvm.internal.o.b(tag, Boolean.TRUE)) {
                iArr[1] = 0;
            }
            targetView.setTag(R.id.egq, Boolean.FALSE);
        } else {
            if (layoutManager.canScrollHorizontally()) {
                androidx.recyclerview.widget.t1 t1Var2 = (androidx.recyclerview.widget.t1) ((oh5.n) this.f121667j).getValue();
                kotlin.jvm.internal.o.f(t1Var2, "<get-horizontalHelper>(...)");
                int iE2 = t1Var2.e(targetView) - t1Var2.k();
                targetView.getHeight();
                targetView.toString();
                iArr[0] = iE2;
            } else {
                iArr[0] = 0;
            }
            if (layoutManager.getF116385r()) {
                androidx.recyclerview.widget.t1 t1Var3 = (androidx.recyclerview.widget.t1) ((oh5.n) gVar).getValue();
                kotlin.jvm.internal.o.f(t1Var3, "<get-verticalHelper>(...)");
                int iE3 = t1Var3.e(targetView) - t1Var3.k();
                targetView.getHeight();
                targetView.toString();
                iArr[1] = iE3;
            } else {
                iArr[1] = 0;
            }
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public androidx.recyclerview.widget.l1 e(RecyclerView.LayoutManager layoutManager) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        if (!(layoutManager instanceof FinderLinearLayoutManager)) {
            return super.e(layoutManager);
        }
        RecyclerView recyclerView = this.f121668k;
        if (recyclerView != null) {
            return new f6(this, layoutManager, recyclerView.getContext());
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public View f(RecyclerView.LayoutManager layoutManager) {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        boolean f116385r = layoutManager.getF116385r();
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount != 0) {
            float f16 = 0.0f;
            View view2 = null;
            int i18 = 0;
            while (true) {
                if (i18 >= childCount) {
                    view = view2;
                    break;
                }
                View childAt = layoutManager.getChildAt(i18);
                if (childAt != null && ((!f116385r || childAt.getHeight() > 0) && (f116385r || childAt.getWidth() > 0))) {
                    boolean zR = r(childAt);
                    Rect rect = this.f121678u;
                    if (zR && childAt.getGlobalVisibleRect(rect) && rect.height() > 0) {
                        Object tag = childAt.getTag(R.id.egq);
                        childAt.toString();
                        Objects.toString(rect);
                        Objects.toString(tag);
                        if (tag == null || kotlin.jvm.internal.o.b(tag, Boolean.TRUE)) {
                            view = childAt;
                        } else {
                            childAt.setTag(R.id.egq, Boolean.FALSE);
                        }
                    } else {
                        int iHeight = childAt.getGlobalVisibleRect(rect) ? f116385r ? rect.height() : rect.width() : 0;
                        int height = f116385r ? childAt.getHeight() : childAt.getWidth();
                        if (q(childAt) && childAt.getGlobalVisibleRect(rect) && rect.height() > 0) {
                            boolean z16 = this.f121669l;
                            View childAt2 = (!z16 || (i17 = i18 + 1) >= childCount) ? (z16 || (i16 = i18 + (-1)) < 0) ? null : layoutManager.getChildAt(i16) : layoutManager.getChildAt(i17);
                            if (childAt2 != null) {
                                iHeight += childAt2.getGlobalVisibleRect(rect) ? f116385r ? rect.height() : rect.width() : 0;
                                height += f116385r ? childAt2.getHeight() : childAt2.getWidth();
                                childAt.toString();
                                childAt2.toString();
                                childAt = childAt2;
                            }
                        }
                        float f17 = (iHeight * 1.0f) / height;
                        if (f16 < f17) {
                            view2 = childAt;
                            f16 = f17;
                        }
                    }
                }
                i18++;
            }
        }
        Objects.toString(view);
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int g(androidx.recyclerview.widget.RecyclerView.LayoutManager r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.i6.g(androidx.recyclerview.widget.RecyclerView$LayoutManager, int, int):int");
    }

    public final void o(RecyclerView recyclerView, LinearLayoutManager layoutManager, int i16, boolean z16) {
        View view;
        View view2;
        int i17;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        if (recyclerView.getHeight() > 0 && this.f121670m && i16 != 0) {
            int iW = layoutManager.w();
            int iY = layoutManager.y();
            if (this.f121673p != iW || iY != this.f121674q) {
                this.f121673p = iW;
                this.f121674q = iY;
                androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(iW);
                this.f121675r = (h3VarO0 == null || (view2 = h3VarO0.itemView) == null) ? null : view2.findViewById(R.id.hih);
                androidx.recyclerview.widget.h3 h3VarO02 = recyclerView.o0(iY);
                this.f121676s = (h3VarO02 == null || (view = h3VarO02.itemView) == null) ? null : view.findViewById(R.id.hih);
            }
            View view3 = this.f121675r;
            View view4 = this.f121676s;
            int[] iArr = this.f121677t;
            if (view3 != null) {
                view3.getLocationInWindow(iArr);
            }
            if (view3 == null) {
                i17 = 0;
            } else {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf((Math.abs(iArr[1]) * 1.0f) / recyclerView.getHeight()));
                Collections.reverse(arrayList);
                i17 = 0;
                ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderFullPagerSnapHelper", "checkMaskAlpha", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/LinearLayoutManager;IZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/FinderFullPagerSnapHelper", "checkMaskAlpha", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/LinearLayoutManager;IZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            if (view4 != null) {
                view4.getLocationInWindow(iArr);
            }
            if (view4 != null) {
                float fAbs = (Math.abs(iArr[1]) * 1.0f) / recyclerView.getHeight();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(fAbs));
                Collections.reverse(arrayList2);
                ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderFullPagerSnapHelper", "checkMaskAlpha", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/LinearLayoutManager;IZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view4.setAlpha(((Float) arrayList2.get(i17)).floatValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/ui/FinderFullPagerSnapHelper", "checkMaskAlpha", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/LinearLayoutManager;IZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            if (z16) {
                int childCount = recyclerView.getChildCount();
                for (int i18 = i17; i18 < childCount; i18++) {
                    View viewFindViewById = recyclerView.getChildAt(i18).findViewById(R.id.hih);
                    if (viewFindViewById != null && (viewPropertyAnimatorAnimate2 = viewFindViewById.animate()) != null) {
                        viewPropertyAnimatorAnimate2.cancel();
                    }
                    if (!kotlin.jvm.internal.o.a(viewFindViewById != null ? Float.valueOf(viewFindViewById.getAlpha()) : null, 0.0f) && viewFindViewById != null && (viewPropertyAnimatorAnimate = viewFindViewById.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(90L)) != null) {
                        duration.start();
                    }
                }
            }
        }
    }

    public final void p(androidx.recyclerview.widget.h3 h3Var, int i16) {
        View view;
        View viewFindViewById = (h3Var == null || (view = h3Var.itemView) == null) ? null : view.findViewById(i16);
        if (viewFindViewById != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = viewFindViewById.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            viewFindViewById.animate().alpha(0.2f).setDuration(110L).start();
        }
    }

    public final boolean q(View view) {
        if (view == null) {
            return false;
        }
        Iterator it = this.f121664g.iterator();
        while (it.hasNext()) {
            View viewFindViewById = view.findViewById(((Number) it.next()).intValue());
            if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
                return true;
            }
        }
        try {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
            if (recyclerView == null) {
                s("ignoreViewForViewData but view:" + view + " 's parent:" + view.getParent() + '!');
                return false;
            }
            androidx.recyclerview.widget.h3 h3VarV0 = recyclerView.v0(view);
            c75.s0 s0Var = h3VarV0 instanceof c75.s0 ? (c75.s0) h3VarV0 : null;
            if (s0Var == null) {
                s("ignoreViewForViewData but view:" + view + " 's viewHolder is null!");
                return false;
            }
            Object obj = s0Var.f20435i;
            if ((obj instanceof c75.o0 ? (c75.o0) obj : null) == null) {
                s("ignoreViewForViewData but " + s0Var.f20435i + " is not instance ScrollConfig!");
                return false;
            }
            s("ignoreViewForViewData " + s0Var.f20435i + " scrollToNext=true");
            return true;
        } catch (Exception e16) {
            j42.c.a(e16, "checkScrollConfig");
            ah0.z.a(np2.b.f313277b, "checkScrollConfigErr", false, null, null, false, false, null, 124, null);
            return false;
        }
    }

    public final boolean r(View view) {
        if (view == null) {
            return false;
        }
        Iterator it = this.f121663f.iterator();
        while (it.hasNext()) {
            View viewFindViewById = view.findViewById(((Number) it.next()).intValue());
            if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public final void s(String str) {
        boolean z16;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FullPagerSnapHelper", str, null);
        }
    }

    public final void t(androidx.recyclerview.widget.h3 h3Var, int i16) {
        View view;
        View viewFindViewById = (h3Var == null || (view = h3Var.itemView) == null) ? null : view.findViewById(i16);
        if (kotlin.jvm.internal.o.a(viewFindViewById != null ? Float.valueOf(viewFindViewById.getAlpha()) : null, 1.0f) || viewFindViewById == null) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewFindViewById.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        viewFindViewById.animate().alpha(1.0f).setDuration(110L).start();
    }
}
