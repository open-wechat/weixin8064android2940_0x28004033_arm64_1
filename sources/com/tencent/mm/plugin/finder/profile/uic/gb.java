package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.wh4;

/* loaded from: classes2.dex */
public final class gb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wh4 f116818e;

    public gb(lb lbVar, wh4 wh4Var) {
        this.f116817d = lbVar;
        this.f116818e = wh4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$showPlayCount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        lb lbVar = this.f116817d;
        j0Var.ke(lbVar.getActivity(), lbVar.getUsername(), this.f116818e);
        lbVar.V3().setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$showPlayCount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
