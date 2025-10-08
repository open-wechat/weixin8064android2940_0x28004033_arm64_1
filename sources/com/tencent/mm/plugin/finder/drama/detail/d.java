package com.tencent.mm.plugin.finder.drama.detail;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f99462d;

    public d(h hVar) {
        this.f99462d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f99462d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
