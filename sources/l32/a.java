package l32;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class a implements com.google.android.material.appbar.g {

    /* renamed from: a */
    public final int f295527a;

    /* renamed from: b */
    public final int f295528b;

    /* renamed from: c */
    public float f295529c = -1.0f;

    /* renamed from: d */
    public final int f295530d;

    /* renamed from: e */
    public final /* synthetic */ w f295531e;

    public a(w wVar) {
        this.f295531e = wVar;
        this.f295527a = wVar.getActivity().getResources().getColor(R.color.a9e);
        this.f295528b = wVar.getActivity().getResources().getColor(R.color.a);
        this.f295530d = is4.a.b(wVar.getContext(), 72);
    }

    @Override // com.google.android.material.appbar.e
    public void a(AppBarLayout view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        float fMin = Math.min(1.0f, (Math.abs(i16) * 1.0f) / this.f295530d);
        if (fMin == this.f295529c) {
            return;
        }
        this.f295529c = fMin;
        w wVar = this.f295531e;
        if (fMin < 0.5f) {
            float f16 = (0.5f - fMin) / 0.5f;
            View view2 = wVar.f295599o;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("titleContainer");
                throw null;
            }
            view2.setBackgroundColor(this.f295527a);
            View view3 = wVar.f295595h;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("collectionTitleLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            b(fMin, f16);
            return;
        }
        float f17 = (fMin - 0.5f) / 0.5f;
        int i17 = (int) (255 * f17);
        View view4 = wVar.f295599o;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("titleContainer");
            throw null;
        }
        view4.setBackgroundColor(gk.a(this.f295528b, i17));
        View view5 = wVar.f295595h;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("collectionTitleLayout");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(f17));
        Collections.reverse(arrayList2);
        ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view5.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        b(fMin, f17);
    }

    public final void b(float f16, float f17) {
        double d16 = f16;
        w wVar = this.f295531e;
        if (d16 < 0.5d) {
            View view = wVar.f295595h;
            if (view == null) {
                kotlin.jvm.internal.o.o("collectionTitleLayout");
                throw null;
            }
            c(view, 4);
        } else {
            View view2 = wVar.f295595h;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("collectionTitleLayout");
                throw null;
            }
            c(view2, 0);
        }
        View view3 = wVar.f295601q;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f17));
        Collections.reverse(arrayList);
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view4 = wVar.f295600p;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("moreBtn");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(f17));
        Collections.reverse(arrayList2);
        ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view4.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void c(View view, int i16) {
        if ((view != null && view.getVisibility() == i16) || view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$OnOffsetChangedListener", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$OnOffsetChangedListener", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
