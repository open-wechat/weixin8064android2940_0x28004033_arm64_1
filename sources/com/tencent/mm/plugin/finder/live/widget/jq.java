package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.o60;

/* loaded from: classes3.dex */
public final class jq implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ mq f112226d;

    public jq(mq mqVar) {
        this.f112226d = mqVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mq.Q(this.f112226d, o60.CREATELIVEPAGEMODE_DEFAULT_MODE);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
