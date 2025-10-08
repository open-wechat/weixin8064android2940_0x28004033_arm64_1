package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class a8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f97352d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97353e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f97354f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f97355g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f97356h;

    public a8(od odVar, c75.s0 s0Var, View view, View view2, View view3) {
        this.f97352d = odVar;
        this.f97353e = s0Var;
        this.f97354f = view;
        this.f97355g = view2;
        this.f97356h = view3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        View view = this.f97355g;
        od odVar = this.f97352d;
        odVar.getClass();
        c75.s0 s0Var = this.f97353e;
        View viewN = s0Var.n(R.id.gbz);
        if (viewN != null && (viewGroup = (ViewGroup) s0Var.n(R.id.f41053ee3)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "realAdjustSeekLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "realAdjustSeekLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            s0Var.itemView.getLocationInWindow(iArr);
            View view2 = this.f97354f;
            view2.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - iArr[0];
            boolean z16 = true;
            iArr2[1] = iArr2[1] - iArr[1];
            int childCount = viewGroup.getChildCount();
            int i16 = 0;
            while (true) {
                if (i16 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i16);
                if (childAt.getVisibility() == 0) {
                    if (childAt.getAlpha() == 0.0f ? z16 : false) {
                        continue;
                    } else if (!odVar.L.contains(Integer.valueOf(childAt.getId()))) {
                        viewN = childAt;
                        break;
                    }
                }
                i16++;
                z16 = true;
            }
            viewN.getLocationInWindow(iArr3);
            iArr3[0] = iArr3[0] - iArr[0];
            int i17 = iArr3[1] - iArr[1];
            iArr3[1] = i17;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            int i18 = layoutParams2.topMargin;
            int height = this.f97356h.getHeight();
            int height2 = view.getHeight();
            int i19 = height2 - height;
            Context context = s0Var.f20431e;
            int dimension = (int) context.getResources().getDimension(R.dimen.f36535df);
            if (iArr2[1] + view2.getHeight() + height > i17) {
                int dimension2 = (int) context.getResources().getDimension(R.dimen.f36550dv);
                layoutParams2.topMargin = (i17 - height2) - dimension2;
                viewGroup.setPadding(viewGroup.getPaddingLeft(), dimension + height2 + dimension2, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            } else {
                layoutParams2.topMargin = ((iArr2[1] + view2.getHeight()) - i19) + ((int) context.getResources().getDimension(R.dimen.f36490c9));
                viewGroup.setPadding(viewGroup.getPaddingLeft(), dimension, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            }
            if (layoutParams2.topMargin != i18) {
                view.requestLayout();
            }
        }
        odVar.s(s0Var);
        odVar.u(s0Var);
    }
}
