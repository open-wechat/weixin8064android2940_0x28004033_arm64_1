package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class p7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLinkIndicator f110212d;

    public p7(FinderLiveLinkIndicator finderLiveLinkIndicator) {
        this.f110212d = finderLiveLinkIndicator;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveLinkIndicator$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l tabOnclickListener = this.f110212d.getTabOnclickListener();
        if (tabOnclickListener != null) {
            tabOnclickListener.invoke(1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveLinkIndicator$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
