package qi2;

import android.view.View;
import android.widget.TextView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class q implements com.google.android.material.appbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final int f337414a;

    /* renamed from: b, reason: collision with root package name */
    public final int f337415b;

    /* renamed from: c, reason: collision with root package name */
    public float f337416c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public final int f337417d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f337418e;

    public q(j0 j0Var) {
        this.f337418e = j0Var;
        this.f337414a = j0Var.getActivity().getResources().getColor(R.color.a9e);
        this.f337415b = j0Var.getActivity().getResources().getColor(R.color.f35330a);
        this.f337417d = is4.a.b(j0Var.getContext(), 72);
    }

    @Override // com.google.android.material.appbar.e
    public void a(AppBarLayout view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        float fMin = Math.min(1.0f, (Math.abs(i16) * 1.0f) / this.f337417d);
        if (fMin == this.f337416c) {
            return;
        }
        this.f337416c = fMin;
        j0 j0Var = this.f337418e;
        if (fMin < 0.5f) {
            float f16 = (0.5f - fMin) / 0.5f;
            View view2 = j0Var.f337360u;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("titleContainer");
                throw null;
            }
            view2.setBackgroundColor(this.f337414a);
            View view3 = j0Var.f337356q;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("courseTitleLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            b(fMin, f16);
            return;
        }
        float f17 = (fMin - 0.5f) / 0.5f;
        int i17 = (int) (255 * f17);
        View view4 = j0Var.f337360u;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("titleContainer");
            throw null;
        }
        view4.setBackgroundColor(gk.a(this.f337415b, i17));
        View view5 = j0Var.f337356q;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("courseTitleLayout");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(f17));
        Collections.reverse(arrayList2);
        ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view5.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        b(fMin, f17);
    }

    public final void b(float f16, float f17) {
        double d16 = f16;
        j0 j0Var = this.f337418e;
        if (d16 < 0.5d) {
            TextView textView = j0Var.f337357r;
            if (textView == null) {
                kotlin.jvm.internal.o.o("courseBarTitle");
                throw null;
            }
            c(textView, 4);
        } else {
            TextView textView2 = j0Var.f337357r;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("courseBarTitle");
                throw null;
            }
            c(textView2, 0);
        }
        View view = j0Var.f337362w;
        if (view == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = j0Var.f337361v;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("moreBtn");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(f17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void c(View view, int i16) {
        if ((view != null && view.getVisibility() == i16) || view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$OnOffsetChangedListener", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$OnOffsetChangedListener", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
