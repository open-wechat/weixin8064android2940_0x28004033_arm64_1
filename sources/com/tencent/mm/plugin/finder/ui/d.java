package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f121363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f121364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f121365f;

    public d(e eVar, View view, int i16) {
        this.f121363d = eVar;
        this.f121364e = view;
        this.f121365f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FansListAdapter$getView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f121363d.f121401h;
        if (pVar != null) {
            View clickArea = this.f121364e;
            kotlin.jvm.internal.o.f(clickArea, "$clickArea");
            pVar.invoke(clickArea, Integer.valueOf(this.f121365f));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FansListAdapter$getView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
