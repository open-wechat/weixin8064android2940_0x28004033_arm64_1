package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f110637d;

    public f(g gVar) {
        this.f110637d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveAccountUIC$show$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g.B3(this.f110637d, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveAccountUIC$show$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
