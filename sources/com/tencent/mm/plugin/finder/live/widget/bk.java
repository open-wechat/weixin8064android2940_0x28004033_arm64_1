package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class bk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dk f111347d;

    public bk(dk dkVar) {
        this.f111347d = dkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveGuidePopupWindow$show$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f111347d.f111601g.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGuidePopupWindow$show$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
