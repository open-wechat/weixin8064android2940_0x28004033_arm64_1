package com.tencent.mm.plugin.finder.playlist;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m0 f115387d;

    public e0(m0 m0Var) {
        this.f115387d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$setPlayListHeader$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z12.g gVar = this.f115387d.E;
        if (gVar != null) {
            gVar.q();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$setPlayListHeader$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
