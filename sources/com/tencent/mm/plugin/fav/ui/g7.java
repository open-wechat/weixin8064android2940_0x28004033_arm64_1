package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f95304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f95305e;

    public g7(String str, q7 q7Var) {
        this.f95304d = str;
        this.f95305e = q7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavTopFilter$initFlowView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("[flow layout] type content click, content = ");
        String str = this.f95304d;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", sb6.toString(), null);
        q7 q7Var = this.f95305e;
        q7Var.getClass();
        s65.a1.f(new s6(q7Var, str, 1, true));
        q7Var.c();
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavTopFilter$initFlowView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
