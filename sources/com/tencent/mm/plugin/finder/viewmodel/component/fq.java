package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.kw0;

/* loaded from: classes6.dex */
public final class fq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cq f126390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nq f126391e;

    public fq(cq cqVar, nq nqVar) {
        this.f126390d = cqVar;
        this.f126391e = nqVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC$initData$3$getItemConvert$1$onBindViewHolder$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("click encash, encashInterceptJumpInfo:");
        cq cqVar = this.f126390d;
        sb6.append(cqVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveIncomeListUIC", sb6.toString(), null);
        Long l16 = cqVar.f126010e;
        if ((l16 != null ? l16.longValue() : 0L) > 0) {
            kw0 kw0Var = (kw0) cqVar.f126009d.getCustom(9);
            LinkedList list = kw0Var != null ? kw0Var.getList(6) : null;
            boolean z16 = list == null || list.isEmpty();
            nq nqVar = this.f126391e;
            if (z16) {
                af4.i iVar = (af4.i) rg0.j1.s(af4.i.class);
                Activity context = nqVar.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                MMActivity mMActivity = (MMActivity) context;
                af4.q qVar = new af4.q();
                qVar.f2929a = cqVar.f126009d.getInteger(1);
                Long l17 = cqVar.f126010e;
                qVar.f2930b = l17 != null ? l17.longValue() : 0L;
                qVar.f2931c = cqVar.f126011f;
                qVar.f2932d = cqVar.f126012g;
                qVar.f2933e = cqVar.f126015m;
                qVar.f2934f = cqVar.f126016n;
                ((df4.y) iVar).g(mMActivity, qVar, new WeakReference(nqVar));
            } else {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) nqVar.getContext(), 1, true);
                i1Var.q(nqVar.getContext().getString(R.string.j5x), 17, 0);
                i1Var.f198461i = new dq(list, nqVar);
                i1Var.f198469q = new eq(list, cqVar, nqVar);
                i1Var.u();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC$initData$3$getItemConvert$1$onBindViewHolder$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
