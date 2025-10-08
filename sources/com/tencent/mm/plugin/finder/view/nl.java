package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class nl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f124684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f124685e;

    public nl(String str, View view) {
        this.f124684d = str;
        this.f124685e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context = this.f124685e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Ye(this.f124684d, context);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
