package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class hi implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121651d;

    public hi(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f121651d = finderShareFeedRelUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$initOnCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderShareFeedRelUI activity = this.f121651d;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.pg.B3((com.tencent.mm.plugin.finder.viewmodel.component.pg) c1VarA, false, false, false, null, false, false, 63, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$initOnCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
