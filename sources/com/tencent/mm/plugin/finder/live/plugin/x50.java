package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x50 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a60 f108954d;

    public x50(a60 a60Var) {
        this.f108954d = a60Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveReadyPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a60 a60Var = this.f108954d;
        com.tencent.mm.sdk.platformtools.m2.j(a60Var.f105929q, "cancel live by click btn.", null);
        a60Var.s1();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveReadyPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
