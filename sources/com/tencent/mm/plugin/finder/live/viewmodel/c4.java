package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class c4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d4 f110531d;

    public c4(d4 d4Var) {
        this.f110531d = d4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC$setFold$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d4 d4Var = this.f110531d;
        d4Var.G3("4", null);
        d4Var.I3(d4Var.f110580m);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC$setFold$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
