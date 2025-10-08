package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class zx implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f128524d;

    public zx(qy qyVar) {
        this.f128524d = qyVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC$refreshByMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f128524d.L3(0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC$refreshByMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
