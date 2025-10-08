package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f95912d;

    public x6(q7 q7Var) {
        this.f95912d = q7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavTopFilter$handleDownMenu$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q7 q7Var = this.f95912d;
        MaxHeightFrameLayout maxHeightFrameLayout = q7Var.f95686m;
        if (maxHeightFrameLayout == null) {
            kotlin.jvm.internal.o.o("mFlRvContains");
            throw null;
        }
        maxHeightFrameLayout.startAnimation(q7.b(q7Var));
        q7Var.f95680g.f();
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavTopFilter$handleDownMenu$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
