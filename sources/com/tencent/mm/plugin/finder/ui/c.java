package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f121291d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f121292e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f121293f;

    public c(e eVar, View view, int i16) {
        this.f121291d = eVar;
        this.f121292e = view;
        this.f121293f = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FansListAdapter$getView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        di5.p pVar = this.f121291d.f121400g;
        if (pVar != null) {
            View clickArea = this.f121292e;
            kotlin.jvm.internal.o.f(clickArea, "$clickArea");
            pVar.invoke(clickArea, Integer.valueOf(this.f121293f));
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/ui/FansListAdapter$getView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
