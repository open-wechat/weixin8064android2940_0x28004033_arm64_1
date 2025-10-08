package com.tencent.mm.plugin.fts.ui.widget;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.fts.ui.FTSMainUI;
import java.util.ArrayList;
import wq4.gk0;
import wq4.x46;

/* loaded from: classes9.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f129898d;

    public b(n nVar) {
        this.f129898d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f129898d;
        s sVar = nVar.f129962y;
        String query = nVar.f196740e.getText().toString();
        sVar.getClass();
        kotlin.jvm.internal.o.g(query, "query");
        ns2.g gVar = sVar.f129978b;
        gVar.getClass();
        Activity context = gVar.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.FTSMainUI");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a((FTSMainUI) context).a(ps2.b0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        gk0 gk0Var = new gk0();
        gk0Var.f399999f = query.hashCode();
        gk0Var.f399998e = 0;
        x46 x46Var = new x46();
        x46Var.f414010e = query;
        x46Var.f414009d = query;
        gk0Var.f399997d = x46Var;
        ((ps2.b0) c1VarA).K3(query, gk0Var, 17, false);
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
