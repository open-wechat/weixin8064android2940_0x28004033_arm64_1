package com.tencent.mm.plugin.finder.playlist;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f115495d;

    public q(m0 m0Var) {
        this.f115495d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$onBuildDrawerHeader$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m0 m0Var = this.f115495d;
        String str = m0Var.v() ? "paid_collection_menu_button" : "collection_list_menu_button";
        z12.g gVar = m0Var.E;
        if (gVar != null) {
            gVar.s();
        }
        m0.x(this.f115495d, str, true, null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$onBuildDrawerHeader$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
