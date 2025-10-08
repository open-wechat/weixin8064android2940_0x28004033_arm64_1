package com.tencent.mm.plugin.fts.ui.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f129900d;

    public c(n nVar) {
        this.f129900d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f129900d;
        nVar.f196740e.requestFocus();
        nVar.k();
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
