package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class u2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m2 f110981d;

    /* renamed from: e */
    public final /* synthetic */ z2 f110982e;

    /* renamed from: f */
    public final /* synthetic */ x2 f110983f;

    public u2(m2 m2Var, z2 z2Var, x2 x2Var) {
        this.f110981d = m2Var;
        this.f110982e = z2Var;
        this.f110983f = x2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$mAdapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2 m2Var = this.f110981d;
        if (!m2Var.f110792d) {
            z2 z2Var = this.f110982e;
            z2Var.f111093p = true;
            Iterator it = z2Var.f111087g.iterator();
            while (it.hasNext()) {
                ((m2) it.next()).f110792d = false;
            }
            m2Var.f110792d = true;
            if (z2Var.f111088h) {
                kotlinx.coroutines.l.d(z2Var.f111092o, null, null, new t2(z2Var, null), 3, null);
            }
            this.f110983f.notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC$mAdapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
