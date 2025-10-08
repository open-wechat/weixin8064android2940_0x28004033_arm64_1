package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p8 f95007d;

    public d8(p8 p8Var) {
        this.f95007d = p8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w7 w7Var = this.f95007d.f95656g;
        if (w7Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "click menu close button, try to close menu window", null);
            q7 q7Var = ((z6) w7Var).f95964a;
            if (q7Var.f95684k.getVisibility() == 0) {
                MaxHeightFrameLayout maxHeightFrameLayout = q7Var.f95686m;
                if (maxHeightFrameLayout == null) {
                    kotlin.jvm.internal.o.o("mFlRvContains");
                    throw null;
                }
                maxHeightFrameLayout.startAnimation(q7.b(q7Var));
                q7Var.f95680g.f();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
