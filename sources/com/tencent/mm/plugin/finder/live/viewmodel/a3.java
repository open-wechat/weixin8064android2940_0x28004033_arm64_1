package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c3 f110481d;

    public a3(c3 c3Var) {
        this.f110481d = c3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveCountDownUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c3 c3Var = this.f110481d;
        c3Var.f110530i.d();
        c3Var.f110529h = 3;
        qp2.f fVar = c3Var.f110528g;
        if (fVar != null) {
            fVar.b();
        }
        di5.l lVar = c3Var.f110525d;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveCountDownUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
