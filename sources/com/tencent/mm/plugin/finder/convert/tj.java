package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class tj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f98915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98916e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.t1 f98917f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f98918g;

    public tj(View view, c75.s0 s0Var, sf2.t1 t1Var, b32.s1 s1Var) {
        this.f98915d = view;
        this.f98916e = s0Var;
        this.f98917f = t1Var;
        this.f98918g = s1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFollowConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f98915d.getVisibility() == 0) {
            FinderFollowListContract finderFollowListContract = FinderFollowListContract.f115685a;
            c75.s0 s0Var = this.f98916e;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            finderFollowListContract.a((MMActivity) context, this.f98917f.f355602d, false);
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            pp2.ta.a(new com.tencent.mm.plugin.finder.view.tp(context2, this.f98918g.O0(), s0Var.getAdapterPosition(), false, 0L, 16, null), false, true, null, 0, 8, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFollowConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
