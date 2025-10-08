package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import android.view.animation.TranslateAnimation;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class v6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f95814d;

    public v6(q7 q7Var) {
        this.f95814d = q7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q7 q7Var = this.f95814d;
        if (q7Var.f95684k.getVisibility() == 0) {
            MaxHeightFrameLayout maxHeightFrameLayout = q7Var.f95686m;
            if (maxHeightFrameLayout == null) {
                kotlin.jvm.internal.o.o("mFlRvContains");
                throw null;
            }
            maxHeightFrameLayout.startAnimation(q7.b(q7Var));
            q7Var.f95680g.f();
            return;
        }
        MaxHeightFrameLayout maxHeightFrameLayout2 = q7Var.f95686m;
        if (maxHeightFrameLayout2 == null) {
            kotlin.jvm.internal.o.o("mFlRvContains");
            throw null;
        }
        q7Var.getClass();
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, -1.0f, 1, 0.0f);
        translateAnimation.setDuration(300L);
        maxHeightFrameLayout2.setAnimation(translateAnimation);
        View view = q7Var.f95684k;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter$handleDownMenu$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavTopFilter$handleDownMenu$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = q7Var.f95677d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter$handleDownMenu$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavTopFilter$handleDownMenu$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        q7Var.d();
    }
}
