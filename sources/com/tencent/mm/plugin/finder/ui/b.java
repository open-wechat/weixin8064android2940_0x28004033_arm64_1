package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f121253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f121254e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f121255f;

    public b(e eVar, View view, int i16) {
        this.f121253d = eVar;
        this.f121254e = view;
        this.f121255f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FansListAdapter$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f121253d.f121401h;
        if (pVar != null) {
            View clickArea = this.f121254e;
            kotlin.jvm.internal.o.f(clickArea, "$clickArea");
            pVar.invoke(clickArea, Integer.valueOf(this.f121255f));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FansListAdapter$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
