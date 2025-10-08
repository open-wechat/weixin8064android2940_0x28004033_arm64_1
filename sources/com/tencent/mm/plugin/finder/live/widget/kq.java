package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.o60;

/* loaded from: classes3.dex */
public final class kq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mq f112349d;

    public kq(mq mqVar) {
        this.f112349d = mqVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mq.Q(this.f112349d, o60.CREATELIVEPAGEMODE_SIMPLE_MODE);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
