package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ua implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ab f110315d;

    public ua(ab abVar) {
        this.f110315d = abVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddSubWidget$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ab abVar = this.f110315d;
        abVar.getClass();
        com.tencent.mm.plugin.finder.live.widget.d0.h(abVar, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddSubWidget$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
