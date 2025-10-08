package com.tencent.mm.plugin.card.ui.v3;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class z0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f90030d;

    /* renamed from: e */
    public final /* synthetic */ VipCardListUI f90031e;

    /* renamed from: f */
    public final /* synthetic */ c1 f90032f;

    public z0(c75.s0 s0Var, VipCardListUI vipCardListUI, c1 c1Var) {
        this.f90030d = s0Var;
        this.f90031e = vipCardListUI;
        this.f90032f = c1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/VipCardListUI$VipCardConverter$onCreateViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        t0 t0Var = (t0) this.f90030d.f20435i;
        VipCardListUI vipCardListUI = this.f90031e;
        o55.r rVar = new o55.r(vipCardListUI.getContext(), view);
        rVar.f316747u = new x0(vipCardListUI);
        rVar.f316750x = new y0(this.f90032f, t0Var);
        kotlin.jvm.internal.o.d(view);
        Point pointA = um1.b0.a(view);
        rVar.n(pointA.x, pointA.y);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 3);
        ie0.a.i(false, this, "com/tencent/mm/plugin/card/ui/v3/VipCardListUI$VipCardConverter$onCreateViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
