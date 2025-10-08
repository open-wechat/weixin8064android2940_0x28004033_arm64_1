package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class no implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ oo f127209d;

    public no(oo ooVar) {
        this.f127209d = ooVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderImmersiveFeedUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f127209d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderImmersiveFeedUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
