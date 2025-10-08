package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class lw implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mw f112452d;

    public lw(mw mwVar) {
        this.f112452d = mwVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tb2.e eVarS0;
        n82.b bVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveSuperFansDescPanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mw mwVar = this.f112452d;
        mwVar.a();
        com.tencent.mm.plugin.finder.live.plugin.i iVar = mwVar.f112545i;
        if (iVar != null && (eVarS0 = iVar.S0()) != null && (bVar = eVarS0.f363005i) != null) {
            kotlinx.coroutines.l.d(bVar, null, null, new kw(mwVar, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveSuperFansDescPanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
