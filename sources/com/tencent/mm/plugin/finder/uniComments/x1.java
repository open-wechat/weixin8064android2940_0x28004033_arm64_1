package com.tencent.mm.plugin.finder.uniComments;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class x1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f122673d;

    public x1(a2 a2Var) {
        this.f122673d = a2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder$onBuildDrawerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f122673d.f122405w;
        kotlin.jvm.internal.o.d(view);
        ((y1) lVar).invoke(view);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder$onBuildDrawerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
