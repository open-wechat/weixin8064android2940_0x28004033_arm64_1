package com.tencent.mm.plugin.finder.search;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f118265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f118266e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f118267f;

    public g5(l5 l5Var, int i16, String str) {
        this.f118265d = l5Var;
        this.f118266e = i16;
        this.f118267f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic$HistoryAdapter$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l5 l5Var = this.f118265d;
        di5.p pVar = l5Var.f118329c;
        int i16 = this.f118266e;
        Integer numValueOf = Integer.valueOf(i16);
        String str = this.f118267f;
        if (str == null) {
            str = "";
        }
        pVar.invoke(numValueOf, str);
        j5 j5Var = j5.f118298a;
        j5.f118299b.getList(0).remove(i16);
        j5Var.a();
        ((rd5.t0) rd5.t0.f344539d).g(i5.f118287d);
        l5Var.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic$HistoryAdapter$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
