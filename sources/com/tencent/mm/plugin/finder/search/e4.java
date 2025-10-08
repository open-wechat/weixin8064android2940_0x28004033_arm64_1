package com.tencent.mm.plugin.finder.search;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f118235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f118236e;

    public e4(int i16, j4 j4Var) {
        this.f118235d = i16;
        this.f118236e = j4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic$HistoryAdapter$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h4 h4Var = h4.f118275a;
        h4.f118276b.getList(0).remove(this.f118235d);
        h4Var.a();
        ((rd5.t0) rd5.t0.f344539d).g(g4.f118264d);
        this.f118236e.d();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic$HistoryAdapter$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
