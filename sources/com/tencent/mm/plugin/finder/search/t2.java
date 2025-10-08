package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract;
import com.tencent.mm.plugin.finder.view.tp;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import pp2.ta;

/* loaded from: classes2.dex */
public final class t2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u2 f118424d;

    /* renamed from: e */
    public final /* synthetic */ b32.s1 f118425e;

    public t2(u2 u2Var, b32.s1 s1Var) {
        this.f118424d = u2Var;
        this.f118425e = s1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderMixSearchContactItemHolder$onBindView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u2 u2Var = this.f118424d;
        boolean z16 = u2Var.f118459f;
        b32.s1 s1Var = this.f118425e;
        if (z16) {
            FinderFollowListContract finderFollowListContract = FinderFollowListContract.f115685a;
            Context context = u2Var.itemView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            finderFollowListContract.a((MMActivity) context, s1Var, false);
        }
        Context context2 = u2Var.f118470t.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ta.a(new tp(context2, s1Var != null ? s1Var.O0() : null, u2Var.getAdapterPosition(), false, 0L, 16, null), false, true, null, 0, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderMixSearchContactItemHolder$onBindView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
