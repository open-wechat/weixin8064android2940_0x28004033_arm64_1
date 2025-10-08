package com.tencent.mm.plugin.finder.drama.detail;

import android.view.View;
import android.widget.TextView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class c implements com.google.android.material.appbar.g {

    /* renamed from: a */
    public final int f99457a;

    /* renamed from: b */
    public final int f99458b;

    /* renamed from: c */
    public float f99459c = -1.0f;

    /* renamed from: d */
    public final int f99460d;

    /* renamed from: e */
    public final /* synthetic */ h f99461e;

    public c(h hVar) {
        this.f99461e = hVar;
        this.f99457a = hVar.getActivity().getResources().getColor(R.color.a9e);
        this.f99458b = hVar.getActivity().getResources().getColor(R.color.a);
        this.f99460d = is4.a.b(hVar.getContext(), 72);
    }

    @Override // com.google.android.material.appbar.e
    public void a(AppBarLayout view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        float fAbs = (Math.abs(i16) * 1.0f) / this.f99460d;
        float f16 = 1.0f > fAbs ? fAbs : 1.0f;
        if (f16 == this.f99459c) {
            return;
        }
        this.f99459c = f16;
        h hVar = this.f99461e;
        if (f16 < 0.5f) {
            float f17 = (0.5f - f16) / 0.5f;
            View view2 = hVar.f99477r;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("titleContainer");
                throw null;
            }
            view2.setBackgroundColor(this.f99457a);
            View view3 = hVar.f99473n;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("titleLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            b(f16, f17);
            return;
        }
        float f18 = (f16 - 0.5f) / 0.5f;
        int i17 = (int) (255 * f18);
        View view4 = hVar.f99477r;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("titleContainer");
            throw null;
        }
        view4.setBackgroundColor(gk.a(this.f99458b, i17));
        View view5 = hVar.f99473n;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("titleLayout");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(f18));
        Collections.reverse(arrayList2);
        ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view5.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$OnOffsetChangedListener", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        b(f16, f18);
    }

    public final void b(float f16, float f17) {
        double d16 = f16;
        h hVar = this.f99461e;
        if (d16 < 0.5d) {
            TextView textView = hVar.f99474o;
            if (textView == null) {
                kotlin.jvm.internal.o.o("barTitle");
                throw null;
            }
            c(textView, 4);
        } else {
            TextView textView2 = hVar.f99474o;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("barTitle");
                throw null;
            }
            c(textView2, 0);
        }
        View view = hVar.f99479t;
        if (view == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = hVar.f99478s;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("moreBtn");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(f17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$OnOffsetChangedListener", "changeViewAlpha", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void c(View view, int i16) {
        if ((view != null && view.getVisibility() == i16) || view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$OnOffsetChangedListener", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$OnOffsetChangedListener", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
