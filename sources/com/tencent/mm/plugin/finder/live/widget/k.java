package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class k extends o9.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f112244a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f112245b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f112246c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f112247d;

    public k(d0 d0Var, float f16, float f17, float f18) {
        this.f112244a = d0Var;
        this.f112245b = f16;
        this.f112246c = f17;
        this.f112247d = f18;
    }

    @Override // o9.c
    public void a(View view, float f16) {
        float fMax;
        kotlin.jvm.internal.o.g(view, "view");
        boolean zIsNaN = Float.isNaN(f16);
        d0 d0Var = this.f112244a;
        float f17 = 0.0f;
        if (zIsNaN) {
            fMax = 0.0f;
        } else {
            boolean z16 = d0Var.f111497e.getResources().getConfiguration().orientation == 2;
            float height = view.getHeight();
            float fMax2 = Math.max(Math.min(Math.abs(z16 ? height * (1.0f - Math.abs(f16)) : height * f16) / this.f112245b, 1.0f), 0.0f);
            f17 = fMax2;
            fMax = Math.max(Math.min((fMax2 - 0.5f) * 2.0f, 1.0f), 0.0f);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBottomSheet", "onSlide " + f16 + ", percent:" + f17 + ", arrowPercent:" + fMax, null);
        ViewGroup.LayoutParams layoutParams = ((View) ((oh5.n) d0Var.f111515z).getValue()).getLayoutParams();
        kotlin.jvm.internal.o.f(layoutParams, "getLayoutParams(...)");
        float f18 = this.f112247d;
        float f19 = this.f112246c;
        layoutParams.height = (int) (f19 + (f17 * (f18 - f19)));
        ((View) ((oh5.n) d0Var.f111515z).getValue()).setLayoutParams(layoutParams);
        View view2 = (View) ((oh5.n) d0Var.A).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fMax));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage$enableScrollHeaderLine$1", "onSlide", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage$enableScrollHeaderLine$1", "onSlide", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // o9.c
    public void b(View view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        StringBuilder sb6 = new StringBuilder("onStateChanged ");
        sb6.append(i16);
        sb6.append(", isShowing:");
        d0 d0Var = this.f112244a;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = d0Var.B;
        sb6.append(v1Var != null ? Boolean.valueOf(v1Var.f()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBottomSheet", sb6.toString(), null);
        if (i16 == 5) {
            com.tencent.mm.ui.widget.dialog.v1 v1Var2 = d0Var.B;
            if (v1Var2 != null && v1Var2.f()) {
                d0.h(d0Var, false, 1, null);
            }
        }
        if (i16 == 4) {
            if (d0Var.f111497e.getResources().getConfiguration().orientation == 2) {
                com.tencent.mm.ui.widget.dialog.v1 v1Var3 = d0Var.B;
                if (v1Var3 != null && v1Var3.f()) {
                    d0.h(d0Var, false, 1, null);
                }
            }
        }
    }
}
