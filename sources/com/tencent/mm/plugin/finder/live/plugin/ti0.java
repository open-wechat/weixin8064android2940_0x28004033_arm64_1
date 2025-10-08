package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ti0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wi0 f108424d;

    /* renamed from: e */
    public final /* synthetic */ qd2.z f108425e;

    public ti0(wi0 wi0Var, qd2.z zVar) {
        this.f108424d = wi0Var;
        this.f108425e = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveWecomBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f108424d.f108878g;
        if (lVar != null) {
            lVar.invoke(this.f108425e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveWecomBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
