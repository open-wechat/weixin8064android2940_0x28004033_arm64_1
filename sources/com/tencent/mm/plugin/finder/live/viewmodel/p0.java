package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f110868d;

    public p0(a1 a1Var) {
        this.f110868d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLivePostUIC$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a1 a1Var = this.f110868d;
        boolean zK3 = a1Var.K3();
        com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
        if (zK3) {
            if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(a1Var.getContext(), "android.permission.RECORD_AUDIO", 80, "", "", new o0(a1Var))) {
                x2Var.g(9, a1Var.f110473t);
                a1Var.O3();
            }
        } else {
            if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
                x2Var.b(5);
            }
            if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 19) {
                x2Var.b(2);
            }
            a1Var.O3();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLivePostUIC$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
