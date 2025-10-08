package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import gf5.vc0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r9 f95693d;

    public q8(r9 r9Var) {
        this.f95693d = r9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavTopSearchUIC$addTingSkipItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[addTingSkipItem] ting header view click", null);
        vj.h9.b(((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka(), this.f95693d.getContext(), vc0.TingScene_FavTabTytSquare, null, 0, 2, null, 36, null);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC$addTingSkipItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
