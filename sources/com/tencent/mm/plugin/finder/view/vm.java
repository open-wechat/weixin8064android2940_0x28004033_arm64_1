package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vm implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wm f125201d;

    public vm(wm wmVar) {
        this.f125201d = wmVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$getView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        em emVar = (em) this.f125201d.f125280e;
        emVar.b().h(emVar.f124134g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$getView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
