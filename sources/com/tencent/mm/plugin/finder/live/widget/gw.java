package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class gw implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ hw f111935d;

    public gw(hw hwVar) {
        this.f111935d = hwVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveSingerListWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k72.r0 r0Var = (k72.r0) this.f111935d.f112012a.getController(k72.r0.class);
        if (r0Var != null) {
            r0Var.f4(-1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveSingerListWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
