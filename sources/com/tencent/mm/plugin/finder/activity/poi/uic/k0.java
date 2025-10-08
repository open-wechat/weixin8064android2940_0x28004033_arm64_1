package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import dz0.na;
import java.util.ArrayList;
import wq4.kw5;
import y42.t2;

/* loaded from: classes2.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96252d;

    public k0(u0 u0Var) {
        this.f96252d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$updatePoiBasicInfo$1$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u0 u0Var = this.f96252d;
        kw5 kw5Var = u0Var.f96292t;
        if (kw5Var != null) {
            if (t2.f429717a.r0(kw5Var.getString(5))) {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).tg(u0Var.getContext(), u0Var.getIntent());
            } else {
                bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                na.a9((na) mVarC, u0Var.getContext(), u0Var.getIntent(), kw5Var, 0, 8, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$updatePoiBasicInfo$1$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
