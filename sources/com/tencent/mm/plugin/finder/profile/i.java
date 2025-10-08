package com.tencent.mm.plugin.finder.profile;

import android.view.View;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f116467d;

    public i(j jVar) {
        this.f116467d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/FinderProfilePoiDrawerBuilder$onBuildDrawerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RecyclerViewDrawer.o(this.f116467d.g(), false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/FinderProfilePoiDrawerBuilder$onBuildDrawerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
