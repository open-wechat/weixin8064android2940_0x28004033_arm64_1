package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.content.Intent;
import android.view.View;
import b32.s1;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f96222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f96223e;

    public d0(s1 s1Var, u0 u0Var) {
        this.f96222d = s1Var;
        this.f96223e = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$refreshHeader$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        s1 s1Var = this.f96222d;
        intent.putExtra("finder_username", s1Var.O0());
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        u0 u0Var = this.f96223e;
        j0Var.pe(u0Var.getContext(), intent);
        u0Var.P3(1, u0Var.f96290r, s1Var.O0());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$refreshHeader$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
