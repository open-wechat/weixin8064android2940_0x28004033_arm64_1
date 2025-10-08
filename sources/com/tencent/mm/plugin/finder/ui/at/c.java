package com.tencent.mm.plugin.finder.ui.at;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f121211d;

    public c(k kVar) {
        this.f121211d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/at/BaseFinderAtSomeoneDialog$initContentView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f121211d.cancel();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/at/BaseFinderAtSomeoneDialog$initContentView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
