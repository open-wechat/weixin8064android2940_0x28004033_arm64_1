package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderTagView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class gj extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final int[] f97878d = new int[2];

    /* renamed from: e */
    public final int[] f97879e = new int[2];

    /* renamed from: f */
    public final /* synthetic */ hj f97880f;

    public gj(hj hjVar) {
        this.f97880f = hjVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedTagsConvert$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 2) {
            hj hjVar = this.f97880f;
            if (!hjVar.f97953f) {
                gj2.b bVar = hjVar.f97952e;
                View viewA = bVar.a();
                FinderTagView.f123659w.a();
                if (viewA.findViewById(R.id.egh) == null) {
                    hjVar.f97953f = true;
                    FinderTagView finderTagView = hjVar.f97954g;
                    ViewParent parent = finderTagView != null ? finderTagView.getParent() : null;
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(hjVar.f97954g);
                        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                        FinderTagView finderTagView2 = hjVar.f97954g;
                        layoutParams.height = finderTagView2 != null ? finderTagView2.getHeight() : -2;
                    }
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams2.gravity = 48;
                    View viewA2 = bVar.a();
                    kotlin.jvm.internal.o.e(viewA2, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) viewA2).addView(hjVar.f97954g, layoutParams2);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedTagsConvert$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedTagsConvert$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (hj.f97951i > -2) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArr = new int[staggeredGridLayoutManager.f7602d];
            staggeredGridLayoutManager.u(iArr);
            int i18 = iArr[0];
            int i19 = hj.f97951i;
            hj hjVar = this.f97880f;
            if (i18 == i19) {
                androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(i19);
                kotlin.jvm.internal.o.e(h3VarO0, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.SimpleViewHolder");
                c75.s0 s0Var = (c75.s0) h3VarO0;
                View view = s0Var.itemView;
                int[] iArr2 = this.f97878d;
                view.getLocationInWindow(iArr2);
                int[] iArr3 = this.f97879e;
                recyclerView.getLocationInWindow(iArr3);
                int i26 = iArr3[1] - iArr2[1];
                if (i26 > 0) {
                    View viewA = hjVar.f97952e.a();
                    kotlin.jvm.internal.o.e(viewA, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) viewA;
                    if (!hjVar.f97953f) {
                        hjVar.f97953f = true;
                        FrameLayout frameLayout = (FrameLayout) s0Var.n(R.id.nwt);
                        FinderTagView.f123659w.a();
                        View viewN = s0Var.n(R.id.egh);
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(4);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedTagsConvert", "changeToDecorView", "(Landroid/view/ViewGroup;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedTagsConvert", "changeToDecorView", "(Landroid/view/ViewGroup;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        frameLayout.getLayoutParams().height = viewN.getHeight();
                        frameLayout.removeView(viewN);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 48;
                        viewGroup.addView(viewN, layoutParams);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedTagsConvert", "changeToDecorView", "(Landroid/view/ViewGroup;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedTagsConvert", "changeToDecorView", "(Landroid/view/ViewGroup;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                } else if (i26 <= 0) {
                    View viewA2 = hjVar.f97952e.a();
                    kotlin.jvm.internal.o.e(viewA2, "null cannot be cast to non-null type android.view.ViewGroup");
                    hjVar.n((ViewGroup) viewA2, s0Var, recyclerView);
                }
            } else {
                androidx.recyclerview.widget.h3 h3VarO02 = recyclerView.o0(i19);
                if (h3VarO02 != null) {
                    View viewA3 = hjVar.f97952e.a();
                    kotlin.jvm.internal.o.e(viewA3, "null cannot be cast to non-null type android.view.ViewGroup");
                    hjVar.n((ViewGroup) viewA3, (c75.s0) h3VarO02, recyclerView);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedTagsConvert$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
