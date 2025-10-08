package com.tencent.mm.plugin.finder.playlist;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m0 f115397d;

    public f0(m0 m0Var) {
        this.f115397d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$setPlayListHeader$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z12.g gVar = this.f115397d.E;
        if (gVar != null) {
            gVar.p();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$setPlayListHeader$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
