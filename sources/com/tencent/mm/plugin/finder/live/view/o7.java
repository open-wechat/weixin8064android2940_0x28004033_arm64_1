package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class o7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLinkIndicator f110187d;

    public o7(FinderLiveLinkIndicator finderLiveLinkIndicator) {
        this.f110187d = finderLiveLinkIndicator;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveLinkIndicator$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l tabOnclickListener = this.f110187d.getTabOnclickListener();
        if (tabOnclickListener != null) {
            tabOnclickListener.invoke(0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveLinkIndicator$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
