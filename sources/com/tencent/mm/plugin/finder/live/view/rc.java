package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import wq4.ko1;

/* loaded from: classes3.dex */
public final class rc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yc f110264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ko1 f110265e;

    public rc(yc ycVar, ko1 ko1Var) {
        this.f110264d = ycVar;
        this.f110265e = ko1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindRunningView$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yc.a(this.f110264d, this.f110265e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindRunningView$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
