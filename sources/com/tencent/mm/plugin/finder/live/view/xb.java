package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class xb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f110394d;

    public xb(di5.a aVar) {
        this.f110394d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveShoppingListSubPageHeader$setDismissAction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f110394d.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveShoppingListSubPageHeader$setDismissAction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
