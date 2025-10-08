package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class nj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ qj f98414d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98415e;

    public nj(qj qjVar, c75.s0 s0Var) {
        this.f98414d = qjVar;
        this.f98415e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFoldedConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f98414d.f98663e.d(this.f98415e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFoldedConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
