package com.tencent.mm.plugin.finder.member.all;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f114178d;

    public p(q qVar) {
        this.f114178d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback$showError$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f114178d.f114180e.f114165f.requestRefresh();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback$showError$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
