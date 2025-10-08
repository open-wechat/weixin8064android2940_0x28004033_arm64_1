package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLikedFeedUI f122062d;

    public s7(FinderLikedFeedUI finderLikedFeedUI) {
        this.f122062d = finderLikedFeedUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderLikedFeedUI$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLikedFeedUI activity = this.f122062d;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.pg.B3((com.tencent.mm.plugin.finder.viewmodel.component.pg) c1VarA, false, false, false, null, false, false, 63, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderLikedFeedUI$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
