package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class wn implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ lo f128212d;

    public wn(lo loVar) {
        this.f128212d = loVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderImmersiveCommentUIC$onAttach$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f128212d.I3(false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderImmersiveCommentUIC$onAttach$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
