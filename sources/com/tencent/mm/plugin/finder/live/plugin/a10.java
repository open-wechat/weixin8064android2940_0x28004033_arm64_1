package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a10 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m10 f105904d;

    /* renamed from: e */
    public final /* synthetic */ aj0.c f105905e;

    public a10(m10 m10Var, aj0.c cVar) {
        this.f105904d = m10Var;
        this.f105905e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveOneClickGiftPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m10 m10Var = this.f105904d;
        qb2.dd ddVarV0 = m10Var.V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).P(System.currentTimeMillis(), new z00(m10Var, this.f105905e));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOneClickGiftPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
