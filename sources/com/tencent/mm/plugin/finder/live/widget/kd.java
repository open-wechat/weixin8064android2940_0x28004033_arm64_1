package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class kd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vd f112307d;

    public kd(vd vdVar) {
        this.f112307d = vdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveExceptionWidget$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vd vdVar = this.f112307d;
        vdVar.getClass();
        ah0.v.V(new nd(vdVar));
        di5.l lVar = vdVar.f113416e;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveExceptionWidget$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
