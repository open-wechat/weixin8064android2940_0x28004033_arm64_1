package com.tencent.mm.plugin.fts.ui.widget;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f129952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts2.f f129953e;

    public l(n nVar, ts2.f fVar) {
        this.f129952d = nVar;
        this.f129953e = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView$initActionButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f129952d;
        ((InputMethodManager) nVar.getContext().getSystemService("input_method")).hideSoftInputFromWindow(nVar.f196740e.getWindowToken(), 0);
        nVar.postDelayed(new k(nVar, this.f129953e), 300L);
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView$initActionButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
