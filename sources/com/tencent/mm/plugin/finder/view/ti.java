package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.jp1;

/* loaded from: classes.dex */
public final class ti implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSnsHeaderView f125088d;

    public ti(FinderSnsHeaderView finderSnsHeaderView) {
        this.f125088d = finderSnsHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderSnsHeaderView$refreshClearBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderSnsHeaderView finderSnsHeaderView = this.f125088d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(finderSnsHeaderView.getContext(), 1, true);
        i1Var.f198461i = new ri(1, finderSnsHeaderView, 2);
        i1Var.f198469q = new si(1, finderSnsHeaderView, 2);
        i1Var.u();
        ArrayList arrayListA = finderSnsHeaderView.getPresenter().a(sf2.h1.class);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(System.currentTimeMillis());
        sb6.append(",1,");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayListA, 10));
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            jp1 liveInfo = ((sf2.h1) it.next()).f355383d.getLiveInfo();
            arrayList2.add(Long.valueOf(liveInfo != null ? liveInfo.getLong(0) : 0L));
        }
        sb6.append(ph5.n0.e0(arrayList2, ";", null, null, 0, null, null, 62, null));
        sb6.append(',');
        sb6.append(((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(21530, sb6.toString());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderSnsHeaderView$refreshClearBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
