package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class na implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ab f110168d;

    public na(ab abVar) {
        this.f110168d = abVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddSubWidget$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ab abVar = this.f110168d;
        di5.l lVar = abVar.M;
        if (lVar != null) {
            lVar.invoke(abVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddSubWidget$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
