package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vd f113129d;

    public sd(vd vdVar) {
        this.f113129d = vdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveExceptionWidget$showContent$5$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f113129d.f113412a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        new yw(context, false, nw.f112646d).u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveExceptionWidget$showContent$5$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
