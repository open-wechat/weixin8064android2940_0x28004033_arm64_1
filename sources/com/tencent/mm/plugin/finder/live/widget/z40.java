package com.tencent.mm.plugin.finder.live.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z40 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g50 f113770d;

    public z40(g50 g50Var) {
        this.f113770d = g50Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivingWhiteListPanel$refreshVisionGroupView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g50 g50Var = this.f113770d;
        g50Var.getClass();
        Context context = g50Var.f111497e;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        i1Var.f198461i = new b50(g50Var);
        i1Var.f198469q = new c50(g50Var);
        i1Var.u();
        Dialog dialog = i1Var.f198459g;
        kotlin.jvm.internal.o.f(dialog, "getDialog(...)");
        com.tencent.mm.plugin.finder.view.q7.a(dialog, context);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivingWhiteListPanel$refreshVisionGroupView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
