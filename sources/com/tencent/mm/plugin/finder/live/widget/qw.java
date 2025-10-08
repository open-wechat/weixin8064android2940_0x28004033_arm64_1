package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class qw implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ yw f112968d;

    public qw(yw ywVar) {
        this.f112968d = ywVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveSwitchRoleDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f112968d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveSwitchRoleDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
