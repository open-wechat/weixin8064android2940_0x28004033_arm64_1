package com.tencent.mm.plugin.appbrand.ui.recents;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class s1 extends g4.f2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f84921a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a2 f84922b;

    public s1(a2 a2Var, c1 c1Var) {
        this.f84922b = a2Var;
        this.f84921a = c1Var;
    }

    @Override // g4.e2
    public void b(View view) {
        c1 c1Var = this.f84921a;
        View view2 = c1Var.f84822m;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        view2.setScaleX(1.0f);
        View view3 = c1Var.f84822m;
        view3.setScaleY(1.0f);
        g4.o1.m(view3, 1.0f);
        View view4 = c1Var.f84822m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/RecentsItemAnimator$5", "onAnimationEnd", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/appbrand/ui/recents/RecentsItemAnimator$5", "onAnimationEnd", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        a2 a2Var = this.f84922b;
        a2Var.h(c1Var);
        a2Var.E.remove(c1Var);
        if (a2Var.o()) {
            return;
        }
        a2Var.i();
    }

    @Override // g4.f2, g4.e2
    public void c(View view) {
        this.f84922b.getClass();
    }
}
