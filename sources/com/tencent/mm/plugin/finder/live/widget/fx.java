package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class fx implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gx f111839d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f111840e;

    public fx(gx gxVar, LinkedList linkedList) {
        this.f111839d = gxVar;
        this.f111840e = linkedList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveTagWidget$refreshTagInfo$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f111839d.O3(false, this.f111840e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTagWidget$refreshTagInfo$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
